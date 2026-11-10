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
            String[] playerData = login();
            players[i] = new Player(playerData[0], Integer.parseInt(playerData[1]));
        }

        Deck deck = new Deck();
        deck.shuffle();
        System.out.println("The game is ready to start! The deck has been shuffled.");
        game(deck, players);
    }

    public static String[] login() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        //Checks if the player exists in players.txt
        if (Player.loadUserData(name) > -1) {
            //An existing player is welcomed back and their high score is displayed.
            System.out.println("Welcome back, " + name + "! Your high score is: " + Player.loadUserData(name));
            Player player = new Player(name, Integer.parseInt(String.valueOf(Player.loadUserData(name))));
            return new String[]{name, String.valueOf(Player.loadUserData(name))};
        } else {
            //A new player is welcomed and starts with score 0.
            System.out.println("New player! Welcome, " + name + "!");
            return new String[]{name, "0"};
        }
    }
    public static void game(Deck deck, Player[] players) {
        Scanner scanner = new Scanner(System.in);
        for (Player player : players) {
            System.out.println(player.getName() + ", please select a suit to search for (Hearts, Diamonds, Clubs, Spades):");
            String suit = scanner.nextLine();
            System.out.println(player.getName() + ", please choose how many matching cards you need to find (2, 3, or 4):");
            int matchesNeeded = scanner.nextInt();
            System.out.println(player.getName() + ", please enter your guess for how many cards will be dealt:");
            int guess = scanner.nextInt();
            //Implement game logic here
        }
        deck.dealCard();;
    }
    public static int scoreCalculation(int guess, int cardsDealt, int matchesRequired) {
        //Implement scoring logic here
        return Math.abs(guess - cardsDealt) / matchesRequired; // Placeholder logic
    }

    public static String userGuide() {
        return "Welcome to the Card Game!\n" +
                "The aim is to predict how many cards need to be dealt from a shuffled deck before a chosen number of cards of a particular rank are found.\n" +
                "Choose between 1 and 4 players.\n" +
                "\n" +
                "Each player enters their name.\n" +
                "\n" +
                "Each player selects a suit to search for (e.g. Hearts, Diamonds, Clubs, Spades).\n" +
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