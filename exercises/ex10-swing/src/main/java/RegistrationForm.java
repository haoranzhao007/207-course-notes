import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Run {@code main} to compare the form with the target screenshot in the notes.
 * The form uses nested panels to stack the two labelled text fields
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form with one row for each name and a centred button row.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

    JPanel firstNameRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    firstNameRow.add(new JLabel("First name:"));
    firstNameRow.add(new JTextField(12));
    panel.add(firstNameRow);

    JPanel lastNameRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    lastNameRow.add(new JLabel("Last name:"));
    lastNameRow.add(new JTextField(12));
    panel.add(lastNameRow);

    JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
    buttonRow.add(new JButton("Submit"));
    buttonRow.add(new JButton("Cancel"));
    panel.add(buttonRow);

    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
