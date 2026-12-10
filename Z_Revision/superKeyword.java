public class superKeyword {
    public static void main(String args[]){
        sum s = new sum();
        s.show();
    }
}

class number{
    int a = 10;
    void show(){
        System.out.println("The value of a = "+a);
    }
}

class sum extends number{
    int b=10;
     sum(){
        System.out.println("The value of b="+b);
        System.out.println("The sum of a+b = "+(super.a+b));
    }
}

