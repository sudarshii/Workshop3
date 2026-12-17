package wwek3;


public class AdvancedCompetitor extends sudarshiCompetitor {

    public AdvancedCompetitor(int id, Name name, String country) {
        super(id, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 100.0;
    }

    // Child-specific method
    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}
