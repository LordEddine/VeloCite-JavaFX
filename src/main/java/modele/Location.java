package modele;

public class Location {
    private Membre membre;
    private Velo velo;
    private int heures;
    private double montant;

    public Location(Membre membre, Velo velo, int heures) {
        this.membre = membre;
        this.velo = velo;
        this.heures = heures;
        double total = velo.prix(heures);
        if (membre.estFidele()) {
            total = total * 0.9;
        }
        this.montant = total;
    }

    public Membre getMembre() {
        return membre;
    }

    public Velo getVelo() {
        return velo;
    }

    public int getHeures() {
        return heures;
    }

    public double getMontant() {
        return montant;
    }
}
