import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        University uni = new University("AITU", "Astana");

        uni.addCourse(new Course("Calculus", 5));
        uni.addCourse(new Course("Programming", 6));
        uni.addCourse(new Course("Physics", 4));
        uni.addCourse(new Course("OOP", 5));


        uni.addProfessor(new Professor("Shamil", "CS"));
        uni.addProfessor(new Professor("Ali", "Math"));
        uni.addProfessor(new Professor("Wawa", "Physics"));


        while (true) {
            System.out.println("\n1) Show university");
            System.out.println("2) Show courses");
            System.out.println("3) Show professors");
            System.out.println("4) Search course");
            System.out.println("5) Filter courses by credits");
            System.out.println("6) Sort courses by name");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 0) break;

            if (choice == 1) {
                System.out.println(uni);
            } else if (choice == 2) {
                uni.showCourses();
            } else if (choice == 3) {
                uni.showProfessors();
            } else if (choice == 4) {
                System.out.print("Text: ");
                uni.searchCourse(sc.nextLine());
            } else if (choice == 5) {
                System.out.print("Min credits: ");
                uni.filterCoursesByCredits(Integer.parseInt(sc.nextLine()));
            } else if (choice == 6) {
                uni.sortCoursesByName();
                System.out.println("Sorted.");
            }
        }

        sc.close();
    }
}
