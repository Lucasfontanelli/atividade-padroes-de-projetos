/**
 * Questão 1
 * Padrão de projeto: Strategy
 * 
 * Justificativa:
 * Aqui usei o padrão Strategy porque o problema é mesma ação com algoritmos diferentes.
 * O cálculo da tarifa muda conforme o tipo de transporte(terrestre, aéreo, marítimo),
 *  mas a ideia principal é a mesma.
 * Com o Strategy da pra criar uma interface genérica e depois várias classes diferentes
 * que implementam essa lógica. Assim é só trocar a "estratégia" e não precisa reescrever 
 * código toda vez.
 */


 // Interface da estratégia
interface CalculoTarifa {
    double calcular(double distancia, double peso);
}

// Implementação para transporte terrestre
class TarifaTerrestre implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        // Exemplo: tarifa baseada em distância (R$ 2,00 por km)
        return distancia * 2.0;
    }
}

// Implementação para transporte aéreo
class TarifaAerea implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        // Exemplo: tarifa baseada no peso (R$ 10,00 por kg)
        return peso * 10.0;
    }
}

// Implementação para transporte marítimo
class TarifaMaritima implements CalculoTarifa {
    @Override
    public double calcular(double distancia, double peso) {
        // Exemplo: tarifa baseada em distância e peso
        return (distancia * 1.0) + (peso * 5.0);
    }
}

// Contexto que utiliza a estratégia
class CalculadoraTarifa {
    private CalculoTarifa estrategia;

    // Permite trocar a estratégia em tempo de execução
    public void setEstrategia(CalculoTarifa estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularTarifa(double distancia, double peso) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de cálculo definida!");
        }
        return estrategia.calcular(distancia, peso);
    }
}

// Classe de teste (main)
public class Questao1 {
    public static void main(String[] args) {
        CalculadoraTarifa calculadora = new CalculadoraTarifa();

        // Transporte terrestre
        calculadora.setEstrategia(new TarifaTerrestre());
        System.out.println("Terrestre: R$ " + calculadora.calcularTarifa(100, 20));

        // Transporte aéreo
        calculadora.setEstrategia(new TarifaAerea());
        System.out.println("Aéreo: R$ " + calculadora.calcularTarifa(100, 20));

        // Transporte marítimo
        calculadora.setEstrategia(new TarifaMaritima());
        System.out.println("Marítimo: R$ " + calculadora.calcularTarifa(100, 20));
    }
}
