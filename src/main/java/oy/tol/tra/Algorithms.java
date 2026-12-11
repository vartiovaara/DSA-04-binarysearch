package oy.tol.tra;

public class Algorithms {

    public static <T extends Comparable<T>> void sort(T [] array) {

        Boolean sorted = false;
        while (!sorted) {
            sorted = true;
            for (int i = 0; i < array.length-1; i++) {
                if (array[i].compareTo(array[i+1]) > 0) {
                    sorted = false;
                    T tmp = array[i+1];
                    array[i+1] = array[i];
                    array[i] = tmp;
                }
            }
        }
    }

    public static <E extends Comparable<E>> void fastSort(E [] array) {
        shellSort(array);
    }

    public static <T extends Comparable<T>> void shellSort(T [] array) {

        for (int gap = array.length / 2; gap > 0; gap /= 2) {

            // insertion sort over gapped array
            for (int i = gap; i < array.length; i++) {

                if (array[i - gap].compareTo(array[i]) < 0) // element already in place
                    continue;

                int j = i;        // current index
                T key = array[j]; // element to insert

                do {
                    array[j] = array[j - gap];
                    j -= gap;
                }
                while (j >= gap && array[j - gap].compareTo(key) > 0);

                array[j] = key;
            }
        }
    }

    public static <T> void reverse(T [] array) {
        for (int i = 0, j = array.length-1; i < j; i++, j--) {
            T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static <T extends Comparable<T>> int binarySearch(T aValue, T [] fromArray, int fromIndex, int toIndex) {

        final int length = toIndex - fromIndex;
        float bound = length / 2.f;
        float windowSize = bound;

        for (int i = 0; i < length; i++) { // loop with escape just in case

            final int index = Math.round(bound);
            final int delta = fromArray[index].compareTo(aValue);

            if (delta == 0)
                return index;
            else if (delta < 0) // this element is less than aValue
                bound += windowSize;
            else                // this element is more than aValue
                bound -= windowSize;

            // if bound out of array or if window does not span other elements, element not in array
            if (bound < fromIndex || bound > toIndex || windowSize < 0.5)
                return -1;

            // tighten the window by half a window.
            windowSize = windowSize / 2;
        }

        return -1;
    }
}
