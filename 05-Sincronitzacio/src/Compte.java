public class Compte {

    private static Compte instancia;   // l'única instància (singleton)
    private float saldo;

    // constructor privat: ningú de fora pot fer "new Compte()"
    private Compte() {
        this.saldo = 0f;
    }

    // synchronized: si dos fils ho demanen alhora, no es creen dues instàncies
    public static synchronized Compte getInstancia() {
        if (instancia == null) {
            instancia = new Compte();
        }
        return instancia;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}