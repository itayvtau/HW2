package il.ac.tau.cs.software1.inventory;

public class NaiveInventory implements Inventory {

    private static final int INITIAL_CAPACITY = 100;

    private Collectible[] collArr;
    private int size;

    public NaiveInventory() {
        collArr = new Collectible[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void collect(Collectible collectible) {
        if (size == collArr.length) {
            Collectible[] newArr = new Collectible[collArr.length * 2];

            for (int i = 0; i < size; i++) {
                newArr[i] = collArr[i];
            }

            collArr = newArr;
        }

        collArr[size] = collectible;
        size++;
    }

    @Override
    public float getTotalWeight() {
        float totalWeight = 0;

        for (int i = 0; i < size; i++) {
            totalWeight += collArr[i].getWeight();
        }

        return totalWeight;
    }

    @Override
    public int getCurrentCount() {
        return size;
    }

    public Collectible[] getCollArr() {
        return collArr;
    }
}