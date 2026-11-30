public class duplicate_element {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,10,20};

        System.out.println("Duplicate Element");
        for(int i = 0; i<arr.length;i++){
            for(int j=i+1 ; j<arr.length;j++){
                if(arr[i] == arr[j]){
                    System.out.print(arr[i]+" ");
                    break;
                }
            }
        }
    }
}
