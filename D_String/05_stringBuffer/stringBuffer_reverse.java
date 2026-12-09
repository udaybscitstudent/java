public class stringBuffer_reverse {
    public static void main(String args[]){
        StringBuffer strBuffer = new StringBuffer("uday kumar yadav");
        System.out.println("Original StringBuffer: " + strBuffer);
        
        // Modify the StringBuffer using reverse
        strBuffer.reverse();
        
        // The original StringBuffer is modified
        System.out.println("After reverse operation: " + strBuffer);
    }
}
