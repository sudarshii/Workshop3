package wwek3;


public class EsportsCompetitor extends Competitor {

    private String gamePlayed;

    public EsportsCompetitor(int id, String name, String gamePlayed) {
        super(id, name);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    public void playGame() {
        System.out.println(name + " is playing " + gamePlayed);
    }
}
