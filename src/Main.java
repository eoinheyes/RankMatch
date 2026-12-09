import java.util.Objects;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {
    //This ArrayList stores replay data for each game played, storing each string output during a game.
    private static final ArrayList<String> replayData = new ArrayList<>();
    public static void main(String[] args) {

        System.out.println("-----------------------------");
        System.out.println("    Welcome to RankMatch!    ");
        System.out.println("-----------------------------");
        Scanner scanner = new Scanner(System.in);
        int numPlayers;
        while(true) {
            System.out.println("How many players are playing?");
            try {
                numPlayers = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character
                if(numPlayers <= 0 || numPlayers > 4) {
                    System.out.println("Invalid input. Please enter a number between 1 and 4.");
                }
                else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Consume the invalid input
            }
            scanner.nextLine(); // Consume the input
        }


        //Sets up the players and their high scores
        Player[] players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            String[] playerData = login(i, scanner);
            players[i] = new Player(playerData[0], 0, new double[]{Double.parseDouble(playerData[1]), Double.parseDouble(playerData[2]), Double.parseDouble(playerData[3])});
        }
        game(players, scanner);
    }

    public static String[] login(int i, Scanner scanner) {
        System.out.print("Enter Player " + (i + 1) + "'s name: ");
        String name = scanner.nextLine();
        //Checks if the player exists in players.txt
        if (Player.loadUserData(name) != null) {
            //An existing player is welcomed back.
            System.out.println("Welcome back, " + name + "!");
            return Player.loadUserData(name);
        } else if (Objects.equals(name, "Computer")) {
            //A computer player is created with score 0.
            System.out.println("Computer player created!");
            return new String[]{name, "0", "0", "0"};
        }
        else {
            //A new player is welcomed and starts with score 0.
            System.out.println("New player! Welcome, " + name + "!");
            return new String[]{name, "0", "0", "0"};
        }
    }
    public static void game(Player[] players, Scanner scanner) {
        PlayerGame[] playerGames = new PlayerGame[players.length];

        // Each player selects their settings and plays their game in turn.
        for (int i = 0; i < players.length; i++) {
            Player player = players[i];
            String rank;
            int matchesNeeded;
            int guess;

            String[] rankOptions = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

            if (Objects.equals(player.getName(), "Computer")) {
                // Values are randomly generated for a computer player.
                rank = rankOptions[(int) (Math.random() * rankOptions.length)];
                System.out.println("Computer has chosen the rank: " + rank);

                matchesNeeded = (int) (Math.random() * 3) + 2;
                System.out.println("Computer has chosen to find " + matchesNeeded + " matching cards.");

                guess = (int) (Math.random() * 52) + 1;
                System.out.println("Computer has guessed that " + guess + " cards will be dealt.");
            }
            else {
                // Asks for a rank to search for.
                while (true) {
                    try {
                        System.out.println(player.getName() + ", please select a rank to search for (2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace): ");
                        rank = scanner.nextLine();

                        if (java.util.Arrays.asList(rankOptions).contains(rank)) {
                            break;
                        } else {
                            System.out.println("Invalid input. Please enter a valid rank.");
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Invalid input. Please enter a valid rank.");
                    }
                }
                // Asks for how many matches are needed in the game.
                while (true) {
                    try {
                        System.out.println(player.getName() + ", please choose how many matching cards you need to find (2-4): ");
                        matchesNeeded = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline character

                        if (matchesNeeded == 2 || matchesNeeded == 3 || matchesNeeded == 4) {
                            break;
                        } else {
                            System.out.println("Invalid input. Please enter a number between 2 and 4.");
                            scanner.nextLine(); // Consume the invalid input
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                        scanner.nextLine(); // Consume the invalid input
                    }
                }
                // Asks how many cards the player thinks will be dealt.
                while (true) {
                    try {
                        System.out.println(player.getName() + ", please enter your guess for how many cards will be dealt: ");
                        guess = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline character

                        if (guess > 0 && guess <= 52) {
                            break;
                        } else {
                            System.out.println("Invalid input. Please enter a number between 1 and 52.");
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                        scanner.nextLine(); // Consume the invalid input
                    }
                    scanner.nextLine(); // consumes newline character
                }
            }

            // Instantiates a PlayerGame object for the current player.
            playerGames[i] = new PlayerGame(player.getName(), player.getScore(), player.getScores(), rank, matchesNeeded, guess);
            PlayerGame playerGame = playerGames[i];

            // The current player's game is played.
            Deck deck = new Deck();
            deck.shuffle();

            int cardsDealt = 0;
            int matchesFound = 0;

            while (matchesFound < playerGame.getMatchesNeeded() && deck.hasCards()) {
                Card dealtCard = deck.dealCard();
                System.out.println("Dealt card: " + dealtCard);
                replayData.add(playerGame.getName() + " dealt: " + dealtCard);
                cardsDealt++;

                if (Card.isSameRank(playerGame.getRank(), dealtCard)) {
                    matchesFound++;
                    System.out.println("Match found!");
                    replayData.add(playerGame.getName() + " found a match! Total matches found: " + matchesFound);
                }
            }

            // Calculates and displays the player's score.
            double score = scoreCalc(playerGame.getGuess(), cardsDealt, playerGame.getMatchesNeeded());
            player.setScore(score);

            System.out.println(playerGame.getName() + " needed to deal " + cardsDealt + " cards to find " + playerGame.getMatchesNeeded() + " matching cards of rank " + playerGame.getRank() + ". "+playerGame.getName()+"'s score is: " + score);

            replayData.add(playerGame.getName() + " needed to deal " + cardsDealt + " cards to find " + playerGame.getMatchesNeeded() + " matching cards of rank " + playerGame.getRank() + ". Your score is: " + score);

            // Checks whether the player has achieved a new high score.
            if (score < playerGame.getSpecifiedScore(playerGame.getMatchesNeeded())) {
                System.out.println(playerGame.getName()+" has achieved a new high score!");
            }
            playerGame.setSpecifiedScore(playerGame.getMatchesNeeded(), score);
            playerGame.saveUserData();
        }

        // Final scores output.
        results(players);

        // High Score Leaderboards.
        System.out.println("Would you like to see the high score leaderboard? (Y/N)");
        String response = scanner.nextLine().toUpperCase();

        if (response.equals("Y")) {
            Leaderboards();
        }

        // Replay option.
        System.out.println("Would you like to view a replay? (Y/N)");
        response = scanner.nextLine().toUpperCase();

        if (response.equals("Y")) {
            for (String replayEntry : replayData) {
                System.out.println(replayEntry);
            }
        }
    }

    public static double scoreCalc(int guess, int cardsDealt, int matchesRequired) {
        //Formula for calculating the user's score.
        return (double) Math.abs(guess - cardsDealt) / matchesRequired;
    }
    public static void results(Player[] players) {
        System.out.println("Final Scores:");
        for (Player player : players) {
            System.out.println(player.getName() + " - Score: " + player.getScore());
        }
    }
    public static void Leaderboards() {
        for(int i = 2; i <= 4; i++) {
            System.out.println("Leaderboard for " + i + " matches:");
            String[] allUserData = Player.loadAllUserData();
            //The index is offset by 1 to fit the array index in the method.
            Player[] records = sortByScore(allUserData, i-1);
            // Print the sorted records
            for (Player record : records) {
                System.out.println(record.getName() + " - Score: " + record.getScore());
            }
        }
    }
    public static Player[] sortByScore(String[] allUserData, int matchesRequired) {
        Player[] allRecords = new Player[allUserData.length];
        for (int i = 0; i < allUserData.length; i++) {
            String[] data = allUserData[i].split(",");
            String name = data[0];
            double score = Double.parseDouble(data[matchesRequired]);
            allRecords[i] = new Player(name, score, new double[]{0, 0, 0});
        }
        //Remove players with a score of 0 (indicating they haven't played that mode yet)
        int validCount = 0;
        for (Player record : allRecords) {
            if (record.getScore() > 0) {
                validCount++;
            }
        }
        Player validRecords[] = new Player[validCount];
        int index = 0;
        for (Player record : allRecords) {
            if (record.getScore() > 0) {
                validRecords[index++] = record;
            }
        }
        // Sort the records by score
        for (int j = 0; j < validRecords.length - 1; j++) {
            for (int k = 0; k < validRecords.length - 1 - j; k++) {
                // The lower score is considered better.
                if (validRecords[k].getScore() > validRecords[k + 1].getScore()) {
                    Player temp = validRecords[k];
                    validRecords[k] = validRecords[k + 1];
                    validRecords[k + 1] = temp;
                }
            }
        }
        return validRecords;
    }
}