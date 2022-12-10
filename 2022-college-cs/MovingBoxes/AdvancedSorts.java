public class AdvancedSorts {



    public static void mergeSort(Box[] list, boolean xy) {
        mergeSort(list, 0, list.length-1, xy);
    }

    private static void mergeSort(Box[] list, int i, int j, boolean xy) {
        /* TODO: IMPLEMENT THIS METHOD */
        if ( i < j ) {
            int m = (i+j)/2;
            mergeSort(list, i, m, xy);
            mergeSort(list, m+1, j, xy);

            merge(list, i, m, j, xy);
        }
    }

    private static void merge(Box[] list, int i, int mid, int j, boolean xy) {
        /* TODO: IMPLEMENT THIS METHOD */
        int l1 = mid - i + 1;
        int r1 = j - mid;

        Box[] ll = new Box[l1];
        Box[] rl = new Box[r1];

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
                if (ll[p1].compareToName(rl[p2]) < 0) {
                    list[p] = ll[p1];
                    p1++;
                }
                else {
                    list[p] = rl[p2];
                    p2++;
                }
            }
            else {
                if (ll[p1].compareToCost(rl[p2]) < 0) {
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
