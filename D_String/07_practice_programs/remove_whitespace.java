import java.util.Scanner;
public class remove_whitespace {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a string");
        String str = obj.nextLine();
        String result = "";

        // String result = str.replaceAll("\\s", "");
        // System.out.println(str);

        for(int i=0;i<str.length();i++){
            if(str.charAt(i) != ' '){
                result = result+str.charAt(i);
            }
        }
        System.out.println(result);
        obj.close();
    }
}
