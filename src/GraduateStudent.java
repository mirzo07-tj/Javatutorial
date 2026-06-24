public class GraduateStudent extends Student {
    private String thesisTopic;

    GraduateStudent() {}

    GraduateStudent(String name) {
        super(name);
    }

    public String getThesisTopic() { return thesisTopic; }
    public void setThesisTopic(String thesisTopic) { this.thesisTopic = thesisTopic; }

    public void writeThesis() {
        System.out.println("Тема диплома: " + thesisTopic);
    }

    @Override
    public void learn() {
        System.out.println(getName() + " Пишет научную работу");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Студент: " + getName());
    }
}