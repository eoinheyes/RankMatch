import java.io.File;
public class Player {
    private String name;
    private double score;
    private double highScore;

    //Constructor
    public Player(String name, double score) {
        this.name = name;
        this.score = score;
    }
    //Getters
    public String getName() {
        return name;
    }
    public double getScore() {
        return score;
    }
    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public String toString() {
        return name + " has a score of " + score;
    }

    public void saveUserData() {
        // Implement logic to save user data to a file or database
        String file = "players.txt";
        try {
            java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(file, true));
            writer.println(name + "," + score);
            writer.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    public static String[] loadUserData(String name) {
        try {
            File file = new File("players.txt");

            // Check whether the file exists
            if (!file.exists()) {
                return null;
            }

            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
            String line;
            while((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(name)) {
                    reader.close();
                    return parts;
                }
            }
            reader.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return null; // Return null if user not found
    }
}
