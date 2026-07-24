package Modele;

public enum PieceMachine {
    Helice,
    BoiteVitesse,
    Cristal,
    SystemeNavigation;

    public static PieceMachine values(int i) {
        switch( i ){
            case 0 : return Helice;
            case 1 : return BoiteVitesse;
            case 2 : return Cristal;
            case 3 : return SystemeNavigation;
            default : throw new Error("Probleme dans le values du type enumere Module.PieceMachine");
        }
    }
    public String toString(){
        switch (this){
            case Cristal :return "Cristal";
            case Helice:return "Helice";
            case BoiteVitesse:return "Boite De Vitesse";
            case SystemeNavigation:return "Systeme De Navigation";
            default:return null;
        }
    }
}
