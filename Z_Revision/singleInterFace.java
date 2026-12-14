public class singleInterFace {
    public static void main(String[] args){
        area a = new area();
        a.display();
    }
}

interface rectangle{
    int length = 10;
    int breadth = 20;
}

class area implements rectangle{
    void display(){
        System.out.println("Area of rectangle is: " + (length*breadth));
    }
}