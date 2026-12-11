import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
        this.random = new Random();
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        try {
            // Espera aleatoria entre 1s y 2s (1000 a 2000 ms)
            Thread.sleep(random.nextInt(1001) + 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        //TODO 
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}