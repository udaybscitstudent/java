import java.util.Scanner;
public class count_vowel_consonent {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("enter string:");
        String str = obj.nextLine();
        int vc=0 , cc=0;

        char c;
        for(int i=0;i<str.length();i++){
            c = str.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c=='U'){
                vc++;
            }
            else if((c>='a' && c<='z') || (c>='A' && c<='Z')){
                cc++;
            }
            
        }
        System.out.println("Number of vowels: " + vc);
        System.out.println("Number of consonants: " + cc);
        obj.close();
    }
}
