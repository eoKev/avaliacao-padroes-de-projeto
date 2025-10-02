/*
Utilizado o padrão Strategy pois cada tipo de transporte tem uma regra diferente para
cálculo do frete assim podendo separar as regras por classes sem encher o codigo de if e else.
 */

interface CalculoTarifa {
    double calcular(double distancia, double peso);
}

class TarifaTerrestre implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        return distancia * 5;
    }
}

class TarifaAerea implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        return peso * 15;
    }
}

class TarifaMaritima implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        return distancia * 4 + peso * 0.3;
    }
}

class CalcularTarifa {
    private CalculoTarifa estrategia;

    public void setEstrategia(CalculoTarifa estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double distancia, double peso) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de cálculo definida!");
        }
        return estrategia.calcular(distancia, peso);
    }
}

public class Questao1 {
    public static void executar() {
        CalcularTarifa calc = new CalcularTarifa();

        calc.setEstrategia(new TarifaTerrestre());
        System.out.println("Terrestre: R$ " + calc.calcular(100, 50));

        calc.setEstrategia(new TarifaAerea());
        System.out.println("Aéreo: R$ " + calc.calcular(100, 50));

        calc.setEstrategia(new TarifaMaritima());
        System.out.println("Marítimo: R$ " + calc.calcular(100, 50));
    }
}
