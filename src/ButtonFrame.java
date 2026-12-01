
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class ButtonFrame extends JFrame
{
    private final JButton plainJButton;
    private final JButton fancyJButton;

    public ButtonFrame()
    {
        super("Testing Buttons");
        setLayout(new FlowLayout());

        plainJButton = new JButton("Plain Button");
        add(plainJButton);

        fancyJButton = new JButton("Fancy Button");
        add(fancyJButton);

        ButtonHandler handler = new ButtonHandler();

        plainJButton.addActionListener(handler);
        fancyJButton.addActionListener(handler);
    }

    private class ButtonHandler implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent event)
        {
            JOptionPane.showMessageDialog(
                    ButtonFrame.this,
                    String.format(
                            "You pressed: %s",
                            event.getActionCommand()
                    )
            );
        }
    }
}
