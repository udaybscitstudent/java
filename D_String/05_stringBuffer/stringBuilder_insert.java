public class stringBuilder_insert {
    public static void main(String args[]){
        StringBuilder strBuilder = new StringBuilder("uday kumar yadav");
        System.out.println("Original StringBuilder: " + strBuilder);
        
        // Modify the StringBuilder using insert
        strBuilder.insert(5, " is a software engineer");
        
        // The original StringBuilder is modified
        System.out.println("After insert operation: " + strBuilder);
    }
}
