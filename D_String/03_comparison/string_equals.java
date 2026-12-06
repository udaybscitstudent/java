public class string_equals {
    public static void main(String args[]){
        String str1 = "uday kumar yadav";
        String str2 = "uday kumar yadav";
        String str3 = "uday singh yadav";

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("String 3: " + str3);

        System.out.println("str1 equals str2: " + str1.equals(str2));
        System.out.println("str1 equals str3: " + str1.equals(str3));
    }
}
