public class Teacher extends People{
    private String ID;
    private String title;

    public Teacher(String fullname, String email, String ID, String title) {
        super(fullname, email);
        this.ID = ID;
        this.title = title;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher{" + super.toString() +
                "ID='" + ID + ' ' +
                ", title='" + title + ' ' +
                '}';
    }
}
