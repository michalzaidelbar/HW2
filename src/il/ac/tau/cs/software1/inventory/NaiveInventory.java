package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectibles;
	private int storedItems;

	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		storedItems = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int oldLen = collectibles.length;
		storedItems++;
		if (storedItems > oldLen) {
			Collectible[] newCollectibles = new Collectible[oldLen * 2];
			for (int i = 0; i < oldLen; i++) {
				newCollectibles[i] = collectibles[i];
			}
			newCollectibles[storedItems - 1] = collectible;
			collectibles = newCollectibles;
		}
		else {
			collectibles[storedItems - 1] = collectible;
		}
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i <= storedItems; i++) {
			totalWeight += collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return storedItems;
	}

	public Collectible[] getCollArr() {
		return collectibles;
	}
}
