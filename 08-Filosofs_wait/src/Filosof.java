import java.util.Random;

public class Filosof extends Thread {
    private int numComensal;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random;

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
        this.random = new Random();
    }

    public int getNumComensal() {
        return numComensal;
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

    public void agafarForquillaEsquerra() {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    public void agafarForquilles() {
        boolean teForquilles = false;
        while (!teForquilles) {
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                teForquilles = true;
                System.out.println(getName() + " té forquilles esq (" + forquillaEsquerra.getNumero()
                        + ") dreta (" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                deixarForquilles();
                gana++;
                try {
                    // Espera entre 0,5s y 1s antes de reintentar
                    Thread.sleep(random.nextInt(501) + 500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void deixarForquilles() {
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() == numComensal) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
        }
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == numComensal) {
                forquillaDreta.setPropietari(Forquilla.LLIURE);
                forquillaDreta.notifyAll();
            }
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja");
        gana = 0;
        try {
            // Come entre 1s y 2s
            Thread.sleep(random.nextInt(1001) + 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(getName() + " ha acabat de menjar");
        deixarForquilles();
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        try {
            // Piensa entre 1s y 2s
            Thread.sleep(random.nextInt(1001) + 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}