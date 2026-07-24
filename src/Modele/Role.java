package Modele;

import java.awt.*;
import java.util.ArrayList;

public enum Role {
    Archeologue,
    Alpiniste,
    Explorateur,
    Meteorologue,
    Navigatrice,
    PorteuseEau;

    public String toString(){
        switch( this ){
            case Archeologue : return "Archeologue";
            case Alpiniste : return "Alpiniste";
            case Explorateur : return "Explorateur";
            case Meteorologue : return "Meteorologue";
            case Navigatrice : return "Navigatrice";
            case PorteuseEau : return "PorteuseEau";
            default : return null;
        }
    }

    public Color getColor(){
        switch( this ){
            case Archeologue : return new Color( 139, 90, 43 ); // Marron
            case Alpiniste : return new Color( 128, 128, 128 ); // Gris
            case Explorateur : return new Color( 34, 139, 34 ); // Vert
            case Meteorologue : return new Color( 135, 206, 235 ); // Bleu Ciel
            case Navigatrice : return new Color( 65, 105, 225 ); // Bleu Royal
            case PorteuseEau : return new Color( 0, 119, 190 ); // Bleu
            default : return new Color( 255, 255, 255 ); // Cas d'erreur, on renvoie la couleur Blanc
        }
    }

}
