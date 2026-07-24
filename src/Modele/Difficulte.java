package Modele;

public enum Difficulte {
    Novice,
    Normal,
    Elite,
    Legendaire;

    public int getNiveauTempete( int nbJ ){
        if( nbJ < 2 || nbJ > 5 ){
            throw new Error("Le nombre de Jouer donné n'est pas valide");
        }

        switch( this ){
            case Novice : return nbJ - 1;
            case Normal : return nbJ;
            case Elite : return nbJ + 1;
            case Legendaire : return nbJ + 2;
            default : return -1;
        }
    }

    public String toString(){
        switch( this ){
            case Normal : return "Normal";
            case Novice : return "Novice";
            case Elite : return "Elite";
            case Legendaire : return "Legendaire";
            default : return null;
        }
    }

}
