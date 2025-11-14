package questao2;
public class RiscoAgressivo implements EstrategiaRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return (patrimonio * 0.7) + (renda * 0.2) - (gastos * 0.1);
    }
}
