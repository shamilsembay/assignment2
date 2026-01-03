import java.util.Objects;

public class Course {
    private String name;
    private int credits;

    public Course(String name, int credits) {
        this.name = name;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void show() {
        System.out.println(name + " " + credits);
    }

    public String toString() {
        return "Course{name='" + name + "', credits=" + credits + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return credits == course.credits &&
                Objects.equals(name, course.name);
    }

    public int hashCode() {
        return Objects.hash(name, credits);
    }
}
