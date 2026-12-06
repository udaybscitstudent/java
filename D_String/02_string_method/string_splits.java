public class string_splits {
    public static void main(String args[]){
        String str = "uday kumar yadav";
        String[] splitStr = str.split(" "); // Split the string by spaces

        System.out.println("Original String: " + str);
        System.out.println("Split String: ");
        for(String s : splitStr){
            System.out.println(s);
        }
    }
}
