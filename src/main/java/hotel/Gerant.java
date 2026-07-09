package hotel;

import java.util.List;

public class Gerant {

    private int id;
    private String nom;
    private String email;
    private String telephone;

    public Gerant(int id, String nom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }


    public void ajouterChambre(Hotel hotel, Chambre chambre) {
        hotel.ajouterChambre(chambre);
    }


    public void supprimerChambre(Hotel hotel, int numero) {
        Chambre chambre = hotel.rechercherChambre(numero);
        if (chambre != null) {
            hotel.getChambres().remove(chambre);
        }
    }


    public List<Reservation> consulterReservations(Hotel hotel) {
        return hotel.getReservations();
    }

    @Override
    public String toString() {
        return "Gerant{id=" + id + ", nom='" + nom + "', email='" + email + "'}";
    }
}
