public class stringBuffer_insert {
    public static void main(String args[]){
        StringBuffer strBuffer = new StringBuffer("uday kumar yadav");
        System.out.println("Original StringBuffer: " + strBuffer);
        
        // Modify the StringBuffer using insert
        strBuffer.insert(5, " is a software engineer");
        
        // The original StringBuffer is modified
        System.out.println("After insert operation: " + strBuffer);
    }
}
