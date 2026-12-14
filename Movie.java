public class Movie {
    private final String code;
    private final String title;
    private final String genre;
    private final int durationMin;
    private final int ageLimit;

    public Movie(String code, String title, String genre, int durationMin, int ageLimit) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code must not be blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("Genre must not be blank");
        }
        if (durationMin <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0");
        }
        if (ageLimit < 0 || ageLimit > 18) {
            throw new IllegalArgumentException("Age limit must be between 0 and 18");
        }

        this.code = code;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.ageLimit = ageLimit;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDurationMin() { return durationMin; }
    public int getAgeLimit() { return ageLimit; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie movie)) return false;
        return code.equals(movie.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return "Movie{" + code + ", " + title + ", " + genre + ", " + durationMin + "m, " + ageLimit + "+}";
    }
}