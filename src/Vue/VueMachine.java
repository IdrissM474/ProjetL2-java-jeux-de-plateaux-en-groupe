package Vue;

import Modele.*;
import Controleur.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class VueMachine extends JPanel implements Observer {
    private Controleur ctrl;
    private Map< Piece, Image > pieces;

    private final static int TAILLE = 80;
    public VueMachine( Controleur CTRL ){
        this.ctrl = CTRL;
        this.ctrl.getJeu().addObserver( this );
        this.ctrl.getJeu().getDesert().addObserver( this );

        this.setPreferredSize( new Dimension( 4 * (TAILLE+20),TAILLE+40 ) );
        this.setMaximumSize(new Dimension( 4*(TAILLE+20),TAILLE+40 ));
        pieces = new HashMap<>();
        try{
            pieces.put( this.ctrl.getJeu().getDesert().getPieces()[ 0 ], ImageIO.read( new File("src/Images/Helice.png") ) );
            pieces.put( this.ctrl.getJeu().getDesert().getPieces()[ 2 ], ImageIO.read( new File("src/Images/Cristal.png") ) );
            pieces.put( this.ctrl.getJeu().getDesert().getPieces()[ 1 ], ImageIO.read( new File("src/Images/BoiteVitesse.png") ) );
            pieces.put( this.ctrl.getJeu().getDesert().getPieces()[ 3 ], ImageIO.read( new File("src/Images/SysNav.png") ) );
        } catch( IOException e ){
            System.out.println(" Erreur : Ipossible de charger les images de la machine, Vérifie le dossier source ");
            e.printStackTrace();
        }

    }


    @Override
    public void paintComponent( Graphics g ){
        super.paintComponent(g);
        Piece[] pieces = this.ctrl.getJeu().getDesert().getPieces();
        int offset = 20;
        for( int i = 0; i < pieces.length; i++ ){
            Piece p = pieces[ i ];
            Image img = this.pieces.get( p );
            int y = (getHeight() - this.TAILLE) / 2;
            int x = i * ( this.TAILLE +10 ) + offset;

            if( p.isRamasser() ){
                g.setColor( new Color( 12, 189, 118 ) );
                g.fillRect( x - 5, y - 5, this.TAILLE + 10, this.TAILLE + 10 );
            }

            g.drawImage( img, x, y, this.TAILLE, this.TAILLE, this );

        }


    }

    @Override
    public void update(){
        this.repaint();
    }

}

