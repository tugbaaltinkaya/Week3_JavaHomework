package Exercise4;

public class Test {
	public static void main(String[] args) {
		HeapPriorityQueue<Customer> queue = new HeapPriorityQueue<>();

		queue.add(new Customer("Berker", 5));
		queue.add(new Customer("Kemal", 20));
		queue.add(new Customer("Elif", 70));
		queue.add(new Customer("Fatma", 80));
		queue.add(new Customer("Murat", 60));
		queue.add(new Customer("Sevgi", 100));
		queue.add(new Customer("Mustafa", 10));
		queue.add(new Customer("Merve", 80));

		System.out.println("Customer with highest priority: " + queue.peek());
		System.out.println("\nProcessing customers by priority:");

		while (!queue.isEmpty()) {
			System.out.println("Serving " + queue.remove());
		}
	}
}