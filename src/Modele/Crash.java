package Modele;

import java.awt.*;

public class Crash extends Tuile {

    public Crash( int x, int y, int sable ){
        super( x, y, sable );
        this.isReveler = true;
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "C";
    }

    @Override
    public Color getColor(){
        return ( new Color( 200, 200, 200 ) );
    }


    @Override
    public TypeCase getType(){
        return TypeCase.Crash;
    }

    @Override
    public TypeCase getTypeImage(){
        return TypeCase.Crash;
    }

}
