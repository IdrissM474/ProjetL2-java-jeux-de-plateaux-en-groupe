package Modele;

public enum Dir {
    N, // nord, en Haut
    S, // sud, en Bas
    E, // Est, à Droite
    W, // West, a Gauche
    Center,// Center, au centre

    NE, // NordEst, en Haut à Droite
    NW, // NordWest, en Haut à Gauche
    SE, // SudEst, en Bas à Droite
    SW // SudWest, en Bas Gauche
    ;

    public Dir oppose() {
        switch( this ){
            case N : return S;
            case S : return N;
            case E : return W;
            case W : return E;
            case NE : return SW;
            case NW : return SE;
            case SE : return NW;
            case SW : return NE;
            case Center : return Center;
            default : return null;
        }

    }
}