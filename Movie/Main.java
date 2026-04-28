package Movie;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Rental2> rentals = new ArrayList<Rental2>();

        Movie m1 = new Action(1, "R", "Mad Max");
        Movie m2 = new comedy2(2, "PG", "The Mask");
        Movie m3 = new Drama2(3, "R", "The Godfather");


        rentals.add(new Rental2(101, m1, 20)); // 6 days late
        rentals.add(new Rental2(102, m2, 15)); // 1 day late
        rentals.add(new Rental2(101, m3, 30)); // 16 days late

        double totalFees = lateFeesOwed(rentals);

        System.out.println("\nTotal Late Fees Owed: $" + totalFees);
    }
       
    public static double lateFeesOwed(ArrayList<Rental2> rentals) {

            double total = 0;

            // Header
            System.out.printf("%-8s %-25s %-12s %-10s %-10s\n",
                    "custID", "Movie Title", "Movie Type", "Days Late", "Fee Owed");
            System.out.println("--------------------------------------------------------------------------");

            for (Rental2 r : rentals) {

                double fee = r.calculateLateFee();
                total += fee;

                System.out.printf("%-8d %-25s %-12s %-10d $%-10.2f\n",
                        r.getCustomerID(),
                        r.getMovie().getMovieTitle(),
                        r.getMovie().getClass().getSimpleName(),
                        r.getDaysLate(),
                        fee);
            }

            System.out.println("\nTotal Fees Owed: $" + String.format("%.2f", total));

            return total;
        }
}