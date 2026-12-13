public class constructor {
    public static void main(String[] args){
        sum s = new sum(10, 20);
        
    }
}

class sum{
    sum(int a, int b){
        System.out.println("Sum is: " + (a+b));
    }
}
