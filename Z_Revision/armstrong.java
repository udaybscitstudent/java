import java.util.Scanner;
public class armstrong{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number");
        String num = obj.nextLine();
        int length = num.length();
        int sum = 0;
        int n = Integer.parseInt(num);
        int number= n;
        while(n!=0){
            int d = n%10;
            sum = sum + (int)Math.pow(d , length);
            n=n/10;
        }

        if(sum==number){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not armstrong number");
        }

        obj.close();

    }
}