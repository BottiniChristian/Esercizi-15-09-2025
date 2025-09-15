package Es3;

public class ContoOnLine extends ContoCorrente {
    private double maxPrelievo; //importo massimo prelevabile

    //costruttore che richiama quello della superclasse e salva il limite
    public ContoOnLine(String titolare, double saldo, double maxP) {
        super(titolare, saldo);
        this.maxPrelievo = maxP;
    }
    //stampa il conto online
    public void stampaSaldo() {
        System.out.println(
                "Titolare: " + titolare +
                        " - Saldo: " + saldo +
                        " - Num movimenti: " + nMovimenti +
                        " - Massimo movimenti: " + maxMovimenti +
                        " - Massimo prelievo possibile: " + maxPrelievo
        );
    }
    //se x > maxPrelievo, blocca e lancia BancaException
    //altrimenti usa la logica di ContoCorrente (super.preleva)
    @Override
    public void preleva(double x) throws BancaException {
        if (x > maxPrelievo) {
            throw new BancaException("Il prelievo non è disponibile");
        } else {
            super.preleva(x);
        }
    }
}

