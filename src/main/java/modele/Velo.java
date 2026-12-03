package modele;

public class Velo {
    private int numero;
    private String type;
    private double tarifHoraire;
    private boolean disponible;

    public Velo(int numero, String type, double tarifHoraire) {
        this.numero = numero;
        this.type = type;
        this.tarifHoraire = tarifHoraire;
        this.disponible = true;
    }

    public int getNumero() {
        return numero;
    }

    public String getType() {
        return type;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public double prix(int heures) {
        return tarifHoraire * heures;
    }

    public boolean louer() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    public boolean retourner() {
        if (disponible) {
            return false;
        }
        disponible = true;
        return true;
    }
}
