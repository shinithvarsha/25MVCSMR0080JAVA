package week4;

class Mat{
    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }
}

public class polymorphismEx {
    public static void main(String[] args){
        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));

    }
}
/*
polymorphism

compile Time polymorphism (method overloading)
runtime polymorphism (method overriding)

compile time polymorphism (method overloading)

--------------------------------

some class
method name should be same
return type should be same
no of parameters should be different
-----------------------------------
runtime polymorphism (method overriding)
 */
