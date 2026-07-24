package Modele;

public class Piece {
    private PieceMachine piece;
    private int x;
    private int y;
    private Case idL;
    private Case idC;
    private boolean isRamasser;

    public Piece( int x, int y, PieceMachine p ){
        this.x = x;
        this.y = y;
        this.piece = p;
        this.idL = null;
        this.idC = null;
        this.isRamasser = false;
    }
    /*************************************** Fonction Getter et Setter ********************************************/
    public int getX(){
        return this.x;
    }
    public int getY(){
        return this.y;
    }
    public void setX( int coordX ){
        this.x = coordX;
    }
    public void setY( int coordY ){
        this.y = coordY;
    }
    public void setIdL( Case C ){this.idL = C;this.x = C.getX();}
    public void setIdC( Case C ){this.idC = C;this.y = C.getY();}
    /***************************************Fin Fonction Getter et Setter ********************************************/



    public PieceMachine getType(){
        return this.piece;
    }

    public boolean isVisible(){
        if( this.idL != null && this.idC != null ){
            return ( this.idL.isReveler() && this.idC.isReveler() );
        }
        return false;
    }

    public boolean isRamasser(){
        return this.isRamasser;
    }

    public void ramasser(){
        this.isRamasser = true;
    }

    public void updateCoord(){
        this.x = this.idL.getX();
        this.y = this.idC.getY();
    }

}
