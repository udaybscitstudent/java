public class maximum_subarray_product {
    public static void main(String args[]){
        int arr[] = {1,-3,5,-4,-2,5};
        int max_product = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int currProduct =1;
            for(int j=i+1;j<arr.length;j++){
                currProduct *= arr[j];
                max_product = Math.max(max_product, currProduct);
            }
        }
        System.out.println("maximum product subarray="+max_product);
    }
}
