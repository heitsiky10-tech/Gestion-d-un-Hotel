package hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ChambreTest {

    private Chambre chambre;

    @BeforeEach
    void init() {
        chambre = new Chambre(201, "Double", 80000, 2);
    }

    @Test
    void uneNouvelleChambreEstDisponibleParDefaut() {
        assertTrue(chambre.estDisponible());
    }

    @Test
    void onPeutOccuperUneChambre() {
        chambre.occuper();
        assertFalse(chambre.estDisponible());
    }

    @Test
    void onPeutLibererUneChambre() {
        chambre.occuper();
        chambre.liberer();
        assertTrue(chambre.estDisponible());
    }

    @Test
    void lePrixDeLaChambreEstCorrect() {
        assertEquals(80000, chambre.getPrix());
    }

    @Test
    void laCapaciteEstCorrecte() {
        assertEquals(2, chambre.getCapacite());
    }
}
