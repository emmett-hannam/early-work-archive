public class HeapSort {
	
	/*
	 * Accepts a list of type T and updates that list to be in sorted order.
	 * */
	public static <T extends Comparable<T>> void heapSort(T[] list) {
		/* TODO: IMPLEMENT THIS METHOD */
		MinHeap mh = new MinHeap(list);
		
	}
	
	public static <T extends Comparable<T>> void swap(int i, int j, T[] l) {
		T temp = l[i];
		l[i] = l[j];
		l[j] = temp;
	}

}
