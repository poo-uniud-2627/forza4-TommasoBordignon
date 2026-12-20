// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    // Perché: un codice che assegna il turno iniziale a GIALLO viola la regola di inizio partita.
    @Test
    void partitaNuovaCominciaConRosso() {
        Forza4 p = new Forza4();

        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che lascia cadere il primo disco troppo in alto o nella colonna sbagliata viola il contratto di gioca.
    @Test
    void primaMossaVaInFondo() {
        Forza4 p = new Forza4();

        int riga = p.gioca(3);

        assertEquals(0, riga);
        assertEquals(Disco.ROSSO, p.get(0, 3));
    }

    // Perché: un codice che non impila il secondo disco o non cambia turno assegna la casella o il colore sbagliati.
    @Test
    void secondaMossaSiImpilaEIlTurnoCambia() {
        Forza4 p = new Forza4();
        p.gioca(3);

        int riga = p.gioca(3);

        assertEquals(1, riga);
        assertEquals(Disco.GIALLO, p.get(1, 3));
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che accetta una colonna fuori griglia cambia lo stato invece di rifiutare la mossa.
    @Test
    void mossaFuoriGrigliaNonCambiaLaPartita() {
        Forza4 p = new Forza4();

        assertThrows(IllegalArgumentException.class, () -> p.gioca(-1));

        assertNull(p.get(0, 0));
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che non rileva quattro dischi verticali non termina la partita e non assegna il vincitore.
    @Test
    void quattroDischiVerticaliFannoVincere() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});

        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
    }

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

}
