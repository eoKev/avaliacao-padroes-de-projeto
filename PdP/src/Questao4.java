/*
Utilizado o padrão Decorator pois permite adicionar funcionalidades extras ao
relatório de forma flexível, sem modificar a classe original de relatório básico e apenas
incrementando com o decorator
*/

import java.util.List;
import java.util.Arrays;

interface Relatorio {
    void gerar();
}

class RelatorioBasico implements Relatorio {
    private List<String> pedidos = Arrays.asList("P001", "P002", "P003");

    @Override
    public void gerar() {
        System.out.println("Relatório Básico: Lista de Pedidos");
        for (String pedido : pedidos) {
            System.out.println(" - " + pedido);
        }
    }
}

abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorio;

    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorio = relatorio;
    }

    @Override
    public void gerar() {
        relatorio.gerar();
    }
}

class RelatorioComEstatisticas extends RelatorioDecorator {
    public RelatorioComEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("Estatísticas: Total de pedidos = 3 | Faturamento = R$ 1500");
    }
}

class RelatorioComGraficos extends RelatorioDecorator {
    public RelatorioComGraficos(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("Gráfico: [XXXXXXXX]");
    }
}

class RelatorioComPDF extends RelatorioDecorator {
    public RelatorioComPDF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public void gerar() {
        super.gerar();
        System.out.println("Exportando relatório para PDF...");
    }
}

public class Questao4 {
    public static void executar() {
        System.out.println("\n=== Relatório Básico ===");
        Relatorio basico = new RelatorioBasico();
        basico.gerar();

        System.out.println("\n=== Relatório com Estatísticas ===");
        Relatorio estatisticas = new RelatorioComEstatisticas(new RelatorioBasico());
        estatisticas.gerar();

        System.out.println("\n=== Relatório com Estatísticas + Gráficos ===");
        Relatorio graficos = new RelatorioComGraficos(new RelatorioComEstatisticas(new RelatorioBasico()));
        graficos.gerar();

        System.out.println("\n=== Relatório Completo (Básico + Estatísticas + Gráficos + PDF) ===\n");
        Relatorio completo = new RelatorioComPDF(new RelatorioComGraficos(new RelatorioComEstatisticas(new RelatorioBasico())));
        completo.gerar();
    }
}
