package Vue;

import javax.swing.*;
import java.awt.*;

public class VueCarnet extends JPanel {
    private VueMachine VMachine;
    private VueConsole Vconsole;
    public VueCarnet(VueMachine m , VueConsole c ) {
        this.Vconsole = c;
        this.VMachine = m;

        this.VMachine.setOpaque(false);
        this.setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        this.setOpaque(false);

        this.add(Box.createVerticalStrut(10));
        this.add(Box.createVerticalStrut(10));
        this.add(VMachine);
        this.add(Box.createVerticalStrut(10));
        this.add(Box.createVerticalStrut(10));
        this.add(Vconsole);


        this.setBorder( BorderFactory.createEmptyBorder( 10, 10, 10, 10 ) );

    }
}
