package Modele;

public class CarteVentSouffle extends CarteTempete{

    private Dir D;
    private int f;

    public CarteVentSouffle( Dir d, int force ){
        super();
        this.D = d;
        this.f = force;
    }

    public Dir getD(){
        return this.D;
    }

    public int getF(){
        return this.f;
    }

    @Override
    public void appliqueEffet( Jeu J ){
        J.souffler( this.D, this.f );
    }

}
