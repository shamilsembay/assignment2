import java.util.Objects;

public class Professor extends Person {
    private String department;

    public Professor(String name, String department) {
        super(name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void show() {
        System.out.println(getName() + " " + department);
    }

    public String toString() {
        return "Professor{name='" + getName() + "', department='" + department + "'}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Professor)) return false;
        if (!super.equals(o)) return false;
        Professor that = (Professor) o;
        return Objects.equals(department, that.department);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), department);
    }
}
