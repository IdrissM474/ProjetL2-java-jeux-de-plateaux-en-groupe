package Controleur;
import Modele.*;
import Vue.*;

import java.util.ArrayList;

public class Controleur {

    private Jeu J;
    private Joueur currentJoueur;
    private int idCurrentJoueur;
    private ModeAction mode;
    private int nbActions;
    private final static int maxNbActions = 6;
    private VueConsole console;
    public Controleur( Jeu J ){
        this.J = J;
        this.currentJoueur = this.J.getJoueurs().get( 0 ); // Ne pas faire de vérification, car un Jeu a au minimum 2 Joueurs
        this.idCurrentJoueur = 0;
        this.mode = ModeAction.Deplacement;
        this.nbActions = this.maxNbActions;
    }
    /*************************************** Fonction Getter et Setter ********************************************/
    public Jeu getJeu(){
        return this.J;
    }

    public Joueur getCurrentJoueur(){
        return this.currentJoueur;
    }

    public VueConsole getConsole(){
        return this.console;
    }

    public void setConsole(VueConsole console) {
        this.console = console;
    }

    public int getIdCurrentJoueur(){
        return this.idCurrentJoueur;
    }
    /***************************************Fin Fonction Getter et Setter ********************************************/

    /***Méthode qui change de joueur suivant l'ordre du jeu
     @Fonctionement : Incrémente l'indice du joueur courant de facon circulaire, remet le mode à deplacement, recharge le nombre d'actions à maxNbActions,
     et affiche un message de changement de joueur dans la console.
     ***/
    public void nextJoueur(){
        this.idCurrentJoueur = ( ( this.idCurrentJoueur + 1 ) % this.J.getJoueurs().size() );
        this.currentJoueur = this.J.getJoueurs().get( this.idCurrentJoueur );
        this.mode = ModeAction.Deplacement;
        console.log("\n--------------- CHANGEMENT DE JOUEUR ! ---------------\n");
        this.nbActions = this.maxNbActions;
    }

    /***Méthode qui gère les actions à double appui
     @param : modeAct : le mode action ciblé
     @Fonctionement : Si le mode courant est le meme que celui pris en paramètre alors, on lance l'action sinon on bascule
     le mode courant en mode pris en paramètre
     ***/
    public void doubleAction( ModeAction modeAct ){
        if( this.mode == modeAct ){
            this.action( Dir.Center );
        } else{
            this.mode = modeAct;
        }
    }
    /*****************************************************ActionDoubleAppui*********************************************/
    public void reveler(){
        this.doubleAction( ModeAction.Reveler );
    }

    public void desabler(){
        this.doubleAction( ModeAction.Desabler );
    }

    public void ramasser(){
        this.doubleAction( ModeAction.Ramasser );
    }

    public void utiliser(){
        this.doubleAction( ModeAction.UtiliserTunnel );
    }
    /*****************************************************FinActionDoubleAppui*********************************************/


    /***Méthode qui exécute l'action du joueur courant dans la direction donnée
     @param : D : la direction de l'action
     @Fonctionement : récupère la case voisine dans la direction D, puis selon le mode courant effectue la bonne action.
     Si l'action réussit, décrémente le nbActions, notifie les observateurs et log le bon message dans la console.
     Sinon affiche un message d'erreur dans la console. Le mode est toujours réinitialisé à Deplacement en fin d'appel, meme si l'action a échoué
     ou si nbAction = 0.
     ***/
    public void action( Dir D ){
        Case C = this.J.getDesert().getVoisin( this.currentJoueur.getCase(), D );
        if( C != null && this.nbActions > 0 ){
            boolean etatAction = false;
            String mes = "";
            switch( this.mode ){
                case Reveler : if( D == Dir.Center ){ etatAction = this.J.reveler( this.idCurrentJoueur, this.currentJoueur.getCase() );mes ="🔍 " + currentJoueur.getNom() + "( "+currentJoueur.getRole()+ " )"+" révèle une case "+C.getType().toString(); } break;
                case Desabler : etatAction = this.J.desabler( C ); if( this.currentJoueur.getRole() == Role.Archeologue ){ this.J.desabler( C ); } ;mes ="⛏️ " + currentJoueur.getNom() +"( "+currentJoueur.getRole()+ " )" +" désable la case " + C.getPosition(); break;
                case Deplacement : etatAction = this.deplacer( D ); if( etatAction ){ mes = "➤ " + currentJoueur.getNom() +"( "+currentJoueur.getRole()+ " )" +" se déplace vers " + D; } break;
                case Ramasser : etatAction = this.J.ramasser( C ); mes = "🎒 " + currentJoueur.getNom() +"( "+currentJoueur.getRole()+ " )" + " ramasse une pièce";break;
                case UtiliserTunnel : etatAction = this.J.deplacerParTunnel( this.currentJoueur ); mes ="🚇 " + currentJoueur.getNom() + "( "+currentJoueur.getRole()+ " )"+ " utilise un tunnel" ;break;
                default : etatAction = false; break;
            }
            if( etatAction ){
                this.currentJoueur.notifyObservers();
                this.nbActions = this.nbActions - 1;
                console.log(mes);
                this.J.notifyObservers();
                this.J.getDesert().notifyObservers();
            }
            else {
                console.log("✗ Action impossible");
            }
        } else if (this.nbActions<=0) {
            console.log("✗ Plus d'actions disponibles !");
        }
        this.mode = ModeAction.Deplacement; /*** On réinitialise la valeur de l'attribut mode à l'extérieur
                                                 du if pour s'assurer que le controleur revienne au bon mode
                                                 même si aucune action n'a été faite ***/
    }

    /***Méthode privée qui déplace le joueur courant dans une direction donnée
     @param : D : la direction du déplacement
     @Return : renvoi true si le déplacement a réussi, false si la case voisine est null, si nbActions = 0 ou si le déplacement
     est refusé par les régles du jeu
     ***/
    private boolean deplacer( Dir D ){
         Case C = this.J.getDesert().getVoisin( this.currentJoueur.getCase(), D );
        if( this.nbActions > 0 && C != null ) {
            return this.J.deplacerJoueur( this.idCurrentJoueur, C );
        }
        return false;
    }

    /***Méthode qui termine le tour du joueur courant et prépare le tour suivant
     @Fonctionement : affiche un encadré de fin de tour dans la console, tire les cartes tempete du tour et affiche les effets dans la console,
     puis change de joueur et notify tous les observateurs
     ***/
    public void progression(){
        // Tire les carteTempete pour le Jeu et applique leurs effets
        String nom = this.currentJoueur.getNom();
        int size = nom.length();
        String mes = " Fin de tour de " + nom;
        String space = "-".repeat( ( 52 - mes.length() ) / 2 );
        console.log(space + mes + " " + space + " \n");
        this.J.tirageCarteTempete();
        for (String s : this.J.getLogsTempete()){
            console.log(s);
        }
        // Changement du currentJoueur
        Joueur pastJoueur = this.currentJoueur;
        this.nextJoueur();
        pastJoueur.notifyObservers();
        this.currentJoueur.notifyObservers();
        this.J.getDesert().notifyObservers();
        this.J.notifyObservers();
    }
    /***Méthode qui retourne une liste d'informations sur l'état courant de la partie
     @return : une liste de chaines contenant, le nombre d'actions restantes du joueur courant, le niveau de difficulté de la partie,
     le niveau de tempete actuel,
     la quantité de sable restant avant la DefaiteSable
     et le nombre de cartes tempete à piocher en fin de tour
     ***/
    public ArrayList< String > getInfos(){
        ArrayList< String > infos = new ArrayList< String >();
        infos.add( "NB Action : " + this.nbActions ); // Nombre Action restante du Joueur courant
        infos.add( "Diffculte : " + this.J.getDifficulte().toString() ); // Sur le niveau de Difficulte de la partie
        infos.add( "Niveau Tempete : " + this.J.getNiveauTempete() ); // Niveau Temepte Actuel du Jeu
        infos.add( "Tonne Sable Restant : " + ( this.J.getMaxSable() - this.J.getDesert().quantiteSable() ) ); // Tonne de sable restant avant ensablissement
        infos.add( "Carte a piocher : " + J.getNbTirage() ); // Nombre de carteTempete a piocher à la fin du tour
        return infos;
    }

}
