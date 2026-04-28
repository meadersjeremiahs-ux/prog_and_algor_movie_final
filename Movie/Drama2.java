package Movie;

public class Drama2 extends Movie {
    public Drama2(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }

    @Override
    public double getLateFee() {
        return 2.75;
    }
}