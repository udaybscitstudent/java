public class average_element {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,50,60,70,80};

        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }

        double average = (double)sum/arr.length;
        System.out.println("Average of all elements is: "+average);
    }
}
