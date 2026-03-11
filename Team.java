package DSA;

import java.util.LinkedList;

public class Team {

    String name;
    String board;

    int odiWC;
    int t20WC;
    int wtc;

    String odiCaptain;
    String t20Captain;
    String testCaptain;

    String review;

    int totalRuns;
    int totalWickets;

    LinkedList<Player> players = new LinkedList<>();

    public Team(String name, String board,
            int odiWC, int t20WC, int wtc,
            String odiCaptain, String t20Captain, String testCaptain,
            String review,
            int totalRuns, int totalWickets) {

        this.name = name;
        this.board = board;

        this.odiWC = odiWC;
        this.t20WC = t20WC;
        this.wtc = wtc;

        this.odiCaptain = odiCaptain;
        this.t20Captain = t20Captain;
        this.testCaptain = testCaptain;

        this.review = review;

        this.totalRuns = totalRuns;
        this.totalWickets = totalWickets;
    }

    public void addPlayer(Player p) {
        players.add(p);
    }
}