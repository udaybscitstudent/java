import java.util.Scanner;
public class remove_duplicate {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = obj.nextLine();

        for(int i=0;i<str.length();i++){
            for(int j=0;j<str.length();j++){
                if(str.charAt(i) == str.charAt(j) && i != j){
                    str = str.substring(0,j) + str.substring(j+1);
                    j--; // Adjust index after removal
                }
            }
        }
        System.out.println("String after removing duplicates: " + str);
        obj.close();
    }
}
