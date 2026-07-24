package Modele;

import java.awt.*;

public abstract class Case {
    protected int x;
    protected int y;

    public Case( int i, int j ){
        this.x = i;
        this.y = j;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public String getPosition(){
        return "( " + this.x + ", " + this.y + " )";
    }

    public abstract void setCoord( int x, int y );
    public abstract void ensable();
    public abstract void desable();
    public abstract int getInt();
    public abstract Color getColorSable();
    public abstract void setPiece( Piece p );
    public abstract Color getColor();
    public abstract boolean isEnsable();
    public abstract int getNiveauSable();

    public abstract void appliqueEffet( Jeu J );
    public abstract boolean isReveler();
    public abstract boolean reveler();
    public abstract Piece getPiece();
    public abstract boolean removePiece( Piece p );
    public abstract TypeCase getType();
    public abstract TypeCase getTypeImage();

}
