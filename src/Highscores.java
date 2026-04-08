import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Highscores
{
    public static void addToHighScores(User user) throws IOException {
        String filePath = "Java Project Assets//Highscores.csv";
        FileWriter fw = new FileWriter(filePath, true);
        fw.append(user.getUsername());
        fw.append(",");
        fw.append(String.valueOf(user.getScore()));
        fw.append("\n");
        fw.close();
    }
    public static void printHighScores() throws IOException
    {
        ImageIcon duke = new ImageIcon("Java Project Assets//duke.png");
        List<User> highscores = new ArrayList<User>();
        String filePath = "Java Project Assets//Highscores.csv";
        String line;
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        while ((line = br.readLine()) != null)
        {
            String[] values = line.split(",");
            String username = values[0];
            int highscore = Integer.parseInt(values[1]);
            highscores.add(new User(username, highscore));
        }
        br.close();
        Collections.sort(highscores);
        StringBuilder message = new StringBuilder("User Scores:\n");
        for (User userScore : highscores) {
            message.append(userScore.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, message.toString(), "User Scores", JOptionPane.INFORMATION_MESSAGE,duke);
    }
}
