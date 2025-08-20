import java.util.Scanner;

public class Median
{
	public static void main(String[] args)
	{
		BinaryHeap small = new BinaryHeap(); // max-heap (negated numbers)
		BinaryHeap large = new BinaryHeap(); // min-heap
		Scanner scan = new Scanner(System.in);

		int m = 0, v = 0;
		while (scan.hasNext())
		{
			char command = scan.next().charAt(0);
			if (command == 'i')
			{
				v = scan.nextInt();
				
				if (large.size() == 0 || v >= large.find_min())
					large.insert(v);
				else
					small.insert(-v);  // insert negated to simulate max-heap

				// Balance heaps
				if (large.size() > small.size() + 1)
					small.insert(-large.remove_min());
				else if (small.size() > large.size() + 1)
					large.insert(-small.remove_min());
			}
			else if (command == 'q')
			{
				if (large.size() == small.size())
					m = (large.find_min() - small.find_min()) / 2;
				else if (large.size() > small.size())
					m = large.find_min();
				else
					m = -small.find_min();

				System.out.println(m);
			}
			else break;  // 'e' or any other input to terminate
		}
	}
}
