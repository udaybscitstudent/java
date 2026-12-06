public class string_contains {
    public static void main(String args[]){
        String str = "uday kumar yadav";
        boolean containsKumar = str.contains("kumar"); // Check if "kumar" is present in the string

        System.out.println("Original String: " + str);
        System.out.println("Contains 'kumar': " + containsKumar);    
    }
}
