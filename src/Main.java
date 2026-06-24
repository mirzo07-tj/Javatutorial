public class Main {
    public static void main(String[] args) {

        Student[] students = new Student[2];
        GraduateStudent man1 = new GraduateStudent();
        man1.setName("Mirzomasrur");
        man1.setAge(19);
        man1.setGroup("B1");
        man1.displayInfo();
        man1.study();
        man1.setThesisTopic("Machine Learning");
        man1.writeThesis();
        students[0] = man1;

        Student man2 = new Student();
        man2.setName("Manuchehr Ako");
        man2.setAge(28);
        man2.setGroup("B2");
        man2.displayInfo();
        man2.study();
        students[1] = man2;

        Learnable student = new Student("МанучехрАко");
        Learnable graduateStudent = new GraduateStudent("Мирзомасрур");

        student.learn();
        graduateStudent.learn();

        for (Student s : students) {
            s.displayInfo();
            System.out.println("YEEEEE");
        }
    }
}
