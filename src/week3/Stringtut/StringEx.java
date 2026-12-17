package week3.Stringtut;

public class StringEx {
    public static void main(String[] args) {
        /*
        String s="sree";
        s=s.concat("varshini");
        System.out.println(s);
        */

        /*
        String s="sree";
        String a=new String("sree");
        System.out.println(s==a); // executes address reference
         */

        /*
        String s="sree";
        String a=new String("sree");
        System.out.println(s.equals((a))); //.equals checks content value

        */

        /*
        String s=new String("sree");
        String a=new String("sree");
        System.out.println(s==a);//stores in HEAP , checks address reference so it executes false
        */

        String s=new String("sree");
        String a=new String("sree");
        System.out.println(s.equals(a)); //stores in Heap,checks content
    }
}


/*
String is immutable,it creates new object
2 ways to create object
1)String Literal
2)new keyword
==checks address reference
.equals checks content value
 */