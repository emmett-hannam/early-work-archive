
import java.util.ArrayList;

public class MinHeap<T extends Comparable<T>> implements PriorityQueue<T> {

	/* The actual heap of data */
	ArrayList<T> heap;
	private int size;
	
	public MinHeap() {
		/* TODO: IMPLEMENT THIS METHOD */
		this(new ArrayList<T>());
	}
	
	public MinHeap(T[] list) {
		size = 0;
		heap = new ArrayList<T>();
		for (int i = 0; i < list.length; i++) {
			heap.add(list[i]);
			size++;
		}
		heap.add(0,null);
		heapify();
		for (int i = 0; i < list.length; i++ ) {
			list[i] = poll();
		}
	}
	
	public MinHeap(ArrayList<T> data) {
		/* TODO: IMPLEMENT THIS METHOD */
		size = data.size();
		heap = data;
		heap.add(0,null);
		heapify();
	}
	
	public void heapify() {
		/* TODO: IMPLEMENT THIS METHOD */
		for (int i = 1; i <= size; i++ ) {
			percolateUp(i);
		}
	}
	
	private void percolateUp(int index) {
		/* TODO: IMPLEMENT THIS METHOD */
		if (index <= 1) {
			return;
		}
		
		int i = (index)/2;
		if (heap.get(index).compareTo(heap.get(i)) < 0) {
			swap(index,i);
			percolateUp(i);
		}
	}

	public void decKey(T t, int wt) {
		heapify();
	}
	
	private void percolateDown(int index) {
		/* TODO: IMPLEMENT THIS METHOD */
		if (index > size) {
			return;
		}
		int p1 = 2*index;
		int p2 = p1 + 1;
		
		if (p1 <= size && p2 <= size ) {
			if (heap.get(p1).compareTo(heap.get(index)) <= 0 && heap.get(p1).compareTo(heap.get(p2)) <= 0) {
				swap(index, p1);
				percolateDown(p1);
			}
			else if (heap.get(p2).compareTo(heap.get(index)) <= 0 && heap.get(p2).compareTo(heap.get(p1)) <= 0) {
				swap(index, p2);
				percolateDown(p2);
			}
		}
		else if (p1 <= size && heap.get(index).compareTo(heap.get(p1)) > 0) {
			swap(index, p1);
			percolateDown(p1);
		}
		else if (p2 <= size && heap.get(index).compareTo(heap.get(p2)) > 0) {
			swap(index, p2);
			percolateDown(p2);
		}
	}
	
	@Override
	public void push(T data) {
		/* TODO: IMPLEMENT THIS METHOD */
		heap.add(data);
		size++;
		
		percolateUp(size);
	}

	@Override
	public T poll() {
		/* TODO: IMPLEMENT THIS METHOD */
		if (size == 0) {
			return null;
		}
		
		T ret = heap.get(1);
		heap.set(1, heap.get(size));
		heap.remove(size);
		size--;
		percolateDown(1);
		return ret;
	}

	@Override
	public T peek() {
		/* TODO: IMPLEMENT THIS METHOD */
		if (size == 0) {
			return null;
		}
		return heap.get(1);
	}
	
	@Override
	public int size() {
		/* TODO: IMPLEMENT THIS METHOD */
		return size;
	}
	
	private void swap(int i1, int i2) {
		T temp = heap.get(i1);
		heap.set(i1, heap.get(i2));
		heap.set(i2, temp);
	}
	
	
}
