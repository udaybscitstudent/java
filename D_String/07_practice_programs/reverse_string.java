import java.util.Scanner;
public class reverse_string {
    public static void main(String args[]){
         Scanner obj = new Scanner(System.in);
         System.out.println("Enter a string:");
         String str = obj.nextLine();

         String rev = "";
         for(int i=str.length()-1;i>=0;i--){
            rev = rev+str.charAt(i);
         }
         
        System.out.println("Reverse string="+rev);

        obj.close();
    }
}
