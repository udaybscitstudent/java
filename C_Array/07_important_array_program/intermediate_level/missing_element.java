public class missing_element {
    public static void main(String args[]){
        int arr[] = {1,2,3,5,6,7,8};
        int n = arr.length+1;
        int expected_sum = n*(n+1)/2  ;
        int actualSum=0;
        for(int i=0;i<arr.length;i++){
            actualSum += arr[i];
        }
        int missing = expected_sum - actualSum;
        System.out.println("Missing element="+missing);
    }
}
