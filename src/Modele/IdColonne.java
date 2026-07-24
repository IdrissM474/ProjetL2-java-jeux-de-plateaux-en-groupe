package Modele;

public class IdColonne extends Id {

    public IdColonne( int x, int y, int sable, PieceMachine p ){
        super( x, y, sable, p );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "c";
    }

    public int getColonnePiece(){
        return this.y;
    }

    @Override
    public TypeCase getType(){
        switch( this.piece ){
            case Helice : return TypeCase.IdCHelice;
            case BoiteVitesse : return TypeCase.IdCBoiteVitesse;
            case Cristal : return TypeCase.IdCCristal;
            case SystemeNavigation : return TypeCase.IdCSysNav;
            default : return null;
        }
    }

    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.CaseIdC;
        }
        switch( this.piece ){
            case Helice : return TypeCase.IdCHelice;
            case BoiteVitesse : return TypeCase.IdCBoiteVitesse;
            case Cristal : return TypeCase.IdCCristal;
            case SystemeNavigation : return TypeCase.IdCSysNav;
            default : return null;
        }
    }

}
