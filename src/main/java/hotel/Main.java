package hotel;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Hotel hotel = new Hotel("Hotel Analamanga");

        Gerant gerant = new Gerant(1, "Rakoto", "rakoto@hotel.mg", "0341234567");
        hotel.setGerant(gerant);

        Chambre chambre101 = new Chambre(101, "Simple", 50000, 1);
        Chambre chambre102 = new Chambre(102, "Double", 80000, 2);

        gerant.ajouterChambre(hotel, chambre101);
        gerant.ajouterChambre(hotel, chambre102);

        Client client = new Client(1, "Tsiky", "0331112233");

        try {

            Reservation reservation = client.reserverChambre(1, chambre101,
                    LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 13));
            hotel.ajouterReservation(reservation);

            hotel.afficherChambres();

            System.out.println("Nombre de nuits : " + reservation.getNombreNuits());
            System.out.println("Montant a payer : " + reservation.calculerMontant());
            System.out.println("Est payee avant paiement ? " + reservation.estPaye());

            reservation.payer(ModePaiement.CARTE);
            System.out.println("Est payee apres paiement ? " + reservation.estPaye());

            hotel.afficherReservations();


            Client client2 = new Client(2, "Haï-line", "0329998877");
            client2.reserverChambre(2, chambre101, LocalDate.of(2026, 7, 15), LocalDate.of(2026, 7, 17));

        } catch (ChambreNonDisponibleException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        client.annulerReservation(hotel.getReservations().get(0));
        System.out.println("Chambre 101 disponible apres annulation ? " + chambre101.estDisponible());
    }
}
