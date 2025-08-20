import java.util.Random;

public class Adversary
{
	public static void main(String [] args)
	{	
		if (args.length != 2)
		{
			System.out.println("Usage: java Adversary <input size> <hash function>");
			System.exit(0);
		}

		int n = Integer.parseInt(args[0]);
		int p = Integer.parseInt(args[1]);

		switch(p)
		{
			case 1: func1(n); break;
			case 2: func2(n); break;
			case 3: func3(n); break;
			case 4: func4(n); break;
			default: System.out.println("Invalid function number. Expected 1-4.");
		}
	}

	private static void func1(int n) {
		int base = 0; // Base value to ensure all keys hash to the same value
		for (int i = 0; i < n; i++) {
			System.out.println(base + i * n);
		}
	}

	private static void func2(int n) {
		int base = 0; // Start from the lowest k that hashes to 0
		for (int i = 0; i < n; i++) {
			System.out.println(base + i * n);
		}
	}

	private static void func3(int n) {
		int base = 0;
		int hashVal = hash3(base, n);
		int count = 0;

		while (count < n) {
			if (hash3(base, n) == hashVal) {
				System.out.println(base);
				count++;
			}
			base++;
		}
	}

	private static void func4(int n) {
		Random rand = new Random();
		int base = 0;
		rand.setSeed(base);
		int targetHash = rand.nextInt(n);
		int count = 0;

		while (count < n) {
			rand.setSeed(base);
			if (rand.nextInt(n) == targetHash) {
				System.out.println(base);
				count++;
			}
			base++;
		}
	}

	private static int hash3(int k, int n) {
		return (int) (((2971L * k + 101923L) % 128189L) % (long) n);
	}
}
