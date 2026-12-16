import java.util.Scanner;
class palindrom{
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = obj.nextInt();
        int num = n , rev=0;
        while(n!=0){
            int d = n%10;
            rev = rev*10+d;
            n=n/10;
        }
        if(num==rev){
            System.out.println(num + " is Palindrome number");
        }
        else{
            System.out.println(num + " is Not palindrome number");
        }
    }
}