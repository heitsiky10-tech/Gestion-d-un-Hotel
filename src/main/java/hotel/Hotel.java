package hotel;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String nom;
    private List<Chambre> chambres;
    private List<Reservation> reservations;
    private Gerant gerant;

    public Hotel(String nom) {
        this.nom = nom;
        this.chambres = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void ajouterChambre(Chambre chambre) {
        chambres.add(chambre);
    }


    public Chambre rechercherChambre(int numero) {
        for (Chambre c : chambres) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public void ajouterReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Chambre> getChambres() {
        return chambres;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public Gerant getGerant() {
        return gerant;
    }

    public void setGerant(Gerant gerant) {
        this.gerant = gerant;
    }

    public int nombreChambres() {
        return chambres.size();
    }

    public int nombreReservations() {
        return reservations.size();
    }

    public void afficherChambres() {
        System.out.println("=== Chambres de " + nom + " ===");
        for (Chambre c : chambres) {
            System.out.println(c);
        }
    }

    public void afficherReservations() {
        System.out.println("=== Reservations de " + nom + " ===");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }
}
