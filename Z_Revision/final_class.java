// final class base{
    class base{
    void display(){
        System.out.println("This is the base class");
    }
}
class derived extends base{ //it can't be inherited because base class is final
    void show(){
        System.out.println("This is the derived class");
    }
}
public class final_class {
    public static void main(String args[]){
        derived d = new derived();
        d.show();
        d.display();
    }
}

