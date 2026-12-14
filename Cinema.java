import java.util.*;
import java.util.stream.Collectors;

public class Cinema {
    private final Map<String, Movie> movies = new HashMap<>();

    public void add(Movie x) {
        if (x == null) {
            throw new IllegalArgumentException("Movie must not be null");
        }
        if (movies.putIfAbsent(x.getCode(), x) != null) {
            throw new IllegalArgumentException("Movie with code already exists: " + x.getCode());
        }
    }

    public Optional<Movie> findByCode(String code) {
        return Optional.ofNullable(movies.get(code));
    }

    public boolean remove(String code) {
        return movies.remove(code) != null;
    }

    public List<Movie> getAll() {
        return new ArrayList<>(movies.values());
    }

    public List<String> titlesShorterThan(String genre, int maxMinutes) {
        return movies.values().stream()
                .filter(m -> m.getGenre().equals(genre) && m.getDurationMin() < maxMinutes)
                .sorted((a, b) -> Integer.compare(a.getDurationMin(), b.getDurationMin()))
                .map(Movie::getTitle)
                .toList();
    }

    public Map<Integer, List<Movie>> groupByAgeLimit() {
        return movies.values().stream()
                .collect(Collectors.groupingBy(Movie::getAgeLimit));
    }
}