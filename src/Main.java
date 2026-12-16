public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Sayan", "E.coli", 100, 0.5));
        dish.add(new Microbe("Large", "E.coli", 1, 10.0));
        dish.add(new Microbe("Bob", "B.subtilis", 70, 1.0));
        dish.add(new Microbe("Ann", "B.subtilis", 65, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));

        for (int turn = 1; turn <= 8; turn++) {
            if (turn >= 2 && turn <= 4) {
                dish.feedAll(8);
            }
            int daughters = dish.tick();
            System.out.println("New daughters this tick: " + daughters);
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0){
                System.out.println("Removed dead microbes: " + removed);
            }
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
