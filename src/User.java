import java.util.Comparator;

public class User implements Comparable<User> {
    String username;
    int score;

    public User( String username , int score) {
        this.score = score;
        this.username = username;
    }

    @Override
    public int compareTo(User that) {
        return that.getScore() - this.getScore();
    }

    @Override
    public String toString()
    {
        return this.getUsername() + " " + this.getScore();
    }
    //Getters and Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
