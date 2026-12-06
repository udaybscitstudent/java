public class string_trim {
    public static void main(String args[]){
        String str = "   UDAY kumar yadav   ";
        String trimmedStr = str.trim(); // Remove leading and trailing whitespace

        System.out.println("Original String: '" + str + "'");
        System.out.println("Trimmed String: '" + trimmedStr + "'");    
    }
}
