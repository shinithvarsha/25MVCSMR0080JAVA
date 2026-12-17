package week4;

class mom{
    int height(){
        return 5;
    }

}

class sister extends mom{
    int height(){
        return 6;
    }

}

class brother extends mom{

}

public class HierarEx {
    public static void main(String[] args) {

        mom obj = new mom();
        System.out.println(obj.height());

    }
}
