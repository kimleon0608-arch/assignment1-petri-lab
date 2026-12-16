public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Lab dish", 20);

        dish.add(new Microbe("Leon", "E.coli", 90, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 70, 1.5));
        dish.add(new Microbe("Alice", "B.subtilis", 60, 2.0));
        dish.add(new Microbe("Max", "B.subtilis"));
        dish.add(new Microbe("Titan", "S.aureus", 25, 4.0));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Microbe with invalid values: " + invalid);
        dish.add(invalid);

        System.out.println();
        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            System.out.println();
            if (i <= 3) {
                System.out.println("Feeding every microbe with 12");
                dish.feedAll(12);
            } else {
                System.out.println("No food this time");
            }
            int born = dish.tick();
            System.out.println("Daughters added: " + born);
            dish.printReport();
            System.out.println("Dead microbes removed: " + dish.removeDead());
        }

        System.out.println();
        System.out.println("Final dish: " + dish);
        System.out.println("Strongest microbe: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
