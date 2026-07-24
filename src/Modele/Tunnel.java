package Modele;

import java.awt.*;

public class Tunnel extends Tuile {

    public Tunnel( int x, int y, int sable ){
        super( x, y, sable );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "t";
    }

    @Override
    public Color getColor(){
        if( this.isReveler ) {
            return (new Color(255, 0, 255));
        }
        return this.colorDune;
    }

    @Override
    public TypeCase getType(){
        return TypeCase.Tunnel;
    }

    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.Case0;
        }
        return TypeCase.Tunnel;
    }

}
