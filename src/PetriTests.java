public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe invalid = new Microbe("", " ", 500, -3);
        check("invalid constructor values use defaults",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        check("zero energy boundary is valid",
                new Microbe("A", "E. coli", 0, 1.0).getEnergy() == 0);
        check("100 energy boundary is valid",
                new Microbe("A", "E. coli", 100, 1.0).getEnergy() == 100);
        check("minimum size boundary is valid",
                new Microbe("A", "E. coli", 50, 0.5).getSize() == 0.5);
        check("maximum size boundary is valid",
                new Microbe("A", "E. coli", 50, 10.0).getSize() == 10.0);

        check("blank name is rejected",
                !invalid.setName("   ") && invalid.getName().equals("microbe"));
        check("valid name is trimmed",
                invalid.setName(" Ada ") && invalid.getName().equals("Ada"));
        check("invalid size values are rejected",
                !invalid.setSize(0.49) && !invalid.setSize(Double.NaN));

        Microbe eater = new Microbe("Eater", "E. coli", 50, 1.0);
        check("nonpositive food is rejected",
                !eater.eat(0) && !eater.eat(-1) && eater.getEnergy() == 50);
        check("energy is capped at 100",
                eater.eat(Integer.MAX_VALUE) && eater.getEnergy() == 100);
        check("metabolism rounds up",
                new Microbe("M", "E. coli", 50, 1.5).metabolism() == 5);

        Microbe doomed = new Microbe("Doomed", "E. coli", 2, 0.5);
        doomed.live();
        check("microbe dies at zero energy",
                !doomed.isAlive() && doomed.getEnergy() == 0);
        check("dead microbe cannot eat",
                !doomed.eat(20) && doomed.getEnergy() == 0);

        Microbe parent = new Microbe("Parent", "E. coli", 80, 1.0);
        Microbe daughter = parent.divide();
        check("division halves the parent's energy",
                daughter != null && parent.getEnergy() == 40);
        check("daughter gets name, species, energy, and next generation",
                daughter != null
                        && daughter.getName().equals("Parent-g2")
                        && daughter.getSpecies().equals("E. coli")
                        && daughter.getEnergy() == 40
                        && daughter.getGeneration() == 2);
        check("microbe below division threshold does not divide",
                new Microbe("Tired", "E. coli", 79, 1.0).divide() == null);

        PetriDish dish = new PetriDish(" ", 0);
        check("dish uses default label and capacity",
                dish.getLabel().equals("dish") && dish.getCapacity() == 10);
        check("dish rejects null microbe",
                !dish.add(null));
        check("dish accepts microbe and get checks bounds",
                dish.add(eater)
                        && dish.get(0) == eater
                        && dish.get(-1) == null
                        && dish.get(1) == null);

        PetriDish feedingDish = new PetriDish("Feed", 2);
        Microbe fed = new Microbe("Fed", "E. coli", 50, 1.0);
        feedingDish.add(fed);
        feedingDish.feedAll(20);
        check("feedAll feeds the microbes",
                fed.getEnergy() == 70);

        PetriDish tickingDish = new PetriDish("Tick", 3);
        Microbe readyToDivide = new Microbe("Ready", "E. coli", 83, 1.0);
        tickingDish.add(readyToDivide);
        int added = tickingDish.tick();
        check("tick advances time and adds daughter",
                added == 1 && tickingDish.getTickNumber() == 1 && tickingDish.getCount() == 2);
        check("daughter waits until the next tick",
                tickingDish.get(1).getEnergy() == 40);

        check("dish reports living count and average energy",
                tickingDish.countAlive() == 2 && tickingDish.averageEnergy() == 40.0);
        check("strongest returns the first microbe on a tie",
                tickingDish.strongest() == tickingDish.get(0));

        PetriDish cleanupDish = new PetriDish("Cleanup", 3);
        Microbe survivorOne = new Microbe("One", "E. coli", 50, 1.0);
        Microbe dead = new Microbe("Dead", "E. coli", 2, 0.5);
        Microbe survivorTwo = new Microbe("Two", "E. coli", 50, 1.0);
        dead.live();
        cleanupDish.add(survivorOne);
        cleanupDish.add(dead);
        cleanupDish.add(survivorTwo);
        check("removeDead compacts array and clears empty slot",
                cleanupDish.removeDead() == 1
                        && cleanupDish.getCount() == 2
                        && cleanupDish.get(0) == survivorOne
                        && cleanupDish.get(1) == survivorTwo
                        && cleanupDish.get(2) == null);

        PetriDish fullDish = new PetriDish("Full", 1);
        check("full dish rejects extra microbe",
                fullDish.add(new Microbe("One", "E. coli"))
                        && !fullDish.add(new Microbe("Two", "E. coli")));
        check("empty dish has safe statistics",
                new PetriDish("Empty", 1).averageEnergy() == 0.0
                        && new PetriDish("Empty", 1).strongest() == null);

        System.out.println("RESULT: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
