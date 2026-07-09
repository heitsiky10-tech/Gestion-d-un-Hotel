package hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class HotelTest {

    private Hotel hotel;
    private Gerant gerant;

    @BeforeEach
    void init() {
        hotel = new Hotel("Hotel Test");
        gerant = new Gerant(1, "Rakoto", "rakoto@hotel.mg", "0341234567");
        hotel.setGerant(gerant);
    }

    @Test
    void onPeutAjouterDesChambresDansLHotel() {
        Chambre c1 = new Chambre(101, "Simple", 50000, 1);
        gerant.ajouterChambre(hotel, c1);

        assertEquals(1, hotel.nombreChambres());
    }

    @Test
    void onPeutRechercherUneChambreParSonNumero() {
        Chambre c1 = new Chambre(101, "Simple", 50000, 1);
        gerant.ajouterChambre(hotel, c1);

        Chambre trouvee = hotel.rechercherChambre(101);

        assertNotNull(trouvee);
        assertEquals(101, trouvee.getNumero());
    }

    @Test
    void rechercherUneChambreInexistanteRenvoieNull() {
        assertNull(hotel.rechercherChambre(999));
    }

    @Test
    void leGerantPeutSupprimerUneChambre() {
        Chambre c1 = new Chambre(101, "Simple", 50000, 1);
        gerant.ajouterChambre(hotel, c1);

        gerant.supprimerChambre(hotel, 101);

        assertEquals(0, hotel.nombreChambres());
    }

    @Test
    void onPeutFaireUneReservationEtLaRetrouverDansLHotel() throws ChambreNonDisponibleException {
        Chambre c1 = new Chambre(101, "Simple", 50000, 1);
        gerant.ajouterChambre(hotel, c1);

        Client client = new Client(1, "Tsiky", "0331112233");
        Reservation reservation = client.reserverChambre(1, c1,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));
        hotel.ajouterReservation(reservation);

        assertEquals(1, hotel.nombreReservations());
        assertEquals(reservation, hotel.getReservations().get(0));
    }

    @Test
    void leGerantPeutConsulterLesReservations() throws ChambreNonDisponibleException {
        Chambre c1 = new Chambre(101, "Simple", 50000, 1);
        gerant.ajouterChambre(hotel, c1);

        Client client = new Client(1, "Tsiky", "0331112233");
        Reservation reservation = client.reserverChambre(1, c1,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));
        hotel.ajouterReservation(reservation);

        assertEquals(1, gerant.consulterReservations(hotel).size());
    }
}
