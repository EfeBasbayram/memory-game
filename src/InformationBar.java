import javax.swing.*; // Checked and Done
import java.awt.*;

public class InformationBar extends JLabel
{
    InformationBar()
    {
        setFont(new Font("Lucida Fax",  Font.BOLD, 30));
        setForeground(Color.WHITE);
        if (GameLogic.getCurrentLevel() == 1 ) setBackground(new Color(85, 130, 163));
        else if (GameLogic.getCurrentLevel() == 2 ) setBackground(new Color(127, 73, 161));
        else if (GameLogic.getCurrentLevel() == 3 ) setBackground(new Color(158, 32, 20));
        setOpaque(true);
        setPreferredSize(new Dimension(520, 40));
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        updateInformationLabel(this);
    }

    static void updateInformationLabel(InformationBar bar) // function to update the tries left
    {
        int levelSpacing = 2;
        bar.setText(String.format("LEVEL %s %" + levelSpacing + "s Tries Left : %s", GameLogic.getCurrentLevel(), "", GameLogic.getTriesLeft()));
        if (GameLogic.getCurrentLevel() == 1 ) bar.setBackground(new Color(85, 130, 163));
        else if (GameLogic.getCurrentLevel() == 2 ) bar.setBackground(new Color(127, 73, 161));
        else if (GameLogic.getCurrentLevel() == 3 ) bar.setBackground(new Color(158, 32, 20));

    }
}
