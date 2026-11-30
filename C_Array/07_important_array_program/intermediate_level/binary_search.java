public class binary_search {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,50,60};

        int se = 800;

        int i =0 , j=arr.length ,mid , f=0;
        while(i<j){
            mid = (i+j)/2;
            if(se==arr[mid]){
                f=1;
                break;
            }
            else if(se>arr[mid]){
                i=mid+1;
            }
            else{
                j=mid-1;
            }
        }
        if(f==1){
            System.out.println("Searching is found");
        }
        else{
            System.out.println("searching is not found");
        }
    }
}
