
package Movie;

public class Action extends Movie {
    public Action(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }

    @Override
    public double getLateFee() {
        return 3.00;
    }
}
