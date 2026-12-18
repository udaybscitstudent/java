class palindromeString{
    public static void main(String args[]){
        String str = "madam";
        String revStr = "";
        for(int i=str.length()-1;i>=0;i--){
            revStr = revStr + str.charAt(i);
        }
        System.out.println(revStr);
        if(revStr.equals(str)){
            System.out.println("Palindrome string");
        }
        else{
            System.out.println("Not Palindrome string");
        }
    }
}