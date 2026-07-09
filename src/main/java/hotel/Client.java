package hotel;

import java.time.LocalDate;

public class Client {

    private int id;
    private String nom;
    private String telephone;

    public Client(int id, String nom, String telephone) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getTelephone() {
        return telephone;
    }


    public Reservation reserverChambre(int idReservation, Chambre chambre, LocalDate dateArrivee, LocalDate dateDepart) throws ChambreNonDisponibleException {
        if (!chambre.estDisponible()) {
            throw new ChambreNonDisponibleException("La chambre n°" + chambre.getNumero() + " n'est pas disponible.");
        }

        Reservation reservation = new Reservation(idReservation, this, chambre, dateArrivee, dateDepart);


        chambre.occuper();

        return reservation;
    }


    public void annulerReservation(Reservation reservation) {
        reservation.annulerReservation();
    }

    @Override
    public String toString() {
        return "Client{id=" + id + ", nom='" + nom + "', telephone='" + telephone + "'}";
    }
}
