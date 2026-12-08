public class stringBuffer_append {
    public static void main(String args[]){
        StringBuffer strBuffer = new StringBuffer("uday kumar yadav");
        System.out.println("Original StringBuffer: " + strBuffer);
        
        // Modify the StringBuffer using append
        strBuffer.append(" is a software engineer");
        
        // The original StringBuffer is modified
        System.out.println("After append operation: " + strBuffer);
    }
}
