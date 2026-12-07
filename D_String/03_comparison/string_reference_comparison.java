public class string_reference_comparison {
    public static void main(String args[]){
        String str1 = "uday kumar yadav";
        String str2 = "uday kumar yadav";
        String str3 = new String("uday kumar yadav");
        
        // Compare references using '=='
        boolean isSameReference1 = (str1 == str2); // true, same reference in string pool
        boolean isSameReference2 = (str1 == str3); // false, different references

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("String 3: " + str3);
        System.out.println("Are str1 and str2 the same reference? " + isSameReference1);
        System.out.println("Are str1 and str3 the same reference? " + isSameReference2);
    }
}
