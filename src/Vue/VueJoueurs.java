package Vue;
import Modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VueJoueurs extends JPanel implements Observer{

    private Controleur ctrl;
    private ArrayList<VueJoueur> listJoueurs;

    public VueJoueurs( Controleur ctrl, int weigth, int heigth ){
        this.ctrl = ctrl;
        this.listJoueurs = new ArrayList<>();
        ArrayList< Joueur > tab = ctrl.getJeu().getJoueurs();

        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        this.setPreferredSize( new Dimension( weigth / 6, heigth ) );

        for( int i = 0; i < tab.size(); i++ ){
            VueJoueur VJ = new VueJoueur( ctrl, tab.get( i ), weigth / 6, heigth / tab.size() );
            this.listJoueurs.add( VJ );
            this.add( this.listJoueurs.get( i ) );
            this.add( Box.createVerticalStrut( 10 ) );
        }
        this.setBorder( BorderFactory.createEmptyBorder( 20, 20, 20, 20 ) );

    }

    @Override
    public void update(){
        for( VueJoueur VJ : this.listJoueurs ){
            VJ.update();
        }
        this.repaint();
    }

}
