package week2;

class Student {
    int id;
    String name;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class StudentEx{
    public static void main(String[] args) {

        Student obj = new Student("sonu",1);

        System.out.println(obj.name);
        System.out.println(obj.id);


    }
}




