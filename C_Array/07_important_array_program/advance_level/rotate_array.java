public class rotate_array {
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        int k = 2;
        // left rotation 

        /* 
        for(int i=0;i<k;i++){
            int temp = arr[0];
            for(int j=0;j<arr.length-1;j++){
                arr[j]=arr[j+1];
            }
            arr[arr.length-1] = temp;
        }
         */

        // right rotation 
        for(int i=0;i<k;i++){
            int temp = arr[arr.length-1];
            for(int j=arr.length-1;j>0;j--){
                arr[j]=arr[j-1];
            }
            arr[0] = temp;
        }

        System.out.println("After right rotation");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
