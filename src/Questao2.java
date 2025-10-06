/**
 * Questão 2
 * Padrão de projeto: Factory Method
 * 
 * Justificativa:
 * Aqui a ideia era não deixar o código principal saber "como" criar cada meio de pagamento.
 * Usei uma fábrica que recebe o tipo (cartão, boleto, pix) e retorna a classe certa.
 */

// Interface comum para todos os meios de pagamento
interface ProcessadorPagamento {
    void processar(double valor);
}

// Implementação para Cartão de Crédito
class PagamentoCartao implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com Cartão de Crédito.");
    }
}

// Implementação para Boleto Bancário
class PagamentoBoleto implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Gerando boleto no valor de R$" + valor + ".");
    }
}

// Implementação para PIX
class PagamentoPix implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Realizando transferência PIX de R$" + valor + ".");
    }
}

// Fábrica (Factory Method)
class PagamentoFactory {
    public static ProcessadorPagamento criarProcessador(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao":
                return new PagamentoCartao();
            case "boleto":
                return new PagamentoBoleto();
            case "pix":
                return new PagamentoPix();
            default:
                throw new IllegalArgumentException("Tipo de pagamento desconhecido: " + tipo);
        }
    }
}

// Classe principal (cliente)
public class Questao2 {
    public static void main(String[] args) {
        // Cliente não conhece os detalhes das implementações, só chama a fábrica
        ProcessadorPagamento p1 = PagamentoFactory.criarProcessador("cartao");
        p1.processar(250.0);

        ProcessadorPagamento p2 = PagamentoFactory.criarProcessador("boleto");
        p2.processar(500.0);

        ProcessadorPagamento p3 = PagamentoFactory.criarProcessador("pix");
        p3.processar(100.0);
    }
}
