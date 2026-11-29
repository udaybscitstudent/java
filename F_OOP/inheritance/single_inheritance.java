package F_OOP.inheritance;

public class single_inheritance {
    public static void main(String args[]){
        dog d = new dog();
        d.eating();
        d.barking();
    }
}


class animal{ //base class or parent class
    void eating(){
        System.out.println("Animal is eating");
    }
}
class dog extends animal{  //derived class or child class
    void barking(){
        System.out.println("dog is barking");
    }
}
