public class stringBuffer_delete {
    public static void main(String args[]){
        StringBuffer strBuffer = new StringBuffer("uday kumar yadav");
        System.out.println("Original StringBuffer: " + strBuffer);
        
        // Modify the StringBuffer using delete
        strBuffer.delete(5, 11);
        
        // The original StringBuffer is modified
        System.out.println("After delete operation: " + strBuffer);
    }
}
