package hotel;

import java.time.LocalDate;

public class Paiement {

    private static int compteurId = 1;

    private int id;
    private double montant;
    private ModePaiement modePaiement;
    private LocalDate datePaiement;
    private boolean paye;

    public Paiement(double montant, ModePaiement modePaiement) {
        this.id = compteurId;
        compteurId = compteurId + 1;

        this.montant = montant;
        this.modePaiement = modePaiement;
        this.datePaiement = LocalDate.now();
        this.paye = true;
    }

    public int getId() {
        return id;
    }

    public double getMontant() {
        return montant;
    }

    public ModePaiement getModePaiement() {
        return modePaiement;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public boolean estPaye() {
        return paye;
    }

    @Override
    public String toString() {
        return "Paiement n°" + id + " - montant : " + montant + " - mode : " + modePaiement + " - date : " + datePaiement;
    }
}
