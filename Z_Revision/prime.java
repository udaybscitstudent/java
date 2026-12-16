import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter any number:");
        int n = obj.nextInt();
        boolean prime = true;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                prime=false;
                break;
            }
        }
        if(prime==true){
            System.out.println(n+" is prime number");
        }
        else{
            System.out.println(n+" is not prime number");
        }
        obj.close();
    }
}
