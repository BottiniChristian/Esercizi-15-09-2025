import java.util.Random;
import java.util.Scanner;

public class Es1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //array vuoto di 5 elementi
        int[] numeri = new int[5];

        while (true) {
            //rigenero i numeri casuali prima di stamparli
            for (int i = 0; i < numeri.length; i++) {
                numeri[i] = random.nextInt(10) + 1; // valori 1-10
            }

            stampaArray(numeri);

            System.out.print("Inserisci un indice (0-4) o -1 per uscire: ");
            int posizione = scanner.nextInt();

            if (posizione == -1) {
                System.out.println("Uscita dal programma.");
                break;
            }

            try {
                System.out.print("Inserisci il nuovo valore: ");
                int valore = scanner.nextInt();

                numeri[posizione] = valore;
                //stampa lo stato aggiornato dell'array
                stampaArray(numeri);

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Errore: indice fuori dai limiti dell’array!");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Errore di input, riprova.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    //stampa l'array
    public static void stampaArray(int[] arr) {
        System.out.print("Array: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}

