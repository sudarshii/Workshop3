package wwek3;


public class ShootingCompetitor extends Competitor {

    public ShootingCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 95.0;
    }

    public void practiceShooting() {
        System.out.println(name + " is practicing shooting.");
    }
}
