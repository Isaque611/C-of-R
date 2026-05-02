import middleware.*;
import model.Requisicao;

public class Main {

    public static void main(String[] args) {

        Middleware auth = new AuthMiddleware();
        Middleware permissao = new PermissaoMiddleware();
        Middleware validacao = new ValidacaoMiddleware();
        Middleware log = new LogMiddleware();
        Middleware controller = new ControllerMiddleware();

        auth.setProximo(permissao);
        permissao.setProximo(validacao);
        validacao.setProximo(log);
        log.setProximo(controller);


        // CENÁRIO 1 (válido)

        System.out.println("\n--- CENÁRIO 1 ---");
        Requisicao req1 = new Requisicao("admin", "valido", "ADMIN", true);
        auth.processar(req1);


        // CENÁRIO 2 (token inválido)

        System.out.println("\n--- CENÁRIO 2 ---");
        Requisicao req2 = new Requisicao("admin", "invalido", "ADMIN", true);
        auth.processar(req2);


        // CENÁRIO 3 (sem permissão)

        System.out.println("\n--- CENÁRIO 3 ---");
        Requisicao req3 = new Requisicao("user", "valido", "USER", true);
        auth.processar(req3);


        // CENÁRIO 4 (dados inválidos)

        System.out.println("\n--- CENÁRIO 4 ---");
        Requisicao req4 = new Requisicao("admin", "valido", "ADMIN", false);
        auth.processar(req4);
    }
}