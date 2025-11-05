public abstract class KLTN<T extends Student, V extends People> implements Comparable<KLTN<T, V>>{
    private T student;
    private V instructor;
    private String name;

    public KLTN(T student, V instructor, String name) {
        this.student = student;
        this.instructor = instructor;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public T getStudent() {
        return student;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public V getInstructor() {
        return instructor;
    }

    public void setInstructor(V instructor) {
        this.instructor = instructor;
    }

    public int CompareTo(KLTN<T, V> other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "KLTN{" +
                "student=" + student +
                ", instructor=" + instructor +
                ", name='" + name + '\'' +
                '}';
    }

}
