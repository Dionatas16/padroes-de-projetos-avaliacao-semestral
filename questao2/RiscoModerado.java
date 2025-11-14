package questao2;
public class RiscoModerado implements EstrategiaRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return (patrimonio * 0.5) + (renda * 0.3) - (gastos * 0.2);
    }
}
