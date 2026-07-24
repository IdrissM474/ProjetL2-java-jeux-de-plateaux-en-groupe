package Vue;

import Modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class VueCommande extends JPanel implements Observer {

    private Controleur ctrl;
    private ArrayList< JButton > ButtonAlpiniste;
    private JButton interagir;

    public VueCommande( Controleur Ctrl ){
        this.ctrl = Ctrl;
        this.ButtonAlpiniste = new ArrayList<>();
        boolean isExplorateur = this.ctrl.getCurrentJoueur().getRole() == Role.Explorateur;
        this.ctrl.getJeu().addObserver( this );
        this.ctrl.getJeu().getDesert().addObserver( this );

        this.setLayout( new GridLayout( 4, 3 ) );

        // Bouton NW
        JButton NW = new JButton("↖");
        this.add( NW );
        this.ButtonAlpiniste.add( NW );
        NW.setFocusable( false );
        NW.setVisible( isExplorateur );
        NW.addActionListener( e -> this.ctrl.action( Dir.NW ) );

        // Boutton N
        JButton N = new JButton("↑");
        this.add( N );
        N.setPreferredSize( new Dimension( 25, 30 ) );
        N.setFocusable( false );
        N.addActionListener( e -> this.ctrl.action( Dir.N ) );


        // Boutton NE
        JButton NE = new JButton("↗");
        this.add( NE );
        this.ButtonAlpiniste.add( NE );
        NE.setFocusable( false );
        NE.setVisible( isExplorateur );
        NE.addActionListener( e -> this.ctrl.action( Dir.NE ) );

        // Boutton W
        JButton W = new JButton("←");
        this.add( W );
        W.setFocusable( false );
        W.addActionListener( e -> this.ctrl.action( Dir.W ) );

        // Boutton Reveler
        JButton Reveler = new JButton("Reveler");
        this.add( Reveler );
        Reveler.setFocusable( false );
        Reveler.addActionListener( e -> this.ctrl.reveler() );

        // Boutton E
        JButton E = new JButton("→");
        this.add( E );
        E.setFocusable( false );
        E.addActionListener( e -> this.ctrl.action( Dir.E ) );

        // Boutton SW
        JButton SW = new JButton("↙");
        this.add( SW );
        this.ButtonAlpiniste.add( SW );
        SW.setFocusable( false );
        SW.setVisible( isExplorateur );
        SW.addActionListener( e -> this.ctrl.action( Dir.SW ) );

        // Button S
        JButton S = new JButton("↓");
        this.add( S );
        S.setFocusable( false );
        S.addActionListener( e -> this.ctrl.action( Dir.S ) );

        // Button SE
        JButton SE = new JButton("↘");
        this.add( SE );
        this.ButtonAlpiniste.add( SE );
        SE.setFocusable( false );
        SE.setVisible( isExplorateur );
        SE.addActionListener( e -> this.ctrl.action( Dir.SE ) );

        // Boutton Spe
        JButton Desable = new JButton("Desabler");
        this.add( Desable );
        Desable.setFocusable( false );
        Desable.addActionListener( e -> this.ctrl.desabler() );

        // Bouton Fin de de Tour
        JButton FinTour = new JButton( "FIn De Tour" );
        this.add( FinTour );
        FinTour.setFocusable( false );
        FinTour.addActionListener( e -> this.ctrl.progression() );

        // Boutton qui ramasse ou utilise le Tunnel
        this.interagir = new JButton( "Interagir" );
        this.add( this.interagir );
        this.interagir.setFocusable( false );
        this.interagir.setVisible( false );

    }

    @Override
    public void update(){
        Joueur J = this.ctrl.getJeu().getJoueurs().get(this.ctrl.getIdCurrentJoueur());
        Case C = J.getCase();

        boolean isExplorateur = this.ctrl.getCurrentJoueur().getRole() == Role.Explorateur;
        boolean isTunnelUtilisable = ( C.getTypeImage() == TypeCase.Tunnel && C.isReveler() );
        // On vérifie si une pièce est présente ET visible (pas encore ramassée).
        boolean isPiecePresente = ( C.getPiece() != null && C.getPiece().isVisible() );

        // Nettoyage des listeners
        ActionListener[] l = this.interagir.getActionListeners();
        for ( ActionListener a : l ) {
            this.interagir.removeActionListener( a );
        }

        // Logique d'affichage pour choisir quel button afficher en fonction de la situation
        if ( isPiecePresente ) {
            this.interagir.setText( "Ramasser" );
            this.interagir.addActionListener( e -> this.ctrl.ramasser() );
            this.interagir.setVisible( true );
        }
        else if ( isTunnelUtilisable ) {
            this.interagir.setText("Utiliser");
            this.interagir.addActionListener( e -> this.ctrl.utiliser() );
            this.interagir.setVisible( true );
        }
        else {
            // Si rien n'est possible, on cache le bouton
            this.interagir.setVisible( false );
        }

        // Mise à jour des boutons de l'Explorateur
        for ( JButton B : this.ButtonAlpiniste ) {
            B.setVisible( isExplorateur );
        }
    }

}
