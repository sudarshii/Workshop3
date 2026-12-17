package wwek3;



public class Main {

    public static void main(String[] args) {

        // Create Name objects
        Name n1 = new Name("Shriyans", "Timsina");
        Name n2 = new Name("Apeksha", "Shrestha");
        Name n3 = new Name("Sweksha", "Khatri");

        // Create competitor objects
        sudarshiCompetitor c1 =
            new BeginnerCompetitor(101, n1, "Nepal");

        sudarshiCompetitor c2 =
            new IntermediateCompetitor(102, n2, "Canada");

        sudarshiCompetitor c3 =
            new AdvancedCompetitor(103, n3, "New Zealand");

        // Display competitor details
        System.out.println("COMPETITOR DETAILS");

        sudarshiCompetitor[] competitors = {c1, c2, c3};

        for (sudarshiCompetitor c : competitors) {

            System.out.println("\nID: " + c.getCompetitorID());

            System.out.println("Name: " +
                c.getName().getFirstName() + " " +
                c.getName().getLastName());

            System.out.println("Level: " + c.getLevel());
            System.out.println("Country: " + c.getCountry());

            System.out.println("Overall Score: " +
                c.getOverallScore());
        }

        // Update allowed fields
        c1.setLevel("Intermediate");
        c1.setCountry("Japan");

        System.out.println("\nAfter Updating:");
        System.out.println("Level: " + c1.getLevel());
        System.out.println("Country: " + c1.getCountry());

        // Test immutable Name
        System.out.println("\nIMMUTABLE NAME TEST");
        System.out.println(n1.getFirstName());
        System.out.println(n1.getLastName());

        // There are no setters to change these names.

        // Test average score
        double[] scores = {80, 90, 70};

        System.out.println("\nAverage Score: " +
            c1.getOverallScore(scores));

        // Weighted average based on competitor level
        double[] weights;

        if (c1.getLevel().equals("Beginner")) {
            weights = new double[]{0.5, 0.3, 0.2};
        } else if (c1.getLevel().equals("Intermediate")) {
            weights = new double[]{0.3, 0.4, 0.3};
        } else {
            weights = new double[]{0.2, 0.3, 0.5};
        }

        System.out.println("Weighted Average: " +
            c1.getOverallScore(scores, weights));

        // Runtime polymorphism
        System.out.println("\nRUNTIME POLYMORPHISM");

        sudarshiCompetitor c = new AdvancedCompetitor(
            104, new Name("Alex", "Brown"), "USA"
        );

        System.out.println("Score: " + c.getOverallScore());

        // Downcasting
        if (c instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) c).extraTraining();
        }

        // Final method
        System.out.println("\nCOMPETITION RULES");

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        // Final ID cannot be changed:
        // c.setCompetitorID(200);
        // This produces a compilation error because
        // competitorID is final and has no setter.
    }
}
