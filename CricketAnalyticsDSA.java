package DSA;

import java.util.*;

public class CricketAnalyticsDSA {

    static ArrayList<Team> teams = new ArrayList<>();
    static Stack<String> recentTeams = new Stack<>();
    static Queue<String> matchHistory = new LinkedList<>();

    public static void main(String[] args) {

        initializeTeams();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Cricket Analytics System =====");
            System.out.println("1. View Teams");
            System.out.println("2. Team Analysis");
            System.out.println("3. Match Analysis (Required Run Rate)");
            System.out.println("4. Team Comparison");
            System.out.println("5. Recently Viewed Teams");
            System.out.println("6. Match Analysis History");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewTeams();
                    break;

                case 2:
                    System.out.print("Enter Team Name: ");
                    String name = sc.nextLine();
                    teamAnalysis(name);
                    break;

                case 3:
                    matchAnalysis(sc);
                    break;

                case 4:
                    compareTeams(sc);
                    break;

                case 5:
                    viewRecentTeams();
                    break;

                case 6:
                    viewMatchHistory();
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void initializeTeams() {

        Team india = new Team(
                "India", "BCCI",
                2, 1, 2,
                "Rohit Sharma", "Suryakumar Yadav", "Rohit Sharma",
                "Strong batting lineup and consistent ICC performers.",
                26000, 900);

        india.addPlayer(new Player("Virat Kohli", 13000, 4));
        india.addPlayer(new Player("Rohit Sharma", 10000, 8));

        Team australia = new Team(
                "Australia", "Cricket Australia",
                6, 1, 1,
                "Pat Cummins", "Mitchell Marsh", "Pat Cummins",
                "Most successful ICC team historically.",
                25000, 950);

        australia.addPlayer(new Player("David Warner", 8000, 0));
        australia.addPlayer(new Player("Pat Cummins", 1000, 250));

        Team england = new Team(
                "England", "ECB",
                1, 2, 0,
                "Jos Buttler", "Jos Buttler", "Ben Stokes",
                "Aggressive white ball cricket.",
                24000, 880);

        Team pakistan = new Team(
                "Pakistan", "PCB",
                1, 1, 0,
                "Babar Azam", "Shaheen Afridi", "Shan Masood",
                "Unpredictable but strong bowling attack.",
                23000, 870);

        Team newZealand = new Team(
                "New Zealand", "NZC",
                0, 0, 1,
                "Tom Latham", "Mitchell Santner", "Tim Southee",
                "Highly disciplined and consistent team.",
                22000, 840);

        Team southAfrica = new Team(
                "South Africa", "CSA",
                0, 0, 0,
                "Temba Bavuma", "Aiden Markram", "Temba Bavuma",
                "Strong pace attack.",
                22500, 890);

        Team sriLanka = new Team(
                "Sri Lanka", "SLC",
                1, 1, 0,
                "Kusal Mendis", "Wanindu Hasaranga", "Dhananjaya de Silva",
                "Historic champions rebuilding new squad.",
                21000, 820);

        Team westIndies = new Team(
                "West Indies", "Cricket West Indies",
                2, 2, 0,
                "Shai Hope", "Rovman Powell", "Kraigg Brathwaite",
                "T20 powerhouse with explosive hitters.",
                20000, 800);

        teams.add(india);
        teams.add(australia);
        teams.add(england);
        teams.add(pakistan);
        teams.add(newZealand);
        teams.add(southAfrica);
        teams.add(sriLanka);
        teams.add(westIndies);
    }

    static void viewTeams() {

        System.out.println("\n--- Teams ---");

        for (Team t : teams) {
            System.out.println(t.name);
        }
    }

    static void teamAnalysis(String name) {

        for (Team t : teams) {

            if (t.name.equalsIgnoreCase(name)) {

                System.out.println("\nTeam: " + t.name);
                System.out.println("Board: " + t.board);

                System.out.println("\nICC Trophies");
                System.out.println("ODI WC: " + t.odiWC);
                System.out.println("T20 WC: " + t.t20WC);
                System.out.println("WTC: " + t.wtc);

                System.out.println("\nCaptains");
                System.out.println("ODI: " + t.odiCaptain);
                System.out.println("T20: " + t.t20Captain);
                System.out.println("Test: " + t.testCaptain);

                System.out.println("\nReview: " + t.review);

                recentTeams.push(t.name);

                return;
            }
        }

        System.out.println("Team not found.");
    }

    static void matchAnalysis(Scanner sc) {

        System.out.print("Enter Target: ");
        int target = sc.nextInt();

        System.out.print("Enter Current Score: ");
        int score = sc.nextInt();

        System.out.print("Overs Completed: ");
        double overs = sc.nextDouble();

        System.out.print("Total Overs: ");
        double total = sc.nextDouble();

        double rrr = (target - score) / (total - overs);

        System.out.println("Required Run Rate: " + rrr);

        matchHistory.add("Target:" + target + " Score:" + score + " RRR:" + rrr);
    }

    static void compareTeams(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Team 1: ");
        String t1 = sc.nextLine();

        System.out.print("Enter Team 2: ");
        String t2 = sc.nextLine();

        Team team1 = null;
        Team team2 = null;

        for (Team t : teams) {

            if (t.name.equalsIgnoreCase(t1))
                team1 = t;

            if (t.name.equalsIgnoreCase(t2))
                team2 = t;
        }

        if (team1 == null || team2 == null) {
            System.out.println("Invalid team.");
            return;
        }

        System.out.println("\n--- Comparison ---");

        System.out.println(team1.name + " Runs: " + team1.totalRuns);
        System.out.println(team2.name + " Runs: " + team2.totalRuns);

        if (team1.totalRuns > team2.totalRuns)
            System.out.println(team1.name + " has stronger batting.");
        else
            System.out.println(team2.name + " has stronger batting.");

        System.out.println(team1.name + " Wickets: " + team1.totalWickets);
        System.out.println(team2.name + " Wickets: " + team2.totalWickets);

        if (team1.totalWickets > team2.totalWickets)
            System.out.println(team1.name + " has stronger bowling.");
        else
            System.out.println(team2.name + " has stronger bowling.");
    }

    static void viewRecentTeams() {

        if (recentTeams.isEmpty()) {
            System.out.println("No teams viewed yet.");
            return;
        }

        System.out.println("\nRecently Viewed Teams:");

        for (String t : recentTeams)
            System.out.println(t);
    }

    static void viewMatchHistory() {

        if (matchHistory.isEmpty()) {
            System.out.println("No match analysis done.");
            return;
        }

        System.out.println("\nMatch Analysis History:");

        for (String m : matchHistory)
            System.out.println(m);
    }
}