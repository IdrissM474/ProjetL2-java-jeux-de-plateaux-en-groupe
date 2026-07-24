package Modele;

public class IdLigne extends Id {

    public IdLigne( int x, int y, int sable, PieceMachine p ){
        super( x, y, sable, p );
    }

    public String toString(){
        if( this.niveauSable >= 1 ){
            return "S";
        }
        return "l";
    }

    @Override
    public TypeCase getType(){
        switch( this.piece ){
            case Helice : return TypeCase.IdLHelice;
            case BoiteVitesse : return TypeCase.IdLBoiteVitesse;
            case Cristal : return TypeCase.IdLCristal;
            case SystemeNavigation : return TypeCase.IdLSysNav;
            default : return null;
        }
    }

    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.CaseIdL;
        }
        switch( this.piece ){
            case Helice : return TypeCase.IdLHelice;
            case BoiteVitesse : return TypeCase.IdLBoiteVitesse;
            case Cristal : return TypeCase.IdLCristal;
            case SystemeNavigation : return TypeCase.IdLSysNav;
            default : return null;
        }
    }

}
