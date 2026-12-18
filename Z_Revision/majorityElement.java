class majorityElement{
    public static void main(String args[]){
        int arr[] = {20,20,30,20,10};
        int c=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    c=c+1;
                }
            }
            if(c>=(arr.length)/2){
                System.out.println("majority element = "+arr[i]);
                break;
            }
        }
    }
}