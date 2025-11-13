public class Email {
    private final String email;

    public Email(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Adresse e-mail incorrecte");
        }
        this.email = email;
    }

    public String getValue() {
        return email;
    }

    public static boolean equals(Email e1, Email e2) {
        if (e1 == null || e2 == null) return false;
        return e1.email.equalsIgnoreCase(e2.email);
    }

    public static int hashCode(Email e) {
        if (e == null) return 0;
        return e.email.hashCode();
    }

    public static String toString(Email e) {
        if (e == null) return "Email{null}";
        return "Email{" + e.email + '}';
    }
}
