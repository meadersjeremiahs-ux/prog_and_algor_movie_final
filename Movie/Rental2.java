package Movie;




public class Rental2 {
    private int customerID;
    private Movie movie;
    private int daysRented;

    public Rental2(int customerID, Movie movie, int daysRented) {
        this.customerID = customerID;
        this.movie = movie;
        this.daysRented = daysRented;
    }

    public int getCustomerID() {
        return customerID;
    }

    public Movie getMovie() {
        return movie;
    }
    
    public int getDaysLate() {
        int lateDays = daysRented - 14;
        return Math.max(lateDays, 0);
    }

    public double calculateLateFee() {
        int lateDays = daysRented - 14;

        if (lateDays <= 0) {
            return 0;
        }
        
        

        return lateDays * movie.getLateFee();
    }
    
}