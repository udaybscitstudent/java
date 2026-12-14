import java.util.Scanner;
public class neon {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = obj.nextInt();
        int sum = 0 ;
        int n = num*num;

        while(n!=0){
            int r = n%10;
            sum = sum + r;
            n = n/10;
        }
        if(sum == num){
            System.out.println(num + " is a neon number");
        }
        else{
            System.out.println(num + " is not a neon number");
        }
        obj.close();
    }
}
