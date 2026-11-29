package F_OOP.inheritance;

public class multilevel_inheritance {
    public static void main(String args[]){
        multiplevel m = new multiplevel();
        m.sum();
        m.mult();
    }
}

class base{
    int a=10;
    int b = 20;
}
class derived extends base{
    void sum(){
        System.out.println("sum = "+(a+b));
    }
}

class multiplevel extends derived{
    void mult(){
        System.out.println("mult = "+(a*b));
    }
}