package Modele;

import java.awt.*;

public class Piste extends Tuile {

    public Piste( int x, int y, int sable ){
        super( x, y, sable );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "p";
    }

    @Override
    public Color getColor(){
        if( this.isReveler ) {
            return (new Color(255, 0, 0));
        }
        return this.colorDune;
    }

    @Override
    public TypeCase getType(){
        return TypeCase.Piste;
    }

    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.Case0;
        }
        return TypeCase.Piste;
    }

}
