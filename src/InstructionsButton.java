import javax.swing.*; // Checked and Done
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InstructionsButton extends JButton implements ActionListener {

    private ImageIcon duke;

    InstructionsButton() {
        super("Instructions");
        setBounds(300, 250, 125, 30);
        setFocusable(false);
        addActionListener(this);
        duke = new ImageIcon("Java Project Assets//duke.png");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JOptionPane.showMessageDialog(
                this.getParent(),
                "Instructions:\nThere are 3 levels in game. It gets gradually harder!\nMatch all pairs of cards to win!",
                "Message",
                JOptionPane.QUESTION_MESSAGE,
                duke
        );
    }
}
