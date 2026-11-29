public class pair_sum {
    public static void main(String args[]){
        int arr[] = {1,2,5,7,10};
        int target = 9;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] +  arr[j]==target){
                    System.out.print("Pair of given sum = [ "+arr[i]+" , "+arr[j]+" ]");
                    return;
                }
            }
        }
    }
}
