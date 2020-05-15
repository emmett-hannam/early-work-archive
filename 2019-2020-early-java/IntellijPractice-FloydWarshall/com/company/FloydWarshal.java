package com.company;
import java.util.*;

public class FloydWarshal {

    public static void main( String [] args ) {
        System.out.println( "Example 1: " );
        Integer [][] m1 = { {0, 5, null, 10},
                {null, 0, 3, null},
                {null, null, 0, 1},
                {null, null, null, 0} };
        nicePrint( allPairs( m1 ) );
        System.out.println();


        System.out.println( "Example 2: " );
        Integer [][] m2 = { {0, null, -2, null},
                {4, 0, 3, null},
                {null, null, 0, 2},
                {null, -1, null, 0} };

        nicePrint( allPairs( m2 ) );
        System.out.println();


        System.out.println( "Example 3: " );
        Integer [][] m3 = { {0, 3, 6, null, null, null, null},
                {3, 0, 2, 1, null, null, null},
                {6, 2, 0, 1, 4, 2, null},
                {null, 1, 1, 0, 2, null, 4},
                {null, null, 4, 2, 0, 2, 1},
                {null, null, 2, null, 2, 0, 1},
                {null, null, null, 4, 1, 1, 0} };
        nicePrint( allPairs( m3 ) );



    }

    public static Integer[][] allPairs(Integer [][] adjMatrix ) {
        Integer[][] mat = new Integer[adjMatrix.length][adjMatrix.length];
        for ( int i = 0; i < adjMatrix.length; i++ ) {
            for ( int j = 0; j < adjMatrix.length; j++ ) {
                mat[i][j] = adjMatrix[i][j];
            }
        }
        for ( int i = 0; i < mat.length; i++ ) {
            for ( int j = 0; j < mat.length; i++ ) {
                for ( int k = 0; k < mat.length; k++ ) {
                    Integer b = mat[j][i];
                    Integer c = mat[i][k];
                    if(j != k && i != k && i != k && b != null && c != null) {
                        Integer a = mat[j][k];
                        if ( a == null ) {
                            a = -1;
                        }
                        mat[j][k] = a < b + c ? b + c : a;
                    }
                }
            }
        }
        return mat;
    }

    public static void nicePrint( Integer [][] matrix ) {

        for ( Integer[] row : matrix ) {

            System.out.println( Arrays.toString( row ) );
        }
    }
}
