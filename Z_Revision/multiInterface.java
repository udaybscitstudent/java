public class multiInterface {
    public static void main(String[] args){
        area a = new area();
        a.display();
    }
}

interface rectangle{
    int length = 10;
    int breadth = 20;
}
interface square{
    int side = 10;
}

class area implements rectangle, square{
    void display(){
        System.out.println("Area of rectangle is: " + (length*breadth));
        System.out.println("Area of square is: " + (side*side));
    }
}
