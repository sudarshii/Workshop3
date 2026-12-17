package wwek3;


public class Competitor {

    protected int competitorID;
    protected String name;

    public Competitor(int competitorID, String name) {
        this.competitorID = competitorID;
        this.name = name;
    }

    public double getOverallScore() {
        return 0.0;
    }

    public String getFullDetails() {
        return "ID: " + competitorID +
               ", Name: " + name +
               ", Score: " + getOverallScore();
    }
}

