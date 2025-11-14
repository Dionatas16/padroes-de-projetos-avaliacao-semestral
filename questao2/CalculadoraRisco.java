package questao2;

public class CalculadoraRisco {

    private EstrategiaRisco estrategia;

    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double renda, double patrimonio, double gastos) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia definida!");
        }
        return estrategia.calcular(renda, patrimonio, gastos);
    }
}
