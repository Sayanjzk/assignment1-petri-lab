public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Обычные случаи
        Microbe m = new Microbe("Bob", "X", 50, 1.0);
        check("constructor", m.getName().equals("Bob") && m.getEnergy() == 50);
        check("metabolism", m.metabolism() == 3);
        check("eat", m.eat(10) && m.getEnergy() == 60);

        // Граничные значения
        Microbe zero = new Microbe("Zero", "X", 0, 0.5);
        check("zero energy starts alive", zero.isAlive());
        zero.live();
        check("zero energy dies after live", !zero.isAlive());
        check("size limits", m.setSize(0.5) && m.setSize(10.0));

        // Неверные данные
        Microbe bad = new Microbe(" ", null, 101, Double.NaN);
        check("invalid constructor values",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown") && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("blank name rejected", !m.setName(" "));
        PetriDish dish = new PetriDish("Test", 2);
        check("null cannot be added", !dish.add(null));

        // Работа чашки Петри
        dish.add(new Microbe("First", "X", 85, 0.5));
        check("tick adds daughter", dish.tick() == 1 && dish.getCount() == 2);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
