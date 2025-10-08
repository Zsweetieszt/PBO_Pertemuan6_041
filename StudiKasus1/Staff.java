package StudiKasus1;

//********************************************
// Staff.java
//********************************************

public class Staff {
    private StaffMember[] staffList;

    public Staff() {
        staffList = new StaffMember[8];

        staffList[0] = new Executive("Sam", "123 Main Line", "555-0469",
                "123-45-6789", 2423.07);

        staffList[1] = new Employee("Carla", "456 Off Line", "555-0101",
                "987-65-4321", 1246.15);

        staffList[2] = new Employee("Woody", "789 Off Rocker", "555-0000",
                "010-20-3040", 1169.23);

        staffList[3] = new Hourly("Diane", "678 Fifth Ave.", "555-0690",
                "958-47-3625", 10.55);

        staffList[4] = new Volunteer("Norm", "987 Suds Blvd.", "555-8374");

        staffList[5] = new Volunteer("Cliff", "321 Duds Lane", "555-7282");

        // Pegawai Commission #1
        staffList[6] = new Commision("Bob", "12 Market St", "555-1234",
                "111-22-3333", 6.25, 0.20);
        ((Hourly)staffList[6]).addHours(35);
        ((Commision)staffList[6]).addSales(400);

        // Pegawai Commission #2
        staffList[7] = new Commision("Alice", "34 Broadway", "555-5678",
                "444-55-6666", 9.75, 0.15);
        ((Hourly)staffList[7]).addHours(40);
        ((Commision)staffList[7]).addSales(950);

        ((Executive)staffList[0]).awardBonus(500.00);
        ((Hourly)staffList[3]).addHours(40);
    }

    public void payday() {
        for (int i = 0; i < staffList.length; i++) {
            System.out.println(staffList[i]);

            double amount = staffList[i].pay();

            if (amount == 0.0)
                System.out.println("Thanks!");
            else
                System.out.println("Paid: " + amount);

            System.out.println("-----------------------------------");
        }
    }
}

