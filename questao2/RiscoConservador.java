package questao2;
public class RiscoConservador implements EstrategiaRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return (patrimonio * 0.3) + (renda * 0.4) - (gastos * 0.3);
    }
}
