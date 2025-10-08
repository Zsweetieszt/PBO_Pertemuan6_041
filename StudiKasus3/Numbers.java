package StudiKasus3;

public class Numbers {
    public static void main(String[] args) {
        Integer[] numbers = {34, 67, 23, 1, 89, 2, 44};

        System.out.println("Before sorting:");
        for (Integer num : numbers)
            System.out.print(num + " ");
        System.out.println();

        Sorting.insertionSort(numbers);  // descending

        System.out.println("\nAfter sorting (descending):");
        for (Integer num : numbers)
            System.out.print(num + " ");
    }
}

