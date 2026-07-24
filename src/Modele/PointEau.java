package Modele;

import java.awt.*;

public abstract class PointEau extends Tuile {

    public PointEau( int x, int y, int sable ){
        super( x, y, sable );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "o";
    }



    @Override
    public Color getColor(){
        if( this.isReveler ) {
            return (new Color(0, 0, 255));
        }
        return this.colorDune;
    }
    @Override
    public void appliqueEffet(Jeu j ) {}
    

}
