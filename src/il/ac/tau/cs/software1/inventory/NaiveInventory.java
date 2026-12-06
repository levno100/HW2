package il.ac.tau.cs.software1.inventory;
import java.util.Arrays;
/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] items = new Collectible[INITIAL_CAPACITY];
	private int count;

	public NaiveInventory() {
	}

	@Override
	public void collect(Collectible collectible) {
		int size = items.length;
		if (count >= size){
			items = Arrays.copyOf(items, size * 2);
		}
		items[count++] = collectible;
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (int i = 0; i < count; i++){
			total += items[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return this.count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.items;
	}
}
