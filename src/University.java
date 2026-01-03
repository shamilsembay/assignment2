import java.util.ArrayList;

public class University {
    private String name;
    private String city;

    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Professor> professors = new ArrayList<>();

    public University(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public void addProfessor(Professor p) {
        professors.add(p);
    }

    public void show() {
        System.out.println(name + " " + city);
    }

    public void showCourses() {
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    public void showProfessors() {
        for (Professor p : professors) {
            System.out.println(p);
        }
    }

    public void searchCourse(String text) {
        for (Course c : courses) {
            if (c.getName().toLowerCase().contains(text.toLowerCase())) {
                System.out.println(c);
            }
        }
    }

    public void filterCoursesByCredits(int minCredits) {
        for (Course c : courses) {
            if (c.getCredits() >= minCredits) {
                System.out.println(c);
            }
        }
    }

    public void sortCoursesByName() {
        courses.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    }

    public String toString() {
        return "University{name='" + name + "', city='" + city + "', courses=" + courses.size() +
                ", professors=" + professors.size() + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof University)) return false;
        University u = (University) o;
        return name.equals(u.name) && city.equals(u.city);
    }

    public int hashCode() {
        return name.hashCode() + city.hashCode();
    }
}
