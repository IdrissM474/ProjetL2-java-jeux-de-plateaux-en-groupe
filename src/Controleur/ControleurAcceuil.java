package Controleur;

import Modele.*;
import Vue.*;

import java.util.ArrayList;

public class ControleurAcceuil extends Observable{

    public ControleurAcceuil(){}

    public void lancerPartie(ArrayList< String > noms, Difficulte d ){
        if( noms.size() >= 2 && noms.size() <= 5 ) {
            this.notifyObservers();
            Jeu J = new Jeu( noms, d );
            Controleur ctrl = new Controleur( J );
            VueModele VModele = new VueModele( ctrl );
        }
    }

}
