// Scritto con l'aiuto di un assistente IA: Copilot SDK in VS Code
package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Forza 4: una persona gioca con ROSSO contro un computer con GIALLO.
 * La persona sceglie fra un computer che prende la prima colonna libera e uno casuale.
 */
public class Forza4ControComputer {

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int strategia = scegliComputer(tastiera);
        if (strategia == 0) {
            System.out.println("Input terminato.");
            return;
        }

        Forza4 partita = new Forza4();
        Random casuale = new Random();
        List<String> cronaca = new ArrayList<>();

        while (!partita.isFinita()) {
            Disco giocatore = partita.getTurno();
            int colonna;

            if (giocatore == Disco.ROSSO) {
                colonna = chiediColonna(tastiera, partita);
                if (colonna == -1) {
                    System.out.println("Input terminato.");
                    return;
                }
            } else {
                colonna = scegliColonnaComputer(partita, strategia, casuale);
                System.out.println("Il computer gioca nella colonna " + colonna + ".");
            }

            partita.gioca(colonna);
            cronaca.add(giocatore + " - colonna " + colonna);
            stampa(partita);
        }

        if (partita.getVincitore() == null) {
            System.out.println("La partita è pari.");
        } else {
            System.out.println("Ha vinto " + partita.getVincitore() + ".");
        }

        System.out.println("Cronaca della partita:");
        for (String mossa : cronaca) {
            System.out.println(mossa);
        }
    }

    private static int scegliComputer(Scanner tastiera) {
        while (true) {
            System.out.println("Scegli il computer:");
            System.out.println("1 - Prima colonna libera");
            System.out.println("2 - Colonna casuale");
            System.out.print("Scelta: ");

            if (!tastiera.hasNextInt()) {
                if (!tastiera.hasNext()) {
                    return 0;
                }
                tastiera.next();
                System.out.println("Inserisci 1 o 2.");
                continue;
            }

            int scelta = tastiera.nextInt();
            if (scelta == 1 || scelta == 2) {
                return scelta;
            }
            System.out.println("Scelta non valida: inserisci 1 o 2.");
        }
    }

    private static int chiediColonna(Scanner tastiera, Forza4 partita) {
        while (true) {
            System.out.print("Tocca a ROSSO: scegli una colonna da 0 a 6: ");

            if (!tastiera.hasNextInt()) {
                if (!tastiera.hasNext()) {
                    return -1;
                }
                tastiera.next();
                System.out.println("Inserisci un numero.");
                continue;
            }

            int colonna = tastiera.nextInt();
            if (partita.isValida(colonna)) {
                return colonna;
            }
            System.out.println("Colonna non valida o piena: prova ancora.");
        }
    }

    private static int scegliColonnaComputer(Forza4 partita, int strategia, Random casuale) {
        if (strategia == 1) {
            for (int colonna = 0; colonna < Forza4.COLONNE; colonna++) {
                if (partita.isValida(colonna)) {
                    return colonna;
                }
            }
        } else {
            List<Integer> valide = new ArrayList<>();
            for (int colonna = 0; colonna < Forza4.COLONNE; colonna++) {
                if (partita.isValida(colonna)) {
                    valide.add(colonna);
                }
            }
            return valide.get(casuale.nextInt(valide.size()));
        }

        throw new IllegalStateException("Non ci sono colonne disponibili.");
    }

    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int riga = Forza4.RIGHE - 1; riga >= 0; riga--) {
            StringBuilder linea = new StringBuilder("|");
            for (int colonna = 0; colonna < Forza4.COLONNE; colonna++) {
                Disco disco = partita.get(riga, colonna);
                linea.append(disco == null ? " . " : disco == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(linea.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}
