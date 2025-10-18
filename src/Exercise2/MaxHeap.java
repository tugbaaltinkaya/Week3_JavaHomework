package Exercise2;

import java.util.Arrays;
import java.util.Collection;

public class MaxHeap<T extends Comparable<? super T>> implements MaxHeapInterface<T> {
	private T[] heap;
	private int lastIndex;
	private static final int DEFAULT_CAPACITY = 25;

	public MaxHeap() {
		this(DEFAULT_CAPACITY);
	}

	public MaxHeap(int initialCapacity) {
		@SuppressWarnings("unchecked")
		T[] tempHeap = (T[]) new Comparable[initialCapacity + 1];
		heap = tempHeap;
		lastIndex = 0;
	}

	// Constructor that builds heap in O(n)
	public MaxHeap(T[] entries) {
		this(entries.length);
		lastIndex = entries.length;
		for (int i = 0; i < entries.length; i++) {
			heap[i + 1] = entries[i];
		}
		// Build heap efficiently
		for (int rootIndex = lastIndex / 2; rootIndex > 0; rootIndex--) {
			reheap(rootIndex);
		}
	}

	private void reheap(int rootIndex) {
		boolean done = false;
		T orphan = heap[rootIndex];
		int leftChildIndex = 2 * rootIndex;

		while (!done && (leftChildIndex <= lastIndex)) {
			int largerChildIndex = leftChildIndex;
			int rightChildIndex = leftChildIndex + 1;

			if ((rightChildIndex <= lastIndex) &&
					heap[rightChildIndex].compareTo(heap[leftChildIndex]) > 0)
				largerChildIndex = rightChildIndex;

			if (orphan.compareTo(heap[largerChildIndex]) < 0) {
				heap[rootIndex] = heap[largerChildIndex];
				rootIndex = largerChildIndex;
				leftChildIndex = 2 * rootIndex;
			} else {
				done = true;
			}
		}
		heap[rootIndex] = orphan;
	}

	@Override
	public void add(T newEntry) {

	}

	@Override
	public T removeMax() {
		return null;
	}

	@Override
	public T getMax() {
		return null;
	}

	@Override
	public boolean isEmpty() {
		return false;
	}

	@Override
	public int getSize() {
		return 0;
	}

	@Override
	public void clear() {

	}
}

