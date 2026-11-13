import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Card Game!");
        System.out.println("How many players are playing?");
        Scanner scanner = new Scanner(System.in);
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        //Sets up the players and their high scores
        Player[] players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            String[] playerData = login(i);
            players[i] = new Player(playerData[0], Double.parseDouble(playerData[1]));;
        }


        game(players);
    }

    public static String[] login(int i) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Player "+ (i+1) +"'s name: ");
        String name = scanner.nextLine();
        //Checks if the player exists in players.txt
        if (Player.loadUserData(name) != null) {
            //An existing player is welcomed back and their high score is displayed.
            System.out.println("Welcome back, " + name + "! Your high score is: " + Player.loadUserData(name)[1]);
            return new String[]{name, Player.loadUserData(name)[1]};
        } else {
            //A new player is welcomed and starts with score 0.
            System.out.println("New player! Welcome, " + name + "!");
            return new String[]{name, "0"};
        }
    }
    public static void game(Player[] players) {
        PlayerGame[] playerGames = new PlayerGame[players.length];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < players.length; i++) {
            Player player = players[i];
            System.out.println(player.getName() + ", please select a rank to search for (2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace):");
            String rank = scanner.nextLine();

            System.out.println(player.getName() + ", please choose how many matching cards you need to find (2-4):");
            int matchesNeeded = scanner.nextInt();

            System.out.println(player.getName() + ", please enter your guess for how many cards will be dealt:");
            int guess = scanner.nextInt();

            scanner.nextLine(); //consumes newline character

            playerGames[i] = new PlayerGame(player.getName(), player.getScore(), rank, matchesNeeded, guess);
        }
        for (PlayerGame playerGame : playerGames) {
            Deck deck = new Deck();
            deck.shuffle();
            int cardsDealt = 0;
            int matchesFound = 0;
            while (matchesFound < playerGame.getMatchesNeeded() && deck.hasCards()) {
                Card dealtCard = deck.dealCard();
                System.out.println("Dealt card: " + dealtCard);
                cardsDealt++;
                if (Card.isSameRank(playerGame.getRank(), dealtCard)) {
                    matchesFound++;
                    System.out.println("Match found!");
                }
            }
            double score = scoreCalc(playerGame.getGuess(), cardsDealt, playerGame.getMatchesNeeded());
            System.out.println(playerGame.getName() + " needed to deal " + cardsDealt + " cards to find " + playerGame.getMatchesNeeded() + " matching cards of rank " + playerGame.getRank() + ". Your score is: " + score);
            if (score > playerGame.getScore()) {
                System.out.println("Congratulations! You've achieved a new high score!");
                playerGame.setScore(score);
                playerGame.saveUserData();
            }
        }
    }
    public static double scoreCalc(int guess, int cardsDealt, int matchesRequired) {
        //Formula for calculating the user's score.
        return Math.abs(guess - cardsDealt) / matchesRequired;
    }

    public static String userGuide() {
        return "Welcome to the Card Game!\n" +
                "The aim is to predict how many cards need to be dealt from a shuffled deck before a chosen number of cards of a particular rank are found.\n" +
                "Choose between 1 and 4 players.\n" +
                "\n" +
                "Each player enters their name.\n" +
                "\n" +
                "Each player selects a rank to search for (e.g. 2, 3, 4, ..., K, A).\n" +
                "\n" +
                "Each player chooses how many matching cards they need to find:\n" +
                "\n" +
                "    2 matches\n" +
                "\n" +
                "    3 matches\n" +
                "\n" +
                "    4 matches\n" +
                "\n" +
                "Each player enters their guess for how many cards will be dealt.\n";
    }
}