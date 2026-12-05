public class string_traversal {
    public static void main(String args[]){
        String str = "Hello, World!";
        System.out.println("Traversing the string:");
        for(int i = 0; i < str.length(); i++){
            System.out.println("Character at index " + i + ": " + str.charAt(i));
        }
    }
}
