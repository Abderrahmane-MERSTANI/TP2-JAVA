public class Isbn {
    private final String isbn;

    public Isbn(String isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN est incorrect");
        }
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
    }

    public static boolean equals(Isbn i1, Isbn i2) {
        if (i1 == null || i2 == null) return false;
        return i1.isbn.equals(i2.isbn);
    }

    public static int hashCode(Isbn i) {
        if (i == null) return 0;
        return i.isbn.hashCode();
    }

    public static String toString(Isbn i) {
        if (i == null) return "Isbn{null}";
        return "Isbn{" + i.isbn + '}';
    }
}
