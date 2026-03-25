public class mountainarray {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 6, 4, 1};

        int result = peakElement(arr);
        System.out.println(result);
    }
    static int peakElement(int[] arr){
        int start = 0;
        int end = arr.length -1 ;


        while(start  < end){
            int mid = start + (end - start)/2;

            if(arr[mid] > arr[mid+1]){
                end = mid ;
            //decreasing part
                //and it may be  the answer but look at left
                //end != mid -1;

            }
            else{
                start   = mid + 1;
                //ascending part of the array

            }
            //end of the loop start will be equal to end and that will be our answer
            //so we can return any of these in our answer


        }
        return start;
    }
}
