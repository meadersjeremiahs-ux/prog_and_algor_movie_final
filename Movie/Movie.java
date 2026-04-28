package Movie;


public class Movie{
	private String rating;
	private int movie_id;
	private String movie_title;
    

 //constructor
    public Movie(int movie_id,String rating, String movie_title){
        this.movie_id = movie_id;
        this.rating = rating;
        this.movie_title = movie_title;

    }

//getters and setters
    public String getRating(){
        return rating;
    }

    public void setRating(String rating){
        this.rating= rating;
    }

    public int getMovieID(){
        return movie_id;
    }

    public void setMovieID(int movie_id){
        this.movie_id=movie_id;
    }

    public String getMovieTitle(){
        return movie_title;   
    }

    public void setMovieTitle(String movie_title){
        this.movie_title=movie_title;
    }

    public double getLateFee() {
    return 2.00; // the rental method should call this 
    }

}

 class action extends Movie {
    public action(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }
    @Override // overrides the default late fee 
    public double getLateFee() { 
    return 3.00;   
    }
}

 class Comedy extends Movie {
    public Comedy(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }
    @Override
    public double getLateFee() { 
    return 2.50;
    }
}

 class drama extends Movie {
    public drama(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }
    @Override
    public double getLateFee() {
    return 2.75;
     }
}

 class Other extends Movie {
    public Other(int movie_id, String rating, String movie_title) {
        super(movie_id, rating, movie_title);
    }
}