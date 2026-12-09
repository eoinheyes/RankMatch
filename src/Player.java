import java.io.File;
public class Player {
    private String name;
    private double score;
    private double[] scores;
    private double card2Score;
    private double card3Score;
    private double card4Score;

    //Constructor
    public Player(String name, double score, double[] scores) {
        this.name = name;
        this.score = score;
        this.scores = scores;
        this.card2Score = scores[0];
        this.card3Score = scores[1];
        this.card4Score = scores[2];
    }
    //Getters
    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }
    public double[] getScores() {
        return scores;
    }
    public double getSpecifiedScore(int matchesNeeded) {
        if (matchesNeeded == 2) {
            return card2Score;
        } else if (matchesNeeded == 3) {
            return card3Score;
        } else if (matchesNeeded == 4) {
            return card4Score;
        }
        return 0; // Return 0 if matchesNeeded is not valid
    }
    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void setSpecifiedScore(int matchesNeeded, double newScore) {
        if (matchesNeeded == 2) {
            this.card2Score = newScore;
            this.scores[0] = newScore;
        } else if (matchesNeeded == 3) {
            this.card3Score = newScore;
            this.scores[1] = newScore;
        } else if (matchesNeeded == 4) {
            this.card4Score = newScore;
            this.scores[2] = newScore;
        }
    }
    public String toString() {
        return name + " has scores of " + java.util.Arrays.toString(scores);
    }

    public void saveUserData() {
        // Implement logic to save user data to a file or database
        String file = "players.txt";
        try {
            java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(file, true));
            writer.println(name + "," + scores[0] + "," + scores[1] + "," + scores[2]);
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
    public static String[] loadAllUserData() {
        try {
            File file = new File("players.txt");

            // Check whether the file exists
            if (!file.exists()) {
                return new String[0]; // Return an empty array if the file doesn't exist
            }

            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
            String line;
            java.util.List<String> userDataList = new java.util.ArrayList<>();
            while((line = reader.readLine()) != null) {
                userDataList.add(line);
            }
            reader.close();
            return userDataList.toArray(new String[0]);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return new String[0]; // Return an empty array in case of an exception
    }
}
