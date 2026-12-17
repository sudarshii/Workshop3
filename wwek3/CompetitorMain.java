package wwek3;


import java.util.ArrayList;

public class CompetitorMain {

    public static void main(String[] args) {

        // Exercise 9: Upcasting
        System.out.println("EXERCISE 9: UPC ASTING");

        ArcheryCompetitor archery =
            new ArcheryCompetitor(201, "Shriyans");

        Competitor c1 = archery;

        System.out.println("Overall Score: " +
            c1.getOverallScore());

        // Cannot directly call:
        // c1.practiceArchery();

        // Downcast to access child-specific method
        ((ArcheryCompetitor) c1).practiceArchery();


        // Exercise 10: ArrayList and polymorphism
        System.out.println("\nEXERCISE 10: ARRAYLIST");

        Competitor c2 =
            new EsportsCompetitor(202, "Apeksha", "Valorant");

        Competitor c3 =
            new ShootingCompetitor(203, "Sweksha");

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(c1);
        competitors.add(c2);
        competitors.add(c3);

        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }


        // Exercise 11: Downcasting AdvancedCompetitor
        System.out.println("\nEXERCISE 11: DOWNCASTING");

        sudarshiCompetitor advanced =
            new AdvancedCompetitor(
                301, new Name("Umesh", "Brown"), "Nepal"
            );

        if (advanced instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) advanced).extraTraining();
        }


        // Exercise 12: instanceof with multiple types
        System.out.println("\nEXERCISE 12: INSTANCEOF");

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {

                ((ArcheryCompetitor) c).practiceArchery();

            } else if (c instanceof EsportsCompetitor) {

                ((EsportsCompetitor) c).playGame();

            } else if (c instanceof ShootingCompetitor) {

                ((ShootingCompetitor) c).practiceShooting();
            }
        }


        // Exercise 13: Safe Esports downcasting
        System.out.println("\nEXERCISE 13: ESPORTS DOWNCASTING");

        EsportsCompetitor esports =
            new EsportsCompetitor(204, "Emraan", "Minecraft");

        Competitor esportsRef = esports;

        if (esportsRef instanceof EsportsCompetitor) {

            EsportsCompetitor e =
                (EsportsCompetitor) esportsRef;

            System.out.println("Game Played: " +
                e.getGamePlayed());
        }


        // Exercise 14: ClassCastException
        System.out.println("\nEXERCISE 14: CLASS CAST EXCEPTION");

        Competitor archeryRef =
            new ArcheryCompetitor(205, "Michael");

        try {

            EsportsCompetitor wrongCast =
                (EsportsCompetitor) archeryRef;

            wrongCast.playGame();

        } catch (ClassCastException e) {

            System.out.println(
                "Cannot convert ArcheryCompetitor into EsportsCompetitor."
            );

            System.out.println("ClassCastException handled successfully.");
        }
    }
}
