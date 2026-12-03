package modele;

public class Membre {
    private String nom;
    private String courriel;
    private int heuresTotales;

    public Membre(String nom, String courriel) {
        this.nom = nom;
        this.courriel = courriel;
    }

    public String getNom() {
        return nom;
    }

    public String getCourriel() {
        return courriel;
    }

    public void ajouterHeures(int heures) {
        if (heures > 0) {
            heuresTotales += heures;
        }
    }

    public boolean estFidele() {
        return heuresTotales >= 10;
    }
}
