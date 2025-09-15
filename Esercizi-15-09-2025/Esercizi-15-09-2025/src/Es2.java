import java.util.Scanner;

public class Es2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            //input dei valori
            System.out.print("Inserisci i km percorsi: ");
            int km = scanner.nextInt();

            System.out.print("Inserisci i litri consumati: ");
            int litri = scanner.nextInt();

            //divisione con interi
            int consumoInt = km / litri; // può generare ArithmeticException se litri=0
            System.out.println("Consumo (int) = " + consumoInt + " km/l");

            //divisione con double
            double consumoDouble = (double) km / litri; // se litri=0 → Infinity o eccezione?
            System.out.println("Consumo (double) = " + consumoDouble + " km/l");

        } catch (ArithmeticException e) {
            System.out.println("Errore: divisione per zero! Impossibile calcolare il consumo.");
        } catch (Exception e) {
            System.out.println("Errore di input. Inserisci solo numeri.");
        }

        scanner.close();
    }
}
