package questao1;
public class MainRelatorios {
    public static void main(String[] args) {
        
        RelatorioFactory diaria = new RelatorioDiarioFactory();
        diaria.processar();

        System.out.println("--------------------------------");

        RelatorioFactory semanal = new RelatorioSemanalFactory();
        semanal.processar();
    }
}
