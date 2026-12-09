import java.util.ArrayList;
import java.util.Scanner;
// Holds the games and play sessions and runs the text menu.
public class GameLibrary {
    private String name;
    private ArrayList<Game> games;
    private ArrayList<GameSession> sessions;
    private Scanner scanner;

    public GameLibrary(String name) {
        this.name = name;
        games = new ArrayList<Game>();
        sessions = new ArrayList<GameSession>();
        scanner = new Scanner(System.in);

        // sample games for testing
        games.add(new SinglePlayerGame("Zelda", "RPG", "SWITCH", "E"));
        games.add(new MultiPlayerGame("Mario Kart", "SPORTS", "SWITCH", "E", 4));
        games.add(new OnlineGame("Fortnite", "ACTION", "PC", "T", "NA-East"));
        games.add(new SinglePlayerGame("Minecraft", "PUZZLE", "PC", "E"));
        games.add(new MultiPlayerGame("FIFA", "SPORTS", "PLAYSTATION", "E", 2));
       }
    // Shows the menu again and again until the user types 0

    public void run() {
        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt();
            // each number calls the method for that menu option

            switch (choice) {
                case 1: printLibraryDetails(); break;
                case 2: listAll(); break;
                case 3: listByFilter(); break;
                case 4: listTopRated(); break;
                case 5: printGameDetails(); break;
                case 6: rateGame(); break;
                case 7: startSession(); break;
                case 8: printSessionLog(); break;
                case 9: addGame(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
    
    public String getName() { return name;} 
    
    public String toString(){
        //Returns a short summary of the library
        return name + ": " + games.size() + "games, " + sessions.size() + "session";
    }
    
    public boolean equals(Object other){
        //Two libraries are equal if they have thee same name
        if (other instanceof GameLibrary){
            GameLibrary l = (GameLibrary) other;
            return name.equals(l.name);
        }
        return false;
    }

    private void printMenu() {
        System.out.println("\n--- " + name + " ---");
        System.out.println("1. Print library details");
        System.out.println("2. List all games");
        System.out.println("3. List games by genre, platform, age rating");
        System.out.println("4. List top-rated games");
        System.out.println("5. Print game details");
        System.out.println("6. Rate a game");
        System.out.println("7. Start a game session");
        System.out.println("8. Print game session log");
        System.out.println("9. Add your own game");
        System.out.println("0. EXIT");
        System.out.print("Choice: ");
    }

    // Reads a whole number; returns -1 if the user typed something else
    private int readInt() {
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            scanner.nextLine();
            return n;
        }
        scanner.nextLine();
        return -1;
    }

    // Shows the games, returns the chosen one or null
    private Game chooseGame() {
        for (int i = 0; i < games.size(); i++) {
            System.out.println((i + 1) + ". " + games.get(i).getTitle());
        }
        System.out.print("Game number: ");
        int c = readInt();
        if (c >= 1 && c <= games.size()) {
            return games.get(c - 1);
        }
        System.out.println("Invalid game.");
        return null;
    }
    // Menu option 1: prints the library name, games, sessions and total minutes

        private void printLibraryDetails() {
        int total = 0;
        for (GameSession s : sessions) {
            total += s.getMinutes();
        }
        System.out.println("Library: " + name);
        System.out.println("Games: " + games.size());
        System.out.println("Sessions played: " + sessions.size());
        System.out.println("Total minutes played: " + total);
    }
    
    // Menu option 2: prints every game in the library
    private void listAll() {
        for (Game g : games) {
            g.printDetails();
        }
    }
    // Menu option 3: prints only the games that match a genre, platform or age rating
    private void listByFilter() {
        System.out.println("Filter by: 1. Genre  2. Platform  3. Age rating");
        int f = readInt();
        // the filter choice must be 1, 2 or 3
        if (f < 1 || f > 3) {
            System.out.println("Invalid filter.");
            return;
        }
        System.out.print("Enter the value (example: RPG, PC, E): ");
        String wanted = scanner.nextLine();
        // equalsIgnoreCase ignores capital letters, so rpg and RPG both match
        for (Game g : games) {
            if (f == 1 && g.getGenre().equalsIgnoreCase(wanted)) {
                g.printDetails();
            } else if (f == 2 && g.getPlatform().equalsIgnoreCase(wanted)) {
                g.printDetails();
            } else if (f == 3 && g.getAgeRating().equalsIgnoreCase(wanted)) {
                g.printDetails();
            }
        }
    }
    // Menu option 4: prints the games with an average rating of 4.0 or more
    private void listTopRated() {
        // found remembers whether at least one top-rated game was printed

        boolean found = false;
        for (Game g : games) {
            if (g.getAverageRating() >= 4.0) {
                g.printDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No top-rated games yet.");
        }
    }
    // Adds up the minutes of all the sessions of one game
        private int getTotalMinutes(Game game) {
        int total = 0;
        for (GameSession s : sessions) {
            if (s.getGame().equals(game)) {
                total += s.getMinutes();
            }
        }
        return total;
    }
    // Menu option 5: prints one game and the total minutes played on it
        private void printGameDetails() {
        Game g = chooseGame();
        if (g != null) {
            g.printDetails();
            System.out.println("   Total minutes played: " + getTotalMinutes(g));
        }
    }
    
    // Menu option 6: adds a rating from 1 to 5 to a game
    private void rateGame() {
        Game g = chooseGame();
        if (g != null) {
            System.out.print("Rating (1-5): ");
            int r = readInt();
            if (r >= 1 && r <= 5) {
                g.addRating(r);
                System.out.println("Rated!");
            } else {
                System.out.println("Rating must be 1 to 5.");
            }
        }
    }
    // Menu option 7: saves a play session (game and minutes played)
    private void startSession() {
        Game g = chooseGame();
        if (g != null) {
            System.out.print("Minutes played: ");
            int m = readInt();
            if (m > 0) {
                sessions.add(new GameSession(g, m));
                System.out.println("Session saved.");
            } else {
                System.out.println("Invalid time.");
            }
        }
    }
    // Menu option 8: prints all the saved play sessions
    private void printSessionLog() {
        if (sessions.size() == 0) {
            System.out.println("No sessions yet.");
        }
        for (GameSession s : sessions) {
            s.printSession();
        }
    }
    // Menu option 9: asks for the details and adds a new game of the chosen type
    private void addGame() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Genre (example: RPG): ");
        String genre = scanner.nextLine();
        System.out.print("Platform (example: PC): ");
        String platform = scanner.nextLine();
        System.out.print("Age rating (example: E, T, M): ");
        String age = scanner.nextLine();

        System.out.println("Type: 1. Single-player  2. Multi-player  3. Online");
        // 1 = SinglePlayerGame, 2 = MultiPlayerGame, 3 = OnlineGame
        int type = readInt();
        if (type == 1) {
            games.add(new SinglePlayerGame(title, genre, platform, age));
        } else if (type == 2) {
            System.out.print("Max players: ");
            games.add(new MultiPlayerGame(title, genre, platform, age, readInt()));
        } else if (type == 3) {
            System.out.print("Server region: ");
            games.add(new OnlineGame(title, genre, platform, age, scanner.nextLine()));
        } else {
            System.out.println("Invalid type, game not added.");
            return;
        }
        System.out.println("Game added!");
    }
    
}