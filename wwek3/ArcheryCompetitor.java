package wwek3;


public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 85.0;
    }

    public void practiceArchery() {
        System.out.println(name + " is practicing archery.");
    }
}

