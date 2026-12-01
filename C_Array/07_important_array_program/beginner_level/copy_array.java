public class copy_array {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,50,60,70,80};
        int arr1[] = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            arr1[i] = arr[i];
        }

        System.out.println("Copy array");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
}
