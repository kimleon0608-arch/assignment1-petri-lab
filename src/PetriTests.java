public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        System.out.println("--- normal ---");
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe child = bob.divide();
        check("parent keeps half of the energy", bob.getEnergy() == 45);
        check("daughter gets the same energy", child.getEnergy() == 45);
        check("daughter name is Bob-g2", child.getName().equals("Bob-g2"));
        check("daughter generation is 2", child.getGeneration() == 2);
        check("metabolism for size 1.5 is 5", new Microbe("a", "b", 50, 1.5).metabolism() == 5);
        PetriDish d = new PetriDish("test", 5);
        d.add(new Microbe("a", "x", 40, 1.0));
        d.add(new Microbe("b", "x", 61, 1.0));
        check("average energy is 50.5", d.averageEnergy() == 50.5);
        check("strongest is b", d.strongest().getName().equals("b"));

        System.out.println("--- boundary ---");
        check("energy 0 is valid", new Microbe("a", "b", 0, 1.0).getEnergy() == 0);
        check("energy 100 is valid", new Microbe("a", "b", 100, 1.0).getEnergy() == 100);
        check("size 0.5 is valid", new Microbe("a", "b", 50, 0.5).getSize() == 0.5);
        check("size 10.0 is valid", new Microbe("a", "b", 50, 10.0).getSize() == 10.0);
        Microbe m = new Microbe("a", "b", 90, 1.0);
        m.eat(Integer.MAX_VALUE);
        check("energy is capped at 100 without overflow", m.getEnergy() == 100);
        check("cannot divide at 79", !new Microbe("a", "b", 79, 1.0).canDivide());
        check("can divide at 80", new Microbe("a", "b", 80, 1.0).canDivide());
        Microbe odd = new Microbe("a", "b", 81, 1.0);
        check("81 splits into 40 and 40", odd.divide().getEnergy() == 40 && odd.getEnergy() == 40);
        Microbe weak = new Microbe("a", "b", 3, 1.0);
        weak.live();
        check("dies when energy reaches exactly 0", !weak.isAlive() && weak.getEnergy() == 0);
        PetriDish full = new PetriDish("full", 1);
        full.add(new Microbe("a", "b", 100, 1.0));
        check("daughter is lost when the dish is full", full.tick() == 0 && full.getCount() == 1);

        System.out.println("--- invalid ---");
        Microbe bad = new Microbe("", null, 500, -3);
        check("blank name becomes microbe", bad.getName().equals("microbe"));
        check("null species becomes unknown", bad.getSpecies().equals("unknown"));
        check("energy 500 becomes 50", bad.getEnergy() == 50);
        check("size -3 becomes 1.0", bad.getSize() == 1.0);
        check("NaN size becomes 1.0", new Microbe("a", "b", 50, Double.NaN).getSize() == 1.0);
        check("setName rejects spaces", !bad.setName("   ") && bad.getName().equals("microbe"));
        check("setSize rejects NaN", !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
        check("eat rejects negative food", !bad.eat(-5) && bad.getEnergy() == 50);
        check("dead microbe cannot eat", !weak.eat(10) && weak.getEnergy() == 0);
        check("divide returns null when energy is low", bad.divide() == null);
        check("add rejects null", !d.add(null) && d.getCount() == 2);
        check("get(-1) returns null", d.get(-1) == null);
        check("capacity 0 becomes 10", new PetriDish(" ", 0).getCapacity() == 10);
        check("blank label becomes dish", new PetriDish(" ", 0).getLabel().equals("dish"));
        check("strongest of an empty dish is null", new PetriDish("e", 3).strongest() == null);

        System.out.println("--- dish cleanup ---");
        PetriDish r = new PetriDish("r", 3);
        r.add(new Microbe("first", "x", 50, 1.0));
        r.add(new Microbe("dies", "x", 1, 1.0));
        r.add(new Microbe("last", "x", 50, 1.0));
        r.tick();
        check("removeDead removes one microbe", r.removeDead() == 1);
        check("living microbes keep their order",
                r.get(0).getName().equals("first") && r.get(1).getName().equals("last"));
        check("freed cell is null", r.get(2) == null && r.getCount() == 2);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
