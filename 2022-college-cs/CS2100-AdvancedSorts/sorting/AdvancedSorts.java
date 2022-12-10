package sorting;

public class AdvancedSorts {

	
	
	public static<T extends Comparable<T>> void mergeSort(T[] list) {
		mergeSort(list, 0, list.length-1);
	}
	
	private static<T extends Comparable<T>> void mergeSort(T[] list, int i, int j) {
		/* TODO: IMPLEMENT THIS METHOD */
		if ( i < j ) {
			int m = (i+j)/2;
			mergeSort(list, i, m);
			mergeSort(list, m+1, j);
		
			merge(list, i, m, j);
		}
	}
	
	private static<T extends Comparable<T>> void merge(T[] list, int i, int mid, int j) {
		/* TODO: IMPLEMENT THIS METHOD */
		int l1 = mid - i + 1;
		int r1 = j - mid;
		
		T[] ll = (T[])new Comparable[l1];
		T[] rl = (T[])new Comparable[r1];
		
		for ( int p = 0; p < l1; p++ ) {
			ll[p] = list[i+p];
		}
		for ( int p = 0; p < r1; p++ ) {
			rl[p] = list[mid+p+1];
		}
		
		int p1 = 0;
		int p2 = 0;
		int p = i;
		
		while (p1 < l1 && p2 < r1 ) {
			if (ll[p1].compareTo(rl[p2]) < 0) {
				list[p] = ll[p1];
				p1++;
			}
			else {
				list[p] = rl[p2];
				p2++;
			}
			p++;
		}
		
		while ( p1 < l1 ) {
			list[p] = ll[p1];
			p1++;
			p++;
		}
		
		while ( p2 < r1 ) {
			list[p] = rl[p2];
			p2++;
			p++;
		}
		
	}
	
	
	
	
	
	
	
	public static <T extends Comparable<T>> void quickSort(T[] list) {
		quickSort(list, 0, list.length-1);
	}
	
	private static <T extends Comparable<T>> void quickSort(T[] list, int i, int j) {
		/* TODO: IMPLEMENT THIS METHOD */
		if (i < j) {
			int p = partition(list, i, j);
			quickSort(list, i, p - 1);
			quickSort(list, 1 + p, j);
		}
	}
	
	private static <T extends Comparable<T>> int partition(T[] list, int i, int j) {
		/* TODO: IMPLEMENT THIS METHOD */
		T p = list[j];
		int l = (i - 1);
		
		for (int k = i; k <= j - 1; k++ ) {
			if (list[k].compareTo(p) < 0) {
				l++;
				swap(list, l, k);
			}
		}
		swap(list,  1 + l, j);
		return 1 + l;
	}
	
	private static <T extends Comparable<T>> void swap(T[] list, int i, int j) {
		T t = list[i];
		list[i] = list[j];
		list[j] =  t;
	}
	
	
	
	
	
	
	
	

}
