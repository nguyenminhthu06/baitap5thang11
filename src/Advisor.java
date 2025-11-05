public class Advisor extends People {
    public Advisor (String fullname, String email) {
        super(fullname, email);
    }

    @Override
    public String toString() {
        return "Advisor{" + super.toString() +
                '}';
    }
}
