//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Student student1 = new Student("Айдана", 18, 100);
        System.out.println("имя: " + student1.firstName + "\nвозраст: " + student1.age + "\ntyping слов: " + student1.typingWord);
        Student student2 = new Student("Адина", 19, 100);
        System.out.println("имя: " + student2.firstName + "\nвозраст: " + student2.age + "\ntyping слов: " + student2.typingWord);


        Student[] students = {student1, student2};

        Course course = new Course("Peaksoft House", "Aijamal Asangazieva", students);
        System.out.println("названия курса: " + course.courseName + "\nимя инструктора: " + course.instructorName + "\nCтуденты: ");
        for (Student student : course.students) {
            System.out.println("имя: " + student.firstName + "\nвозраст: " + student.age + "\ntyping слов: " + student.typingWord);
        }
    }
}