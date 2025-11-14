package questao1;
public class RelatorioDiario implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando relatório diário: coletando dados do dia.");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório diário em PDF.");
    }
}
