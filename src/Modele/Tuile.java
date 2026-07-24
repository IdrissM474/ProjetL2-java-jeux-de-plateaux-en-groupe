package Modele;

import java.awt.*;
import java.util.ArrayList;

public class Tuile extends Case {

    protected final Color colorDune = new Color( 236, 189, 101 );
    protected boolean isReveler;
    protected int niveauSable;
    protected ArrayList< Piece > objets;

    public Tuile( int i, int j) {
        super( i, j );
        this.niveauSable = 0;
        this.isReveler = false;
        this.objets = new ArrayList< Piece >();
    }

    public Tuile(int i, int j, int niv) {
        super( i, j );
        if (niv >= 0) {
            this.niveauSable = niv;
        }
        this.objets = new ArrayList<>();
        this.isReveler = false;
    }

    @Override
    public boolean removePiece( Piece p ){
        return ( this.objets.remove( p ) );
    }

    @Override
    public Piece getPiece(){
        for( Piece p : this.objets ){
            if( p.isVisible() ){
                return p;
            }
        }
        return null;
    }

    @Override
    public int getNiveauSable() {
        return this.niveauSable;
    }

    @Override
    public void setPiece( Piece p ){
        if( ( p != null ) && !( this.objets.contains( p ) ) ) {
            this.objets.add(p);
        }
    }

    public void setCoord( int x, int y ){
        this.x = x;
        this.y = y;
    }

    @Override
    public void ensable() {
        this.niveauSable = this.niveauSable + 1;
    }

    @Override
    public void desable() {
        if (this.niveauSable > 0) {
            this.niveauSable = this.niveauSable - 1;
        }
    }

    @Override
    public int getInt(){ return -1; }

    public String toString() {
        if (this.niveauSable == 1) {
            return "S";
        }
        return "";
    }

    @Override
    public boolean isReveler(){
        return this.isReveler;
    }

    @Override
    public Color getColor(){
        throw new Error("La Case est considéré comme une Tuile ( soit juste une Case simple sans effet )");
    }

    @Override
    public boolean isEnsable(){
        return ( this.niveauSable >= 1 );
    }

    @Override
    public boolean reveler(){
        if( this.niveauSable == 0 && !this.isReveler ){
            this.isReveler = true;
            return true;
        }
        return false;
    }



    @Override
    public void appliqueEffet( Jeu J ){}

    @Override
    public Color getColorSable(){
        Color C = new Color( 194, 178, 128 );
        if( this.niveauSable == 1 ){
            return C;
        }
        return C.darker();
    }

    @Override
    public TypeCase getType(){
        return TypeCase.Tuile;
    }

    @Override
    public TypeCase getTypeImage(){
        return TypeCase.Tuile;
    }

}
