package Modele;

public class Statut {
    private TypeStatut statut;
    private Joueur j; // Dans le cas où si la partie se fini par DefaiteEau, on connait le Joueur qui n'a plus d'eau

    public Statut(){
        this.statut = TypeStatut.EnCours;
        this.j = null;
    }

    public TypeStatut getStatut(){
        return this.statut;
    }

    public Joueur getJoueur(){
        return this.j;
    }

    public void setStatut( TypeStatut statut ){
        this.statut = statut;
    }

    public void setJoueur( Joueur J ){
        this.j = J;
    }

}
