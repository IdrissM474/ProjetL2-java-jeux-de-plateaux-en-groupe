package Modele;

import java.awt.*;

public class Engrenage extends Tuile {

    public Engrenage( int x, int y, int sable ){
        super( x, y, sable );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "e";
    }

    @Override
    public Color getColor(){
        if( this.isReveler ) {
            return (new Color(255, 255, 0));
        }
        return this.colorDune;
    }

    @Override
    public TypeCase getType(){
        return TypeCase.Engrenage;
    }

    @Override
    public TypeCase getTypeImage(){
        if( this.isReveler ){
            return TypeCase.Engrenage;
        }
        return TypeCase.CaseEngrenage;
    }
}
