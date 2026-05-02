package middleware;

import model.Requisicao;

public class AuthMiddleware extends Middleware {

    @Override
    public boolean processar(Requisicao req) {
        if (!"valido".equals(req.getToken())) {
            System.out.println("AUTH: Token inválido → acesso negado");
            return false;
        }
        return proximo(req);
    }
}