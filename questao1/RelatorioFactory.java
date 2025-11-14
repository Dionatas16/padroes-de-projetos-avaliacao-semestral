package questao1;
public abstract class RelatorioFactory {

    public abstract Relatorio criarRelatorio();

    public void processar() {
        Relatorio relatorio = criarRelatorio();
        relatorio.preparar();
        relatorio.gerar();
    }
}
