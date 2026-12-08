public class stringBuilder_append {
    public static void main(String args[]){
        StringBuilder strBuilder = new StringBuilder("uday kumar yadav");
        System.out.println("Original StringBuilder: " + strBuilder);
        
        // Modify the StringBuilder using append
        strBuilder.append(" is a software engineer");
        
        // The original StringBuilder is modified
        System.out.println("After append operation: " + strBuilder);
    }
}
