package Modele;

import java.util.*;

import static Modele.TypeEquipement.*;

public class Jeu extends Observable{
    private Desert desert;
    private ArrayList< Joueur > joueurs;
    private Stack< CarteEquipement > pileCarteEquipement;
    private Stack< CarteTempete > pileCarteTempete;
    private Stack< CarteTempete > AutrePileCarteTempete;
    private ArrayList< Case > tunnels;
    private Statut statut ;
    private Difficulte nivDifficulte;
    private int niveauTempete;
    private final int maxTempete = 7;
    private final int[] NbCarteTempete = { 1, 2, 3, 4, 5, 6 };
    private final int maxSable = 48;
    private ArrayList<String> logTempete = new ArrayList<>();


    /** Constructeur de la classe jeu
     @param : noms : Liste des noms des joueurs (entre 2 et 5), d : Niveau de difficulté choisi pour la partie
     @Fonctionement : initialise le désert, les joueurs avec des roles aléatoires, les piles de cartes équipement et tempete et
     le niveau de tempete selon la difficulté.
     Leve une Error si le nombre de joueurs est invalide
     ***/
    public Jeu( ArrayList< String > noms, Difficulte d ){

        if( noms.size() < 2 || noms.size() > 5 ){
            throw new Error("Le nombre de Joueur doit être entre 2 et 5");
        }

        // Tableau qui contient tous les Roles possible dans un ordre aléatoire
        ArrayList< Role > roles = new ArrayList<>();
        roles.add( Role.Archeologue );
        roles.add( Role.Alpiniste );
        roles.add( Role.Explorateur );
        roles.add( Role.Meteorologue );
        roles.add( Role.Navigatrice );
        roles.add( Role.PorteuseEau );
        Collections.shuffle( roles );

        TypeEquipement[] typeEquipement = { BouclierSolaire, BouclierSolaire, BouclierSolaire, BouclierSolaire,
                                            JetPack, JetPack, JetPack,
                                            Terrassier, Terrassier,
                                            Accelerateur,
                                            ReserveEau,
                                            Telescope};

        this.desert = new Desert();
        this.joueurs = new ArrayList<>();
        this.pileCarteEquipement = new Stack<>();
        this.pileCarteTempete = new Stack<>();
        this.AutrePileCarteTempete = new Stack<>();
        this.tunnels = this.desert.getTunnels();
        this.statut = new Statut();
        this.nivDifficulte = d;
        this.niveauTempete = this.nivDifficulte.getNiveauTempete( noms.size());

        for( int i = 0; i < noms.size(); i++ ) {
            this.joueurs.add(new Joueur(noms.get( i ), roles.remove(0), (this.desert).getCrash()));
        }

        for( int i = 0; i < typeEquipement.length; i++ ){
            pileCarteEquipement.add( new CarteEquipement( typeEquipement[ i ] ) );
        }
        // On mélange la pile de Carte Equipement
        Collections.shuffle(pileCarteEquipement);



        // Initialisation de la pile CarteTempete
            // Initialisation des CarteVentSouffle selon les regles du Jeu
        ArrayList< Dir > C = new ArrayList<>();

        for( Dir D : new Dir[]{ Dir.N, Dir.S, Dir.W, Dir.E } ){
            // 3 CarteVentSouffle de force 1 dans chaque Direction cardinal
            for( int i = 0; i < 3; i++ ) {
                this.pileCarteTempete.add(new CarteVentSouffle( D, 1 ) );
            }
            // 2 CarteVentSouffle de force 2 dans chaque Direction cardianl
            for( int i = 0; i < 2; i++ ){
                this.pileCarteTempete.add( new CarteVentSouffle( D, 2 ) );
            }
            C.add( D );
        }
            // 1 Carte VentSouffle de force 3 dans une unique Direction aléatoire
        Collections.shuffle( C );
        this.pileCarteTempete.add( new CarteVentSouffle( C.get( 0 ), 3 ) );

            // 4 CarteVagueChaleur
        for( int i = 0; i < 4; i++ ){
            this.pileCarteTempete.add( new CarteVagueChaleur() );
        }
            // 3 CarteDechaine
        for( int i = 0; i < 3; i++ ){
            this.pileCarteTempete.add( new CarteDechaine() );
        }
            // Melange des carteTempete
        Collections.shuffle( this.pileCarteTempete );

    }
    /*************************************** Fonction Getter ********************************************/
    public int getMaxTempete() {
        return maxTempete;
    }

    public int getNiveauTempete() {
        return niveauTempete;
    }

    public Desert getDesert(){
        return this.desert;
    }

    public int getMaxSable(){
        return this.maxSable;
    }

    public Statut getStat() {
        return this.statut;
    }


    public Difficulte getDifficulte(){
        return this.nivDifficulte;
    }

    public ArrayList< Joueur > getJoueurs(){
        return this.joueurs;
    }
    /***************************************Fin Fonction Getter ********************************************/

    /**Méthode pour rechercher l'indice d'un joueur qui a pour role ALPINISTE
     @return  : renvoi l'indice de celui ci si il existe sinon renvoi -1
     ***/
    private int idAlpiniste(){
        for( int i = 0; i < this.joueurs.size(); i++ ){
            if( this.joueurs.get( i ).getRole() == Role.Alpiniste ){
                return i;
            }
        }
        return -1;
    }


    /**Méthode qui déplace un joueur dans une certaine case non null
     @param : int id : l'indice du joueur à déplacer, Case C : case ou l'on doit déplacer le joueur d'indice id
     @Fonctionement  : Deplce le joueur d'indice id vers la case C si elle n'est pas null, pas bloquée et
     si un la case C est bloqué, mais qu'il y a une Alpiniste dessus ou juste le joueur est un Alpiniste
     ***/
    public boolean deplacerJoueur( int id, Case C ){
        int idAlpiniste = this.idAlpiniste();
        boolean isCurrentAlpiniste = this.joueurs.get( id ).getRole() == Role.Alpiniste;
        if( C != null && idAlpiniste != -1 ){
            Joueur Alpiniste = this.joueurs.get( idAlpiniste );
            Case CaseAlpiniste = Alpiniste.getCase();
            Case Cid = this.joueurs.get( id ).getCase();
            if( C.equals( CaseAlpiniste ) || ( Cid.equals( CaseAlpiniste ) && C.getNiveauSable() <= 1 ) ){
                this.joueurs.get( id ).deplacer( C );
                this.desert.notifyObservers();
                this.notifyObservers();
                return true;
            }
        }
        if( C != null && ( this.joueurs.get( id ).getCase().getNiveauSable() < 2 || isCurrentAlpiniste  ) ){
            if( C.getNiveauSable() <= 1 || isCurrentAlpiniste ) {
                this.joueurs.get(id).deplacer(C);
                this.desert.notifyObservers();
                this.notifyObservers();
                return true;
            }
        }
        return false;
    }

    /***Méthode qui téléporte un joueur d'un tunnel révélé vers un autre tunnel révélé et non ensablé de facon aléatoire a chaque appel.
     @param : Le joueur à téléporter
     @return : renvoi true si la téléportation a réussi, false sinon (Case actuelle pas un tunnel, tunnel no révélé ou aucun tunnel disponible)
     ***/
    public boolean deplacerParTunnel( Joueur J ){
        Case C = J.getCase();
        if( C.getType() == TypeCase.Tunnel && C.isReveler() ){
            for( Case c : this.tunnels ){
                if( !( c.equals( C ) ) && c.isReveler() && !( c.isEnsable() ) ){
                    J.deplacer( c );
                    J.notifyObservers();
                    this.notifyObservers();
                    this.desert.notifyObservers();
                    Collections.shuffle( this.tunnels );
                    return true;

                }
            }
        }
        return false;
    }

    /***Méthode qui révèle une case et applique son effet si le joueur n'est pas bloqué
     @param : id : l'indice du joueur qui fait l'action, C : la case à révèler
     @return : renvoi true si l'action a réussi, false sinon si elle était déja révéler ou bloqué par du sable
     **/
    public boolean reveler( int id, Case C ){
        if( this.joueurs.get( id ).getCase().getNiveauSable() < 2  ) {
            if ( C.reveler() ) {
                C.appliqueEffet( this );
                this.notifyObservers();
                this.desert.notifyObservers();
                return true;
            }
        }
        return false;
    }
    /***Méthode qui retire un niveau de sable d'une case
     @param : C la case à désabler
     @return : renvoi true si le désablage a réussi (la case avait du sable), false si la case était déja sans sable.
      ***/
    public boolean desabler( Case C ){
        if( C.getNiveauSable() > 0 ){
            C.desable();
            this.notifyObservers();
            this.desert.notifyObservers();
            return true;
        }
        return false;
    }

    /***Méthode qui retire un niveau de sable d'une case.
     @param : C la case sur laquelle ramasser la pièce si elle existe
     @return : renvoi true si une pièce a été ramassé, false si la case n'en contenait pas
     ***/
    public boolean ramasser( Case C ){
        if( C.getPiece() == null ){
            return false;
        }
        Piece P = C.getPiece();
        P.ramasser();
        C.removePiece( P );
        this.notifyObservers();
        this.desert.notifyObservers();
        return true;
    }
    /*** Méthode qui applique l'effet de la carte tempete Le vent Souffle sur le jeu et vérifie si le sable atteint le seuil max.
     @param : D : la direction du vent, f : la force du vent (nombre de case à déplacer)
     @Fonctionement : décale le sable dans la direction D avec une force f via le désert, ajoute une entrée dans le log de tempete et
     passe le statut à DefaiteSable si la quantité totale de sable dépasse maxSable
     ***/
    public void souffler( Dir D, int f ){
        this.logTempete.add("🌪️ Vent " + D.oppose() + " de force " + f );
        this.desert.souffler( D, f );
        if( this.desert.quantiteSable() >= this.maxSable ){
            this.statut.setStatut( TypeStatut.DefaiteSable );
        }

        this.desert.notifyObservers();
        this.notifyObservers();
    }

    /***Méthode qui applique l'effet de la carte Tempete La tempete se déchaine et vérifie la condition de défaite avec la tempete
     @Fonctionement : Incrémente le niveau de tempete, ajoute une entrée dans la console et passe le statut du jeu à DefaiteTempete
     si le niveau de tempete actuel dépasse le seuil max
     ***/
    public void dechainer(){

        this.niveauTempete = this.niveauTempete + 1;
        this.logTempete.add("⚡ La tempête se déchaîne ! Niveau : " + this.niveauTempete);
        if( this.niveauTempete >= this.maxTempete ){
            this.statut.setStatut( TypeStatut.DefaiteTempete );
        }

        this.desert.notifyObservers();
        this.notifyObservers();

    }

    /***Méthode qui applique l'effet de la carte Tempete Vague de Chaleur à tous les joueurs hors tunnel
     @Fonctionement : chaque joueur qui n'est pas sur un tunnel perd 1 niveau d'eau. Si un joueur tombe à 0 eau ou moins, le statut passe
     DefaiteEau et le joueur responsable est enregistré dans le statut.
     ***/
    public void vagueChaleur(){
        this.logTempete.add("☀️ Vague de chaleur ! ");
        for( Joueur J : this.joueurs ){
            if( !( J.getCase().getType() ==  TypeCase.Tunnel ) ) {
                J.boire();
                if( J.getNiveauEau() <= 0 ){
                    this.statut.setStatut( TypeStatut.DefaiteEau );
                    this.statut.setJoueur( J );
                }
            }
        }
        this.desert.notifyObservers();
        this.notifyObservers();
    }

    /***Méthode qui retourne le nombre de cartes tempete à tirer ce tour-ci.
     @return : renvoi le nombre de tirages correspondant au niveau de tempete actuel dans le tableau NbCarteTempete ou
     0 si le niveau de tempete dépasse le seuil max
     ***/
    public int getNbTirage(){
        if( this.niveauTempete > this.NbCarteTempete.length ){
            return 0;
        }
        return this.NbCarteTempete[ this.niveauTempete - 1 ];
    }

    /***Méthode qui tire et applique les cartes tempete du tour.
     @Fonctionement : tire getNbTirage() cartes depuis pileCarteTempete et applique leur effet.
     Si la pile principale est vide, elle est reconstituée et mélangée à partir de AutrePileCarteTempete
     avant de continuer les tirages.
     ***/
    public void tirageCarteTempete(){
        int nbCartes = this.getNbTirage();
        for( int i = 0; i < nbCartes; i++ ){
            // SI la pile est vide, on la refait
            if( this.pileCarteTempete.isEmpty() ){
                this.pileCarteTempete.addAll( this.AutrePileCarteTempete );
                this.AutrePileCarteTempete.clear();
                Collections.shuffle( this.pileCarteTempete );
            }
            CarteTempete C = this.pileCarteTempete.pop();
            this.AutrePileCarteTempete.add( C );
            C.appliqueEffet( this );
            this.notifyObservers();
        }
    }
    /***Méthode qui vérifie si la partie est gagnée et met à jour le statu en conséquence
     @return : le statut actuel de la partie
     @Fonctionement : si toutes les pièces ont été ramassé et que tous les joueurs se trouvent sur la case Piste, le statut passe à Victoire.
     Sinon, le statut reste EnCours ou une défaite.
     ***/
    public Statut checkStatut(){
        if( this.desert.isPiecesRamasser() ) {
            boolean isGagne = true;
            Case P = this.desert.getPiste();
            for ( Joueur J : this.joueurs ){
                if( !( J.getCase().equals( P ) ) ){
                    isGagne = false;
                }
            }
            if( isGagne ){
                this.statut.setStatut( TypeStatut.Victoire );
            }
        }
        return this.statut;
    }

   /***Méthode qui retourne les entrées du log de tempete du tour et vide le log.
    @return : une copie de la liste des actions de tempete effectuées depuis le dernier appel (souffler, dechainer, vagueChaleur).
    Le log interne est vidé après l'appel ***/
    public ArrayList<String> getLogsTempete(){
        ArrayList<String> log = new ArrayList<>(this.logTempete);
        this.logTempete.clear();
        return log;
    }


}
