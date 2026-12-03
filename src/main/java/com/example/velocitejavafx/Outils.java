package com.example.velocitejavafx;

import modele.Flotte;
import modele.Membre;
import modele.Velo;
import modele.VeloElectrique;

public class Outils {
    public static Flotte creerFlotte(){
        Flotte flotte = new Flotte();
        flotte.ajouterVelo(new Velo(101,"urbain",4.50));
        flotte.ajouterVelo(new VeloElectrique(102,7.00,60));
        flotte.ajouterVelo(new Velo(104,"cargo",6.00));

        Membre alex = new Membre("Alex","alex@exemple.ca");
        alex.ajouterHeures(12);
        flotte.ajouterMembre(alex);
        flotte.ajouterMembre(new Membre("Noa Gagnon","noa@exemple.ca"));
        return flotte;
    }

    public static int enEntier(String texte){
        try{
            return Integer.parseInt(texte); // equivalent a int(texte) en python
        }catch(NumberFormatException e){
            return 0;
        }
    }

    public static double enDecimal(String texte){
        try{
            double valeur = Double.parseDouble(texte.trim().replace(",","."));
            if(Double.isFinite(valeur)){
                return valeur;
            }
            return 0;
        }catch(NumberFormatException e){
            return 0;
        }
    }


}
