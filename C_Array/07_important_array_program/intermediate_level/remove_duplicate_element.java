public class remove_duplicate_element {
    public static void main(String args[]){
        int arr[] = {1,2,5,2,8,3,3};
        int length = arr.length;
        for(int i=0;i<length;i++){
            for(int j=i+1;j<length;j++){
                if(arr[i] == arr[j]){
                    for(int k = j;k<length-1;k++){
                        arr[k] = arr[k+1];
                    }
                    length--; // Reduce the effective length of the array
                    j--;
                }
            }
        }

        System.out.println("array element");
        for(int i=0;i<length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
