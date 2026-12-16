public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank())this.label = "dish";
        else this.label = label;
        if (capacity >= 1 && capacity <= 100)this.slots = new Microbe[capacity];
        else this.slots = new Microbe[10];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) return false;
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) return null;
        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) slots[i].eat(portion);
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) slots[i].live();

        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) added++;
        }
        return added;
    }

    public int countAlive() {
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) alive++;
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current.isAlive() && (best == null || current.getEnergy() > best.getEnergy())) {
                best = current;
            }
        }
        return best;
    }

    public double averageEnergy() {
        int total = 0;
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                total += slots[i].getEnergy();
                alive++;
            }
        }
        return alive == 0 ? 0.0 : (double) total / alive;
    }

    public int removeDead() {
        int kept = 0;
        int oldCount = count;
        for (int i = 0; i < oldCount; i++) {
            if (slots[i].isAlive()) slots[kept++] = slots[i];
        }
        for (int i = kept; i < oldCount; i++) slots[i] = null;
        count = kept;
        return oldCount - kept;
    }

    public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber + " | " + countAlive() + " alive / " + count + " in dish (capacity " + getCapacity() + ") ---");
        for (int i = 0; i < count; i++) System.out.println("  " + slots[i]);
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, getCapacity(), countAlive(), averageEnergy());
    }
}
