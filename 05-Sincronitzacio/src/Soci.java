import java.util.Random;

public class Soci extends Thread {

    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private Random rnd;
    private int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstancia();   
        this.rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    public void run() {
        for (int mes = 0; mes < maxAnys * 12; mes++) {

            synchronized (compte) {
                if (mes % 2 == 0) {
                    compte.setSaldo(compte.getSaldo() + aportacio);
                } else {
                    compte.setSaldo(compte.getSaldo() - aportacio);
                }
            }

            try {
                Thread.sleep(rnd.nextInt(esperaMax));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}