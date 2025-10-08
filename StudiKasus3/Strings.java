package StudiKasus3;

public class Strings {
    public static void main(String[] args) {
        String[] words = {"banana", "apple", "grape", "cherry", "mango"};

        System.out.println("Before sorting:");
        for (String w : words)
            System.out.print(w + " ");
        System.out.println();

        Sorting.insertionSort(words); // descending

        System.out.println("\nAfter sorting (descending):");
        for (String w : words)
            System.out.print(w + " ");
    }
}

