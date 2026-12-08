public class stringBuilder_delete {
    public static void main(String args[]){
        StringBuilder strBuilder = new StringBuilder("uday kumar yadav");
        System.out.println("Original StringBuilder: " + strBuilder);
        
        // Modify the StringBuilder using delete
        strBuilder.delete(5, 20);
        
        // The original StringBuilder is modified
        System.out.println("After delete operation: " + strBuilder);
    }
}
