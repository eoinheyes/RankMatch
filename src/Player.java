import java.io.File;
public class Player {
    private String name;
    private int score;
    private int highScore;

    //Constructor
    public Player(String name, int score) {
        this.name = name;
        this.score = score;
        this.highScore = 0;
    }
    //Getters
    public String getName() {
        return name;
    }
    public int getScore() {
        return score;
    }
    public int getHighScore() {
        return highScore;
    }
    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }
    public String toString() {
        return name + " has a score of " + score;
    }

    public void saveUserData() {
        // Implement logic to save user data to a file or database
        String file = "players.txt";
        try {
            java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(file, true));
            writer.println(name + "," + highScore);
            writer.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    public static int loadUserData(String name) {
        try {
            File file = new File("players.txt");

            // Check whether the file exists
            if (!file.exists()) {
                return -1;
            }

            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(name)) {
                    reader.close();
                    //Returns the score as an integer
                    return Integer.parseInt(parts[1]);
                }
            }
            reader.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return -1; // Return -1 if user not found
    }
}
