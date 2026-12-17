package wwek3;


public class BeginnerCompetitor extends sudarshiCompetitor {

    public BeginnerCompetitor(int id, Name name, String country) {
        super(id, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 50.0;
    }
}

