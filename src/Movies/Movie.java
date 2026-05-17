package Movies;


class Movie {

    String title;
    double rating;
    int year;

    Movie(String title, double rating, int year) {
        this.title = title;
        this.rating = rating;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " " + rating + " " + year;
    }
}