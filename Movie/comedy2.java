package Movie;

public class comedy2 extends Movie {
    public comedy2(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }

    @Override
    public double getLateFee() {
        return 2.50;
    }
}