package Modele;

public class Mirage extends PointEau {

    public Mirage( int x, int y, int sable ){
        super( x, y, sable );
    }

    public boolean isExplore(){
        return false;
    }



    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.CaseEau;
        }
        return TypeCase.Mirage;
    }

}
