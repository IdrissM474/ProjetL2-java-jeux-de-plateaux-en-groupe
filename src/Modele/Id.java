package Modele;

import java.awt.*;

public abstract class Id extends Tuile {
    protected PieceMachine piece;

    public Id( int i, int j, int niv, PieceMachine p ){
        super( i, j, niv );
        this.piece = p;
    }

    public int getInt(){
        switch( this.piece ){
            case Helice : return 0;
            case BoiteVitesse : return 1;
            case Cristal : return 2;
            case SystemeNavigation : return 3;
            default : throw new Error("Erreur dans la méthode getInt() de la classe Module.Id");
        }
    }

    @Override
    public Color getColor(){
        if( this.isReveler ) {
            return (new Color(0, 255, 0));
        }
        return this.colorDune;
    }


}
