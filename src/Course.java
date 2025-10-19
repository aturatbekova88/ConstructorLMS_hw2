public class Course {

    String courseName;
    String instructorName;
    Student[] students;

    public Course(String courseName, String instructorName, Student[] students) {
        if (courseName.length() <= 2) {
            System.out.println("Атын туура жазыныз");
        } else {
            this.courseName = courseName;
        }
        this.instructorName = instructorName;
        this.students = students;
    }
}
