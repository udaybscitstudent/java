import java.util.Scanner;
public class count_words {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("enter string:");
        String str = obj.nextLine();
        str = str.trim();

        // String str1[] = str.split("\\s+");

        int count = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' ' && str.charAt(i+1)!=' '){
                count++;
            }
        }
        System.out.println("number of words: " + (count + 1));

        obj.close();
    }   
}
