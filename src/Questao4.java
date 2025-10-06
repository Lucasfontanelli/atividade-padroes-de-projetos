/**
 * Questão 4
 * Padrão de projeto: Decorator
 * 
 * Justificativa:
 * O Decorator deixa a gente "empilhar" funcionalidades extras no relatório.
 * comeca com o básico (lista de pedidos) e, se quiser, da pra adicionar estatísticas,
 * gráficos ou PDF sem mexer na classe original.
 * 
 * Isso dá flexibilidade,o gestor consegue escolher quais extras usar.
 */

import java.util.Arrays;
import java.util.List;

// Componente base
interface Relatorio {
    void gerar();
}

// Implementação básica
class RelatorioBasico implements Relatorio {
    private List<String> pedidos;

    public RelatorioBasico(List<String> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public void gerar() {
        System.out.println("=== Relatório Básico de Vendas ===");
        for (String pedido : pedidos) {
            System.out.println("Pedido: " + pedido);
        }
    }
}

// Decorador abstrato
abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorio;

    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorio = relatorio;
    }

    @Override
    public void gerar() {
        relatorio.gerar(); // chama o comportamento anterior
    }
}

// Decorador para estatísticas
class RelatorioEstatisticas extends RelatorioDecorator {
    public RelatorioEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("\n--- Estatísticas ---");
        System.out.println("Faturamento total: R$ 5000,00");
        System.out.println("Número de pedidos: 10");
    }
}

// Decorador para gráficos
class RelatorioGraficos extends RelatorioDecorator {
    public RelatorioGraficos(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("\n--- Gráficos ---");
        System.out.println("[###   ] Vendas por produto (exemplo gráfico)");
    }
}

// Decorador para exportação em PDF
class RelatorioPDF extends RelatorioDecorator {
    public RelatorioPDF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("\n--- Exportação ---");
        System.out.println("Relatório exportado em formato PDF.");
    }
}

// Classe principal (teste)
public class Questao4 {
    public static void main(String[] args) {
        List<String> pedidos = Arrays.asList("Pedido 1", "Pedido 2", "Pedido 3");

        // Relatório apenas básico
        Relatorio relatorioBasico = new RelatorioBasico(pedidos);
        System.out.println("\n>>> Relatório Básico:");
        relatorioBasico.gerar();

        // Relatório com estatísticas
        Relatorio relatorioComEstatisticas = new RelatorioEstatisticas(new RelatorioBasico(pedidos));
        System.out.println("\n>>> Relatório com Estatísticas:");
        relatorioComEstatisticas.gerar();

        // Relatório com estatísticas + gráficos
        Relatorio relatorioComGraficos = new RelatorioGraficos(
                                            new RelatorioEstatisticas(
                                                new RelatorioBasico(pedidos)));
        System.out.println("\n>>> Relatório com Estatísticas e Gráficos:");
        relatorioComGraficos.gerar();

        // Relatório completo (estatísticas + gráficos + PDF)
        Relatorio relatorioCompleto = new RelatorioPDF(
                                          new RelatorioGraficos(
                                              new RelatorioEstatisticas(
                                                  new RelatorioBasico(pedidos))));
        System.out.println("\n>>> Relatório Completo:");
        relatorioCompleto.gerar();
    }
}
