package questao2;

public class MainRisco {
    public static void main(String[] args) {

        CalculadoraRisco calc = new CalculadoraRisco();

        calc.setEstrategia(new RiscoAgressivo());
        System.out.println("Risco agressivo: " + calc.calcular(10000, 200000, 3000));

        calc.setEstrategia(new RiscoModerado());
        System.out.println("Risco moderado: " + calc.calcular(10000, 200000, 3000));

        calc.setEstrategia(new RiscoConservador());
        System.out.println("Risco conservador: " + calc.calcular(10000, 200000, 3000));
    }
}
