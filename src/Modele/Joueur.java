package Modele;

public class Joueur extends Observable {
    private String nom;
    private Case currentC;
    private Role role;
    private int niveauEau;
    private int niveauEauMax;

    public Joueur( String nom, Role R, Case c ){
        this.nom = nom;
        this.currentC = c;
        this.role = R;
        switch( this.role ){
            case PorteuseEau : this.niveauEau = 6; this.niveauEauMax = 6; break;
            default : this.niveauEau = 5; this.niveauEauMax = 5; break;
        }
    }

    /*************************************** Fonction Getter ********************************************/
    public String getNom(){
        return this.nom;
    }

    public Case getCase(){
        return this.currentC;
    }

    public Role getRole(){
        return this.role;
    }

    public int getNiveauEau(){
        return this.niveauEau;
    }
    /***************************************Fin Fonction Getter ********************************************/

    //Méthode qui rajoute niv au niveau d'eau du joueur si ça ne dépasse pas le seuil max sinon on met son niveau d'eau au max.
    public void addNiveauEau( int niv ){
        if( this.niveauEau + niv <= this.niveauEauMax ){
            this.niveauEau = this.niveauEau + niv;
        } else{
            this.niveauEau = this.niveauEauMax;
        }
        this.notifyObservers();
    }

   //Méthode qui fait boire le joueur, c'est-à-dire enliven si possible 1 au niveau d'eau sinon renvoi une Error
    public void boire(){
        if( this.niveauEau > 0 ) {
            this.niveauEau = this.niveauEau - 1;
            this.notifyObservers();
        } else{
            throw new Error("le jouer n'a déjà plus d'eau");
        }
    }

    //Méthode permettant de déplacer le joueur vers une case pris en paramètre
    public void deplacer( Case C ){
        this.currentC =C;
        this.notifyObservers();
    }

}
