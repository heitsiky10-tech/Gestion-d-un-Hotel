package hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    private Chambre chambre;
    private Client client;

    @BeforeEach
    void init() {
        chambre = new Chambre(301, "Simple", 50000, 1);
        client = new Client(1, "Tsiky", "0331112233");
    }

    @Test
    void reserverUneChambreLaRendIndisponible() throws ChambreNonDisponibleException {
        client.reserverChambre(1, chambre, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));
        assertFalse(chambre.estDisponible());
    }

    @Test
    void onNePeutPasReserverUneChambreDejaOccupee() throws ChambreNonDisponibleException {

        client.reserverChambre(1, chambre, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));


        Client client2 = new Client(2, "Haï-line", "0329998877");

        assertThrows(ChambreNonDisponibleException.class, () -> {
            client2.reserverChambre(2, chambre, LocalDate.of(2026, 8, 5), LocalDate.of(2026, 8, 7));
        });
    }

    @Test
    void leCalculDuMontantEstCorrect() throws ChambreNonDisponibleException {
        Reservation reservation = client.reserverChambre(1, chambre,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 4));


        assertEquals(3, reservation.getNombreNuits());
        assertEquals(150000, reservation.calculerMontant());
    }

    @Test
    void uneReservationNEstPasPayeeAuDepart() throws ChambreNonDisponibleException {
        Reservation reservation = client.reserverChambre(1, chambre,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));

        assertFalse(reservation.estPaye());
        assertNull(reservation.getPaiement());
    }

    @Test
    void unPaiementRendLaReservationPayee() throws ChambreNonDisponibleException {
        Reservation reservation = client.reserverChambre(1, chambre,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));

        reservation.payer(ModePaiement.CARTE);

        assertTrue(reservation.estPaye());
        assertEquals(ModePaiement.CARTE, reservation.getPaiement().getModePaiement());
        assertEquals(reservation.calculerMontant(), reservation.getPaiement().getMontant());
    }

    @Test
    void annulerUneReservationLibereLaChambre() throws ChambreNonDisponibleException {
        Reservation reservation = client.reserverChambre(1, chambre,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));

        assertFalse(chambre.estDisponible());

        client.annulerReservation(reservation);

        assertTrue(chambre.estDisponible());
        assertTrue(reservation.estAnnulee());
    }

    @Test
    void apresAnnulationOnPeutReReserverLaChambre() throws ChambreNonDisponibleException {
        Reservation reservation = client.reserverChambre(1, chambre,
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 3));

        client.annulerReservation(reservation);


        Client client2 = new Client(2, "Haï-line", "0329998877");
        Reservation reservation2 = client2.reserverChambre(2, chambre,
                LocalDate.of(2026, 8, 10), LocalDate.of(2026, 8, 12));

        assertNotNull(reservation2);
        assertFalse(chambre.estDisponible());
    }
}
