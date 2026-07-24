package Modele;

import java.awt.*;

public class OeilTempete extends Case {

    public OeilTempete( int i, int j ){
        super( i, j );
    }

    public String toString(){
        return " ";
    }

    @Override
    public void setCoord( int x, int y ){
        this.x = x;
        this.y = y;
    }

    @Override
    public void ensable(){}

    @Override
    public void desable(){}

    @Override
    public int getInt(){ return -1; }

    @Override
    public void setPiece( Piece p ){}

    @Override
    public Color getColor(){
        return ( new Color( 255, 255, 255 ) );
    }

    @Override
    public boolean isEnsable(){
        return false;
    }

    @Override
    public int getNiveauSable() {
        return 0;
    }

    @Override
    public boolean reveler(){
        return false;
    }

    @Override
    public boolean  isReveler(){
        return true;
    }

    @Override
    public void appliqueEffet( Jeu J ){}

    @Override
    public Piece getPiece(){
        return null;
    }

    @Override
    public Color getColorSable(){
        return null;
    }

    @Override
    public TypeCase getType(){
        return TypeCase.OeilTempete;
    }

    @Override
    public TypeCase getTypeImage(){
        return TypeCase.OeilTempete;
    }

    @Override
    public boolean removePiece( Piece p ){
        return false;
    }

}

