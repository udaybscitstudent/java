public class maximum_subarray_sum {
    public static void main(String args[]){
        int arr[] = {2, -3, 5, -1, 4, -2};
        int max_sum = Integer.MIN_VALUE;
        for(int st=0;st<arr.length;st++){
            int currSum = 0;
            for(int end=st;end<arr.length;end++){
                currSum += arr[end];
                max_sum = Math.max(currSum, max_sum);
            }
        }
        System.out.println("Maximum subarray sum = "+max_sum);
    }
}
