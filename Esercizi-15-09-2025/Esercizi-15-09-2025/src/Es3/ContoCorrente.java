package Es3;

public class ContoCorrente {
    protected String titolare;
    protected int nMovimenti; // numero di operazioni effettuate
    protected final int maxMovimenti = 10000;
    protected double saldo;

    //costruttore che inizializza titolare, saldo e azzera i movimenti
    public ContoCorrente(String titolare, double saldo) {
        this.titolare = titolare;
        this.saldo = saldo;
        this.nMovimenti = 0;
    }
    /*metodo di prelievo che applica la commissione di 0.50,
     se si è superato maxMovimenti, incrementa sempre il contatore movimenti
     e se dopo il prelievo il saldo è negativo, lancia una BancaException
    */
    public void preleva(double x) throws BancaException {
        if (nMovimenti < maxMovimenti) {
            saldo = saldo - x; //nessuna commissione
        } else {
            saldo = saldo - x - 0.50; //commissione
        }
        nMovimenti++;
    //conto in rosso → solleva eccezione
        if (saldo < 0) {
            throw new BancaException("Il conto è in rosso");
        }
    }
    //restituisce saldo attuale
    public double restituisciSaldo() {
        return saldo;
    }
}

