public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalid = new Microbe("Bob", "E. coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Altynay", "E. coli", 95, 3.0));
        dish.add(new Microbe("Nova", "E. coli", 90, 1.5));
        dish.add(new Microbe("Anto", "B. subtilis", 2, 0.5));
        dish.add(new Microbe("Akto", "B. subtilis", 34, 1.0));
        dish.add(new Microbe("Tuto", "E. coli", 67, 2.0));

        for (int tick = 1; tick <= 8; tick++) {
            if (tick == 3 || tick == 6) {
                dish.feedAll(25);
            }

            int daughtersAdded = dish.tick();
            System.out.println("Tick " + tick + ": " + daughtersAdded + " daughter(s) added");
            dish.printReport();

            if (tick == 4) {
                System.out.println("Removed dead: " + dish.removeDead());
            }
        }

        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Final dish: " + dish);
    }
}
