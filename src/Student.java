public class Student extends People {
    private String ID;

    public Student (String fullname, String email, String ID) {
        super(fullname, email);
        this.ID = ID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "Student{" + super.toString() +
                "ID='" + ID + '\'' +
                '}';
    }
}
