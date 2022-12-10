public class AdvancedSorts {



    public static void mergeSort(Room[] list, boolean xy) {
        mergeSort(list, 0, list.length-1, xy);
    }

    private static void mergeSort(Room[] list, int i, int j, boolean xy) {
        /* TODO: IMPLEMENT THIS METHOD */
        if ( i < j ) {
            int m = (i+j)/2;
            mergeSort(list, i, m, xy);
            mergeSort(list, m+1, j, xy);

            merge(list, i, m, j, xy);
        }
    }

    public static void merge(Room[] list, int i, int mid, int j, boolean xy) {
        /* TODO: IMPLEMENT THIS METHOD */
        int l1 = mid - i + 1;
        int r1 = j - mid;

        Room[] ll = new Room[l1];
        Room[] rl = new Room[r1];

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
            if (xy) {
                if (ll[p1].compareToRatio(rl[p2]) < 0) {
                    list[p] = ll[p1];
                    p1++;
                }
                else {
                    list[p] = rl[p2];
                    p2++;
                }
            }
            else if (!xy) {
                if (ll[p1].compareToDiff(rl[p2]) > 0) {
                    list[p] = ll[p1];
                    p1++;
                }
                else {
                    list[p] = rl[p2];
                    p2++;
                }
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
}
