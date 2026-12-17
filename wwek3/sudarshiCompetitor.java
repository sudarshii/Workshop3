package wwek3;



public class sudarshiCompetitor {

    private final int competitorID;
    private final Name name;
    private String level;
    private String country;

    public sudarshiCompetitor(int competitorID, Name name,
                         String level, String country) {

        if (competitorID < 0) {
            throw new IllegalArgumentException(
                "Competitor ID cannot be negative."
            );
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    // Getter for competitorID
    public int getCompetitorID() {
        return competitorID;
    }

    // Getter for name
    public Name getName() {
        return name;
    }

    // Getter and setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level != null &&
            (level.equals("Beginner") ||
             level.equals("Intermediate") ||
             level.equals("Advanced"))) {

            this.level = level;

        } else {
            throw new IllegalArgumentException("Invalid level!");
        }
    }

    // Getter and setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Overall score
    public double getOverallScore() {
        return 0.0;
    }

    // Overloading: Average score
    public double getOverallScore(double[] scores) {

        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Scores cannot be empty.");
        }

        double total = 0;

        for (double score : scores) {
            total += score;
        }

        return total / scores.length;
    }

    // Overloading: Weighted average
    public double getOverallScore(double[] scores, double[] weights) {

        if (scores == null || weights == null ||
            scores.length == 0 || scores.length != weights.length) {
            throw new IllegalArgumentException("Invalid scores or weights.");
        }

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {

            if (weights[i] < 0) {
                throw new IllegalArgumentException("Weight cannot be negative.");
            }

            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }

        if (totalWeight == 0) {
            throw new IllegalArgumentException("Total weight cannot be zero.");
        }

        return total / totalWeight;
    }
}
