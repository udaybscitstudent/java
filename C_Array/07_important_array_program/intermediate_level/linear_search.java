public class linear_search {
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5,6};
        int i , SE = 15 , f=0;
        for(i=0;i<arr.length;i++){
            if(arr[i] == SE){
                f=1;
                break;
            }
        }
        if(f==1){
            System.out.println("searching element found on the #"+(i+1) +" position" );
        }
        else{
            System.out.println("Searching not found");
        }
    }
}
