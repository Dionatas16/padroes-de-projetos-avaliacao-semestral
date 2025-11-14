package questao1;
public class RelatorioSemanal implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando relatório semanal: consolidando dados dos últimos 7 dias.");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório semanal em Excel.");
    }
}
