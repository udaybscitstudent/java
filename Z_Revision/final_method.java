class parent{
    final void show(){
        System.out.println("This is the parent class");
    }
}

class base extends parent{
    // void display() //it can't be overriden
    {
        System.out.println("This is the child class");
    }
}



public class final_method {
    public static void main(String args[]){
        base b = new base();
        b.show();
    }
}
