
package Vue;
import Modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;

public class VuePlateau extends JPanel implements Observer {

    private Controleur ctrl;
    private VueDesert VDesert;
    private VueCommande VCommande;

    public VuePlateau( Controleur CTRL ){

        this.ctrl = CTRL;
        this.VDesert = new VueDesert( this.ctrl );
        this.VDesert.setOpaque(false);
        this.VCommande = new VueCommande( this.ctrl );
        this.VCommande.setOpaque(false);

        this.setLayout( new BorderLayout() );
        this.add( VDesert, BorderLayout.CENTER );
        this.add( VCommande, BorderLayout.SOUTH );

    }

    public Jeu getJeu(){
        return this.ctrl.getJeu();
    }

    @Override
    public void update(){
        this.VDesert.update();
        this.VCommande.update();
    }



}
