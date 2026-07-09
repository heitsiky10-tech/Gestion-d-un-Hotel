package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {

    private int id;
    private Client client;
    private Chambre chambre;
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private Paiement paiement;


    private boolean annulee;

    public Reservation(int id, Client client, Chambre chambre, LocalDate dateArrivee, LocalDate dateDepart) {
        this.id = id;
        this.client = client;
        this.chambre = chambre;
        this.dateArrivee = dateArrivee;
        this.dateDepart = dateDepart;
        this.paiement = null;
        this.annulee = false;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public LocalDate getDateArrivee() {
        return dateArrivee;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public Paiement getPaiement() {
        return paiement;
    }

    public boolean estAnnulee() {
        return annulee;
    }


    public long getNombreNuits() {
        return ChronoUnit.DAYS.between(dateArrivee, dateDepart);
    }

    public double calculerMontant() {
        return getNombreNuits() * chambre.getPrix();
    }


    public void payer(ModePaiement mode) {
        double montant = calculerMontant();
        this.paiement = new Paiement(montant, mode);
    }

    public void annulerReservation() {
        this.annulee = true;
        chambre.liberer();
    }


    public boolean estPaye() {
        if (paiement == null) {
            return false;
        }
        return paiement.estPaye();
    }

    @Override
    public String toString() {
        String statut = "";
        if (annulee) {
            statut = " (ANNULEE)";
        }
        return "Reservation n°" + id + " - client : " + client.getNom()
                + " - chambre n°" + chambre.getNumero()
                + " - du " + dateArrivee + " au " + dateDepart
                + " - montant : " + calculerMontant() + statut;
    }
}
