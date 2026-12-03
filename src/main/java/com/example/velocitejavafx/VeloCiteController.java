package com.example.velocitejavafx;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import modele.Flotte;
import modele.Location;
import modele.Velo;

public class VeloCiteController {

    // TextFields
    @FXML
    private TextField champCourriel;
    @FXML
    private TextField champHeures;
    @FXML
    private TextField champNumero;
    @FXML
    private TextField champType;
    @FXML
    private TextField champTarif;
    @FXML
    private TextField champNom;
    @FXML
    private TextField champNouveauCourriel;

    // CheckBox
    @FXML
    private CheckBox caseElectrique;

    // Liste des velos
    @FXML
    private ListView<String> listeVelo;

    // Les labels d'informations
    @FXML
    private Label message;
    @FXML
    private Label revenus;

    private Flotte flotte = Outils.creerFlotte();

    @FXML
    private void initialize(){
        rafraichir();
    }

    @FXML
    private void louer(){
        int index = listeVelo.getSelectionModel().getSelectedIndex();
        if(index == -1){
            message.setText("Choisissez un velo dans la liste");
            return;
        }

        Velo velo = flotte.getVelos().get(index);
        int heure = Outils.enEntier(champHeures.getText());
        String courriel = champCourriel.getText().trim();

        Location location = flotte.louer(courriel, velo.getNumero(),heure);

        if(location == null){
            message.setText("Refuse : verifiez le membre, le velo et la duree (entre 1 et 8 heures");
        }else{
            message.setText("Velo "+velo.getNumero()+" loue a "+location.getMembre().getNom()
            +" : "+ String.format("%.2f $",location.getMontant()));
            rafraichir();
        }

    }

    @FXML
    private void retourner(){
        int index = listeVelo.getSelectionModel().getSelectedIndex();
        if(index == -1){
            message.setText("Choisissez un velo dans la liste.");
            return;
        }
        Velo velo = flotte.getVelos().get(index);

        if(flotte.retourner(velo.getNumero())){
            message.setText("Velo : "+velo.getNumero()+" retourne.");
            rafraichir();
        }else{
            message.setText("Refuse : ce velo n'est pas loue.");
        }
    }

    @FXML
    private void ajouter(){

    }
    @FXML
    private void inscrire(){

    }

    private void rafraichir(){
        listeVelo.getItems().clear();
        for(Velo v: flotte.getVelos()){
            String etat = "loue";
            if(v.estDisponible()){
                etat = "disponible";
            }

            listeVelo.getItems().add(v.getNumero() + " . " + v.getType()+" . "
                    +String.format("%.2f $/h", v.getTarifHoraire())+" - "+ etat);
        }

        revenus.setText("Revenus : "+ String.format("%.2f $",flotte.revenusTotaux()));
    }

}
