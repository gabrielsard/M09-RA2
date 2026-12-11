public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        this.comensals = new Filosof[numFilosofs];
        this.forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof("fil" + i);
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (Filosof comensal : comensals) {
            System.out.println("Comensal:" + comensal.getName()
                    + " esq:" + comensal.getForquillaEsquerra().getNumero()
                    + " dret:" + comensal.getForquillaDreta().getNumero());
        }
    }

    public void cridarATaula() {
        for (Filosof comensal : comensals) {
            comensal.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}