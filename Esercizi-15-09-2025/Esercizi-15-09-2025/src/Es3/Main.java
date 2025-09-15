package Es3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //istanzio i conti con un saldo iniziale
        ContoCorrente cc = new ContoCorrente("Roberto Baggio", 100000.0);
        ContoOnLine col = new ContoOnLine("Alessandro Del Piero", 200000.0, 50.0);

        System.out.println("ContoCorrente e ContoOnLine creati.");

        boolean continua = true;
        while (continua) {
            try {
                //menù per scegliere l'operazione
                System.out.println("\n--- Menu ---");
                System.out.println("1. Preleva da ContoCorrente");
                System.out.println("2. Preleva da ContoOnLine");
                System.out.println("3. Stampa saldo ContoOnLine");
                System.out.println("0. Esci");
                System.out.print("Scelta: ");
                int scelta = scanner.nextInt();

                switch (scelta) {
                    case 1: //prelievo su ContoCorrente
                        System.out.print("Quanto vuoi prelevare dal ContoCorrente: ");
                        double x1 = scanner.nextDouble();
                        cc.preleva(x1);
                        System.out.println("Saldo attuale CC = " + cc.restituisciSaldo());
                        break;
                    case 2: //prelievo su ContoOnLine
                        System.out.print("Quanto vuoi prelevare dal ContoOnLine: ");
                        double x2 = scanner.nextDouble();
                        col.preleva(x2);
                        System.out.println("Saldo attuale ContoOnLine = " + col.restituisciSaldo());
                        break;
                    case 3: //stampa info conto online
                        col.stampaSaldo();
                        break;
                    case 0: //uscita
                        continua = false;
                        break;
                    default:
                        System.out.println("Scelta non valida");
                }
            } catch (BancaException e) {
                //qui gestiamo le nostre eccezioni di dominio conto in rosso, limite prelievo superato
                System.out.println(" Errore: " + e.getMessage());
            } catch (Exception e) {
                //qualsiasi errore
                System.out.println(" Input non valido!");
                scanner.nextLine();
            }
        }

        scanner.close();
        System.out.println("Programma terminato.");
    }
}

