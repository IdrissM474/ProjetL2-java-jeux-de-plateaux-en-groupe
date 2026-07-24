package Modele;

import java.util.ArrayList;
import java.util.Collections;

public class Desert extends Observable {

    private Case[][] desert;
    private Case piste;
    private Case crash;
    private Case oeilTempete;
    private Piece[] pieces;
    public static final int SIZE = 5;

    public Desert(){
        // Pour initialiser de facon aleatoire le type des cases on ajoute toutes les cartes dans un tableau
        // puis on fait un Collections.shuffle() pour mélanger
        ArrayList<Case> collection = new ArrayList<>();
        for( int i = 0; i < 7; i++ ) {
            collection.add( new Engrenage(-1, -1, 0) );
            if( i < 4 ){
                collection.add( new Tunnel( -1, -1, 0 ) );
            }
        }

        collection.add( new Oasis( -1, -1, 0 ) );
        collection.add( new Oasis( -1, -1, 0 ) );

        collection.add( new Mirage( -1, -1, 0 ) );

        collection.add( new Piste( -1, -1, 0 ) );

        collection.add( new IdLigne( -1, -1, 0, PieceMachine.Helice ) );
        collection.add( new IdColonne( -1, -1, 0, PieceMachine.Helice ) );

        collection.add( new IdLigne( -1, -1, 0, PieceMachine.BoiteVitesse ) );
        collection.add( new IdColonne( -1, -1, 0, PieceMachine.BoiteVitesse ) );

        collection.add( new IdLigne( -1, -1, 0, PieceMachine.Cristal ) );
        collection.add( new IdColonne( -1, -1, 0, PieceMachine.Cristal ) );

        collection.add( new IdLigne( -1, -1, 0, PieceMachine.SystemeNavigation ) );
        collection.add( new IdColonne( -1, -1, 0, PieceMachine.SystemeNavigation ) );

        collection.add( new Crash( -1, -1, 0 ) );

        Collections.shuffle( collection );

        // Initialisation des Module.Case du desert
        this.pieces = new Piece[ 4 ];
        for( int i = 0; i < 4; i++ ){
            this.pieces[ i ] = new Piece( -1, -1, PieceMachine.values( i ) );
        }

        this.desert = new Case[ this.SIZE ][ this.SIZE ];
        for( int i = 0; i < this.SIZE; i++ ){
            for( int j = 0; j < this.SIZE; j++ ){
                if( i == 2 && j == 2 ){
                    this.desert[ i ][ j ] = new OeilTempete( i, j );
                    this.oeilTempete = this.desert[ i ][ j ];
                } else {
                    Case C = collection.remove(0);
                    C.setCoord( i, j );
                    this.desert[i][j] = C;
                    if (( (i % 2 == 0 && j % 2 == 0)) || ( ( ( i == 3 || i == 1 ) && j % 2 == 1) )  ) {
                        if( !( ( i == 0 ||i == 4 ) && ( j == 0 || j == 4 ) ) ) {
                            this.desert[ i ][ j ].ensable();
                        }
                    }

                    if( this.desert[ i ][ j ] instanceof Id){
                        int id = this.desert[ i ][ j ].getInt();
                        if( this.desert[ i ][ j ] instanceof IdLigne){
                            (this.pieces[ id ]).setX( i );
                            this.pieces[ id ].setIdL( this.desert[ i ][ j ] );
                        } else if( this.desert[ i ][ j ] instanceof IdColonne){
                            (this.pieces[ id ]).setY( j );
                            this.pieces[ id ].setIdC( this.desert[ i ][ j ] );
                        }
                    }

                    if( this.desert[ i ][ j ] instanceof Crash ){
                        this.crash = this.desert[ i ][ j ];
                    }
                    if( this.desert[ i ][ j ] instanceof Piste ){
                        this.piste = this.desert[ i ][ j ];
                    }

                }
            }
        }

        for( Piece p : this.pieces ){
            int x = p.getX();
            int y = p.getY();
            this.desert[ x ][ y ].setPiece( p );
            System.out.println(" La coordonné de la piece est :  " + x + " " + y );
        }

    }
    /*************************************** Fonction Getter ********************************************/
    public Case getCrash(){
        return this.crash;
    }
    public Case getCase( int i, int j ){
        if( i < 0 || i > 4 || j < 0 || j > 4 ){
            throw new Error("Out of Range methode getCase pour Desert");
        }
        return this.desert[ i ][ j ];
    }
    public Case getPiste(){
        return this.piste;
    }
    public Piece[] getPieces(){
        return this.pieces;
    }
    /***************************************Fin Fonction Getter ********************************************/


    //Méthodes qui cherchent tous les tunnels dans le désert et les renvois dans un tableau de Case en les mélangeant ;
    public ArrayList< Case > getTunnels(){
        ArrayList< Case > res = new ArrayList<>();
        for( int i = 0; i < this.SIZE; i++ ){
            for( int j = 0; j < this.SIZE; j++ ){
                if( this.desert[ i ][ j ].getType() == TypeCase.Tunnel ){
                    res.add( this.desert[ i ][ j ] );
                }
            }
        }
        Collections.shuffle( res );
        return res;
    }

    public String toString(){
        String des = "";
        for( int i = 0; i < 5; i++ ){
            for( int j = 0; j < 5; j++ ){
                des = des + this.desert[ i ][ j ] + " ";
            }
            des = des + '\n';
        }
        return des;
    }
    //Méthode qui fait une update des coordonnées de toute la pièce pour la bouger (car l'œil peut bouger et donc faire bouger les indices lignes ou colonnes en meme temps) ;
    public void updateCoordPiece(){
        for( Piece p : this.pieces ){
            if( p.isRamasser() ){
                continue;
            }
            int oldX = p.getX();
            int oldY = p.getY();
            p.updateCoord();
            // Nettoyer l'ancienne case seulement si elle a changé
            if( oldX != p.getX() || oldY != p.getY() ){
                this.desert[ oldX ][ oldY ].removePiece( p );
                this.desert[ p.getX() ][ p.getY() ].setPiece( p );
            }

        }

    }


    //Méthode qui teste si toutes les pièces sont ramassé et renvoi true si oui sinon false
    public boolean isPiecesRamasser(){
        for( Piece P : this.pieces ){
            if( !( P.isRamasser() ) ){
                return false;
            }
        }
        return true;
    }

    //Fonction qui permet d'avoir le voisin d'une case d'une certaine Direction s'il existe en fonction d'une case et d'une certaine direction
    public Case getVoisin( Case C, Dir D ) {
        int x = C.getX();
        int y = C.getY();
        switch( D ){
            case N : x = x - 1; break;
            case S : x = x + 1; break;
            case E : y = y + 1; break;
            case W : y = y - 1; break;
            case Center : x = x; y = y; break;
            case NE : x = x - 1; y = y + 1; break;
            case NW : x = x - 1; y = y - 1; break;
            case SE : x = x + 1; y = y + 1; break;
            case SW : x = x + 1; y = y - 1; break;
            }
        if(     ( x >= 0 && x <= this.SIZE - 1 && y >= 0 && y <= this.SIZE - 1 ) &&
                !( x == this.oeilTempete.getX() && y == this.oeilTempete.getY() )
                 ){
            return this.desert[ x ][ y ];
        }
        return null;
    }

    //Fonction qui permet de calculer la quantité de sable dans tout le désert
    public int quantiteSable(){
        int val = 0;
        for( int i = 0; i < this.SIZE ; i++ ){
            for( int j = 0; j < this.SIZE; j++ ){
                val = val + this.desert[ i ][ j ].getNiveauSable();
            }
        }
        return val;
    }

   //Fonction de l'action de la carte tempete souffler, bouge l'œil de la tempête f fois dans une direction opposé à celle pris en paramètre en permutant avec des cases
    public void souffler( Dir D, int f ){
        for( int i = 0; i < f; i++ ){
            Case C = this.getVoisin( this.oeilTempete, D.oppose() );
            if( C != null ){
                int newOeilX = C.getX();
                int newOeilY = C.getY();
                C.setCoord( this.oeilTempete.getX() , this.oeilTempete.getY() );
                this.desert[ this.oeilTempete.getX() ][ this.oeilTempete.getY() ] = C;
                this.desert[ this.oeilTempete.getX() ][ this.oeilTempete.getY() ].ensable();

                this.oeilTempete.setCoord( newOeilX, newOeilY );
                this.desert[ newOeilX ][ newOeilY ] = this.oeilTempete;
                this.notifyObservers();
            } else{
                break;
            }
        }
        this.updateCoordPiece();
    }

}
