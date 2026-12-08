public class stringBuilder_reverse {
    public static void main(String args[]){
        StringBuilder strBuilder = new StringBuilder("uday kumar yadav");
        System.out.println("Original StringBuilder: " + strBuilder);
        
        // Modify the StringBuilder using reverse
        strBuilder.reverse();
        
        // The original StringBuilder is modified
        System.out.println("After reverse operation: " + strBuilder);
    }
}
