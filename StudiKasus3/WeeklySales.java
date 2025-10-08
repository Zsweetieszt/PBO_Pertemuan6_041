package StudiKasus3;

public class WeeklySales {
    public static void main(String[] args) {
        Salesperson[] staff = {
                new Salesperson("John", "Smith", 300),
                new Salesperson("Sarah", "Connor", 450),
                new Salesperson("Bob", "Anderson", 300),
                new Salesperson("Alice", "Williams", 520),
                new Salesperson("Mike", "Brown", 450),
                new Salesperson("Eve", "Davis", 520)
        };

        System.out.println("Before sorting:");
        for (Salesperson sp : staff)
            System.out.println(sp);

        Sorting.insertionSort(staff);

        System.out.println("\nAfter sorting (by sales desc, tie → reverse name):");
        for (Salesperson sp : staff)
            System.out.println(sp);
    }
}
