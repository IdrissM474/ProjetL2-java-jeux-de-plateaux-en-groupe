package Modele;

public class CarteVagueChaleur extends CarteTempete{

    public CarteVagueChaleur(){
        super();
    }

    @Override
    public void appliqueEffet( Jeu J ){

        J.vagueChaleur();

    }

}
