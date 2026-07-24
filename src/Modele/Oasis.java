package Modele;

public class Oasis extends PointEau {

    public Oasis( int x, int y, int sable ){
        super( x, y, sable );
    }

    public boolean isExplore(){
        return false;
    }


    @Override
    public TypeCase getType(){
        return TypeCase.Oasis;
    }

    @Override
    public void appliqueEffet( Jeu J ){
        for( Joueur j : J.getJoueurs() ){
            Case Casej = j.getCase();
            if( Casej.getX() == this.x && Casej.getY() == this.y ){
                j.addNiveauEau( 2 );
                System.out.println(" le nieau d'eau de " + j.getNom() + " après j.addNiveau( 2 ) " + j.getNiveauEau() );
            }
        }
    }

    @Override
    public TypeCase getTypeImage(){
        if( !this.isReveler ){
            return TypeCase.CaseEau;
        }
        return TypeCase.Oasis;
    }

}
