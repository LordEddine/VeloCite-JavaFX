package modele;

import java.util.ArrayList;

public class Flotte {
    private ArrayList<Velo> velos = new ArrayList<>();
    private ArrayList<Membre> membres = new ArrayList<>();
    private ArrayList<Location> locations = new ArrayList<>();

    public boolean ajouterVelo(Velo velo) {
        if (chercherVelo(velo.getNumero()) != null) {
            return false;
        }
        velos.add(velo);
        return true;
    }

    public boolean ajouterMembre(Membre membre) {
        if (chercherMembre(membre.getCourriel()) != null) {
            return false;
        }
        membres.add(membre);
        return true;
    }

    public Velo chercherVelo(int numero) {
        for (Velo v : velos) {
            if (v.getNumero() == numero) {
                return v;
            }
        }
        return null;
    }

    public Membre chercherMembre(String courriel) {
        for (Membre m : membres) {
            if (m.getCourriel().equals(courriel)) {
                return m;
            }
        }
        return null;
    }

    // Plus de println ici : la flotte donne ses données, la vue les affiche.
    public ArrayList<Velo> getVelos() {
        return new ArrayList<>(velos);
    }

    // Renvoie la location créée, ou null si la location est refusée.
    public Location louer(String courriel, int numeroVelo, int heures) {
        Membre membre = chercherMembre(courriel);
        Velo velo = chercherVelo(numeroVelo);
        if (heures < 1 || heures > 8 || membre == null || velo == null) {
            return null;
        }
        if (!velo.louer()) {
            return null;
        }
        Location location = new Location(membre, velo, heures);
        locations.add(location);
        membre.ajouterHeures(heures);
        return location;
    }

    public boolean retourner(int numeroVelo) {
        Velo velo = chercherVelo(numeroVelo);
        return velo != null && velo.retourner();
    }

    public double revenusTotaux() {
        double total = 0;
        for (Location l : locations) {
            total += l.getMontant();
        }
        return total;
    }
}
