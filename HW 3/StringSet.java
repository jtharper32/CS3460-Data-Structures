public class StringSet {
	private static final int PRIME = 31;
	private static class Node
	{
		public String data;
		public Node next;

		public Node(String data, Node next)
		{
			this.data = data;
			this.next = next;
		}
	}

	private Node[] table;
	private int size;

	public StringSet()
	{
		size = 0;
		table = new Node[100];
	}

	public void insert(String key) {
		// If load factor is 1 (table is full), double the table size and rehash
		if (size == table.length) {
			int newCapacity = table.length * 2;
			Node[] newTable = new Node[newCapacity];
			// Rehash all existing keys into newTable
			for (int i = 0; i < table.length; i++) {
				Node curr = table[i];
				while (curr != null) {
					String existingKey = curr.data;
					// Compute new hash index for existing key in the larger table
					int newIndex = 0;
					for (int k = 0; k < existingKey.length(); k++) {
						newIndex = (newIndex * PRIME + existingKey.charAt(k)) % newCapacity;
					}
					// Insert into new table's chain (at head)
					newTable[newIndex] = new Node(existingKey, newTable[newIndex]);
					curr = curr.next;
				}
			}
			table = newTable;
		}
		// Compute hash index for the key in the current table
		int index = hash(key);
		// Check if key already exists in the chain
		Node curr = table[index];
		while (curr != null) {
			if (curr.data.equals(key)) {
				return; // key exists, no insertion
			}
			curr = curr.next;
		}
		// Insert new key at the head of the chain
		table[index] = new Node(key, table[index]);
		size++;
	}
	
	public boolean find(String key) {
		int index = hash(key);
		Node curr = table[index];
		while (curr != null) {
			if (curr.data.equals(key)) {
				return true;
			}
			curr = curr.next;
		}
		return false;
	}
	

	public void print() {
		for (int i = 0; i < table.length; i++) {
			Node curr = table[i];
			System.out.print(i + ":");
			while (curr != null) {
				System.out.print(" " + curr.data);
				curr = curr.next;
			}
			System.out.println();
		}
	}

	public int hash(String key) {
		long h = 0;
		for (int i = 0; i < key.length(); i++) {
			h = (h * PRIME + key.charAt(i)) % table.length;
		}
		return (int) h;
	}
	
}
