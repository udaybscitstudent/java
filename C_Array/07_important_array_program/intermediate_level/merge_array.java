public class merge_array {
    public static void main(String args[]){
        int arr1[] = {10,20,30,40,50};
        int arr2[] = {60,70,80,90,100};
        int size = arr1.length + arr2.length;
        int arr[] = new int[size];

        System.out.println("First array element");
        for(int i=0;i<arr1.length;i++){
            arr[i] = arr1[i];
            System.out.print(arr1[i]+" ");
        }
        System.out.println();

        System.out.println("\nSecond array element");
        for(int i=0;i<arr2.length;i++){
            int j = arr1.length+i;
            arr[j] = arr2[i];
            System.out.print(arr2[i]+" ");
        }
        System.out.println();

        // printing all elements of merged array
        System.out.println("\nMerged array element:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
