
import java.awt.FlowLayout;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;

public class ComboBoxFrame extends JFrame
{
    private final JComboBox<String> imagesJComboBox;
    private final JLabel label;

    private static final String[] names =
            {"bug1.gif", "bug2.gif", "travelbug.gif", "buganim.gif"};

    public ComboBoxFrame()
    {
        super("Testing JComboBox");
        setLayout(new FlowLayout());

        imagesJComboBox = new JComboBox<String>(names);
        imagesJComboBox.setMaximumRowCount(3);

        label = new JLabel("Selected: bug1.gif");

        imagesJComboBox.addItemListener(
                new ItemListener()
                {
                    @Override
                    public void itemStateChanged(ItemEvent event)
                    {
                        if (event.getStateChange() == ItemEvent.SELECTED)
                        {
                            label.setText(
                                    "Selected: " +
                                            imagesJComboBox.getSelectedItem()
                            );
                        }
                    }
                }
        );

        add(imagesJComboBox);
        add(label);
    }
}
