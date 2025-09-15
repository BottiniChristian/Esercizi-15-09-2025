package Es3;

public class BancaException extends Exception {
    //costruttore che accetta un messaggio e lo passa alla superclasse
    public BancaException(String messaggio) {
        super(messaggio);
    }
}

