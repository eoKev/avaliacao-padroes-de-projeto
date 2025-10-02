/*
Utilizado o padrão Factory Method  pois ele permite instanciar dinamicamente o meio
de pagamento desejado sem que o código principal conheça detalhes da criação dos objetos
*/

interface Pagamento {
    void processar(double valor);
}

class PagamentoCartao implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " via Cartão de Crédito");
    }
}

class PagamentoBoleto implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " via Boleto Bancário");
    }
}

class PagamentoPix implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " via PIX");
    }
}

class PagamentoFactory {
    public static Pagamento criarPagamento(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao":
                return new PagamentoCartao();
            case "boleto":
                return new PagamentoBoleto();
            case "pix":
                return new PagamentoPix();
            default:
                throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}

public class Questao2 {
    public static void executar() {
        Pagamento p1 = PagamentoFactory.criarPagamento("cartao");
        p1.processar(1500.0);

        Pagamento p2 = PagamentoFactory.criarPagamento("boleto");
        p2.processar(1250.0);

        Pagamento p3 = PagamentoFactory.criarPagamento("pix");
        p3.processar(1200);
    }
}
