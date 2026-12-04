public class Associacio {

    private int numSocis = 1000;
    private Soci[] socis;

    public Associacio() {
        socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {
        for (int i = 0; i < numSocis; i++) {
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for (int i = 0; i < numSocis; i++) {
            socis[i].join();
        }
    }

    public void mostraBalancComptes() {
        System.out.printf("Saldo: %.2f%n", socis[0].getCompte().getSaldo());
    }

    public static void main(String[] args) throws InterruptedException {
        Associacio associacio = new Associacio();

        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}