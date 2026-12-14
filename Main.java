import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();

        cinema.add(new Movie("M1", "Arrival", "Sci-Fi", 116, 12));
        cinema.add(new Movie("M2", "Wall-E", "Sci-Fi", 98, 0));
        cinema.add(new Movie("M3", "Dune", "Sci-Fi", 155, 12));
        cinema.add(new Movie("M4", "The Shining", "Horror", 146, 18));
        cinema.add(new Movie("M5", "Coco", "Animation", 105, 6));

        System.out.println("All: " + cinema.getAll());
        System.out.println("Find M2: " + cinema.findByCode("M2"));
        System.out.println("Find M99: " + cinema.findByCode("M99"));
        System.out.println("Sci-Fi < 130m: " + cinema.titlesShorterThan("Sci-Fi", 130));
        System.out.println("By age: " + cinema.groupByAgeLimit());

        List<Movie> copy = cinema.getAll();
        copy.clear();
        System.out.println("Size after clear(): " + cinema.getAll().size());

        System.out.println("Remove M4: " + cinema.remove("M4"));
        System.out.println("Remove M4 again: " + cinema.remove("M4"));

        try {
            new Movie("", "Bad", "Drama", 90, 12);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid movie: " + e.getMessage());
        }

        try {
            cinema.add(new Movie("M1", "Dup", "Sci-Fi", 100, 12));
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate code: " + e.getMessage());
        }
    }
}