public class searchinmountain {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 6,3, 4, 1};
        int target = 3;
        int res = search(arr,target);
        System.out.println(res);
    }
    static int search(int[] arr, int target){
        int start = 0;
        int end = arr.length -1 ;
            int peak = peakElement(arr,target);
            int firstry = orderbinarysearch(arr, target,start, peak);
            if(firstry != -1) {
                return firstry;
            }
            return orderbinarysearch(arr, target,peak + 1, end);
    }
    static int peakElement(int[] arr, int target){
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

    static int orderbinarysearch(int[] arr, int target, int start, int end) {

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (isAsc == true) {
                if (target > arr[mid]) {
                    start = mid + 1;

                } else {
                    end = mid - 1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;

                } else {
                    start = mid + 1;
                }
            }

        }
        return -1;
    }
}
