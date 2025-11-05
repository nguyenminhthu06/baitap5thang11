public class People {
    protected String fullname;
    protected String email;

    public People (String fullname, String email) {
        this.fullname = fullname;
        this.email = email;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "full name'" + getFullname() + ' ' +
                ", email='" + getEmail() + ' ';
    }
}
