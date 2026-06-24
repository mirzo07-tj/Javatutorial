//Lesson #1
//public class Main {
//    public static void main(String [] args){
//        System.out.println("Heloooooooooooooooooooo");
//    }
//}


//Lesson #2
//Объвление класса
//public class Main {
//
//
//    //Свойства(поля/fields)
//    String brand;
//    int speed;
//
//    //Methods
//    void accelerate(int amount) {
//        speed = speed + amount;
//        System.out.println(brand + " едет " + speed + " км/ч");
//    }
//
//    // Точка входа прямо здесь
//    public static void main(String[] args) {
//        //Создание объекта
//        Main car1 = new Main();
//        //Присвоение свойств
//        car1.brand = "Toyota";
//        //Вызов метода
//        car1.accelerate(60);
//
//        //Второй объект - независимый
//        Main car2 = new Main();
//        car2.brand = "BMW";
//        car2.accelerate(120); //БМВ едет 120 км/ч
//    }
//}

//Lesson #3
public class Student implements Learnable {
    private String name;
    private int age;
    private String group;

    Student() {}

    Student(String name) {
        this.name = name;
    }

    @Override
    public void learn() {
        System.out.println(name + " Усердно учит лекции");
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    void displayInfo() {
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
        System.out.println("Группа: " + group);
    }

    void study() {
        System.out.println(name + " Молодец, усердно учится");
    }
}