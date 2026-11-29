package F_OOP.inheritance;

public class hierarchy_inheritance {
    public static void main(String args[]){
        sum s = new sum();
        s.add();

        mult m = new mult();
        m.multplication();
    }
}

class base{
    int x =10;
    int y = 20;
}

class sum extends base{
    void add(){
        System.out.println("Sum = "+(x+y));
    }
}

class mult extends base{
    void multplication(){
        System.out.println("mult = "+ (x*y));
    }
}
