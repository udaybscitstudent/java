public class string_immutable {
    public static void main(String args[]){
        String str = "uday kumar yadav";
        System.out.println("Original String: " + str);
        
        // Attempt to modify the string
        str.concat(" is a software engineer");
        
        // The original string remains unchanged
        System.out.println("After concat operation: " + str);
        
        // To actually change the string, we need to assign the result to a new variable
        String modifiedStr = str.concat(" is a software engineer");
        System.out.println("Modified String: " + modifiedStr);
    }
}
