public class longest_word {
    public static void main(String args[]){
        String str = "i am uday kumar , interesting";
        int c= 0;
        int lc = 0;
        String  long_str="";
        String long_word= "";
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i) != ' '){
                 c=c+1;
                 long_str = long_str+str.charAt(i);
            }     
            else{
                if(c>lc){
                long_word = long_str;
                long_str="";
                c=0;
                }
            }  
        }
        System.out.println("Longest word = "+long_str);
    }
}
