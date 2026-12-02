package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private static final int INVENTORY_FULL = -1;
	private Collectible[] items;
	private int size;

	public NaiveInventory() {
		items = new Collectible [INITIAL_CAPACITY];
		size = 0;
	}
	private int firstEmptySlot(){
		if (size >= items.length)
			return INVENTORY_FULL;
		for(int i = 0;i < items.length;i++)
			if (items[i] == null)
				return i;
		return INVENTORY_FULL;
	}
	private void copyInventory(Collectible[] newItems){
		for(int i = 0;i < items.length;i++)
			newItems[i] = items[i];
	}
	@Override
	public void collect(Collectible collectible) {
		int slot = firstEmptySlot();
		if (slot == INVENTORY_FULL){
			Collectible[] newItems = new Collectible [items.length * 2];
			slot = items.length;
			copyInventory(newItems);
			items = newItems;
		}
		items[slot] = collectible;
		size++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for(int i = 0;i < items.length;i++)
			if (items[i] != null)
				totalWeight += items[i].getWeight();
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return size;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
