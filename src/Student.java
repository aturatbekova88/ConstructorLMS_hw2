public class Student {

    String firstName;
    int age;
    int typingWord;

    public Student(String firstName, int age, int typingWord) {
        this.firstName = firstName;
        this.age = age;

        if(age < 16) {
            System.out.println(firstName+"  окуга мумкунчулугу жок, typingWord = 0!");
        }else {
            this.typingWord = typingWord;
        }
    }

}
