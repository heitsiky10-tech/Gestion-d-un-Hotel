package hotel;

public class Chambre {

    private int numero;
    private String type;
    private double prix;
    private int capacite;
    private boolean disponible;


    public Chambre(int numero, String type, double prix, int capacite) {
        this.numero = numero;
        this.type = type;
        this.prix = prix;
        this.capacite = capacite;
        this.disponible = true;
    }


    public int getNumero() {
        return numero;
    }

    public String getType() {
        return type;
    }

    public double getPrix() {
        return prix;
    }

    public int getCapacite() {
        return capacite;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }


    public void occuper() {
        this.disponible = false;
    }


    public void liberer() {
        this.disponible = true;
    }

    @Override
    public String toString() {
        String etat;
        if (disponible) {
            etat = "disponible";
        } else {
            etat = "occupee";
        }
        return "Chambre n°" + numero + " [" + type + "] - prix : " + prix + " - capacite : " + capacite + " - " + etat;
    }
}
