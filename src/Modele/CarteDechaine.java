package Modele;

public class CarteDechaine extends CarteTempete {

    public CarteDechaine(){

    }

    @Override
    public void appliqueEffet( Jeu J ){
        J.dechainer();
    }

}
