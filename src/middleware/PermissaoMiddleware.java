package middleware;

import model.Requisicao;

public class PermissaoMiddleware extends Middleware {

    @Override
    public boolean processar(Requisicao req) {
        if (!"ADMIN".equals(req.getPermissao())) {
            System.out.println("PERMISSÃO: Acesso negado");
            return false;
        }
        return proximo(req);
    }
}