package Vue;

import Modele.*;
import Controleur.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VueInfo extends JPanel implements Observer{
    private Controleur ctrl;

    ArrayList< JLabel > labels;


    public VueInfo( Controleur controleur ){
        this.ctrl = controleur;
        ArrayList< String > infos = this.ctrl.getInfos();
        this.labels = new ArrayList<>();
        this.setLayout( new BoxLayout( this, BoxLayout.X_AXIS ) );
        this.ctrl.getJeu().addObserver( this );
        this.ctrl.getJeu().getDesert().addObserver( this );

        for( int i = 0; i < infos.size(); i++ ){
            this.add( Box.createHorizontalStrut( 25 ) );
            JLabel info = new JLabel( infos.get( i ) );
            info.setFont( new Font( Font.MONOSPACED, Font.BOLD, 20 ) );
            this.labels.add( info );
            this.add( info );
            this.add( Box.createHorizontalStrut( 50 ) );
        }

    }

    @Override
    public void update(){

        ArrayList< String > infos = this.ctrl.getInfos();
        for( int i = 0; i < infos.size(); i++ ){
            String newInfo = infos.get( i );
            this.labels.get( i ).setText( newInfo );
        }



    }

}
