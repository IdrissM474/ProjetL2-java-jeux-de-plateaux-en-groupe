package Vue;
import Modele.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import Controleur.*;

public class VueModele implements Observer{

    private JFrame frame;

    private VueInfo VInfo;
    private VueJoueurs VJoueurs;
    private VuePlateau VPlateau;
    private VueCarnet Vcarnet;

    public VueModele( Controleur CTRL ){
        this.frame = new JFrame( "Jumanji" );
        this.frame.setContentPane(new VueBack("src/Images/background.png"));
        
        this.VInfo = new VueInfo( CTRL );
        this.VInfo.setOpaque(false);
        
        this.VPlateau = new VuePlateau( CTRL );
        this.VPlateau.setOpaque(false);

        //Création du VueCarnet
        VueMachine Vmachine = new VueMachine(CTRL);
        CTRL.setConsole(new VueConsole(CTRL, 2000, 2000));
        VueConsole Vconsole = CTRL.getConsole();
        this.Vcarnet = new VueCarnet(Vmachine,Vconsole);

        this.VJoueurs = new VueJoueurs( CTRL, 2000, 2000 );
        CTRL.getJeu().addObserver( this );
        this.VJoueurs.setOpaque(false);

        frame.setLayout( new BorderLayout() );
        
        frame.add( VInfo, BorderLayout.NORTH );
        frame.add( VPlateau, BorderLayout.CENTER );
        frame.add(Vcarnet,BorderLayout.EAST);
        frame.getContentPane().add( VJoueurs, BorderLayout.WEST );




        frame.setExtendedState( JFrame.MAXIMIZED_BOTH );
        frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        frame.setVisible( true );

    }

    private void terminePartie( Statut statut ){

        String mes;
        switch( statut.getStatut() ){
            case DefaiteEau : mes = "" + statut.getJoueur().getNom() + " n'a plus d'eau ... \n            Partie Perdu !!!"; break;
            case DefaiteTempete : mes = "La surpuissante tempete vous a emporté ... \n            Partie Perdu !!!"; break;
            case DefaiteSable : mes = "Le Sable Mouvant vous emporte AHAAHA!... \n            Partie Perdue !!!"; break;
            case Victoire : mes = "Vous avez réussi a faire demarrer la machine \n          VICTOIRE !!!"; break;
            default : return;
        }
        JOptionPane.showMessageDialog( this.frame,mes );
        this.frame.dispose();
        System.exit(0);
        new VueAcceuil(new ControleurAcceuil());
    }

    @Override
    public void update(){
        VInfo.update();
        VJoueurs.update();
        VPlateau.update();
        this.terminePartie( this.VPlateau.getJeu().checkStatut() );
    }

}
