package week4;

class Tiger{
    void eat() {
        System.out.println("simple eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
}

public class AnimalEx {
    public static void main(String[] args) {

        Tiger obj = new Tiger();
        obj.eat();
        obj.eat("suguna chicken");

    }
}