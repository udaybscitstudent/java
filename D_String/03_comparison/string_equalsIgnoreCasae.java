public class string_equalsIgnoreCasae {
    public static void main(String args[]){
        String str1 = "uday kumar yadav";
        String str2 = "UDAY KUMAR YADAV";
        boolean isEqualIgnoreCase = str1.equalsIgnoreCase(str2); // Compare strings ignoring case

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("Are the strings equal (ignoring case)? " + isEqualIgnoreCase);    
    }
}
