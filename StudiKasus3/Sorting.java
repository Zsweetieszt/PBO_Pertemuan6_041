package StudiKasus3;

public class Sorting {

    // Selection sort (ascending)
    public static void selectionSort(Comparable[] list) {
        int min;
        Comparable temp;

        for (int index = 0; index < list.length - 1; index++) {
            min = index;
            for (int scan = index + 1; scan < list.length; scan++)
                if (list[scan].compareTo(list[min]) < 0)
                    min = scan;

            // Swap
            temp = list[min];
            list[min] = list[index];
            list[index] = temp;
        }
    }

    // Insertion sort (DESCENDING → sudah dimodifikasi dari ascending)
    public static void insertionSort(Comparable[] list) {
        for (int index = 1; index < list.length; index++) {
            Comparable key = list[index];
            int position = index;

            // ubah tanda <0 menjadi >0 agar descending
            while (position > 0 && key.compareTo(list[position - 1]) > 0) {
                list[position] = list[position - 1];
                position--;
            }

            list[position] = key;
        }
    }
}
