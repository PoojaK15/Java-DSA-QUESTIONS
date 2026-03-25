public class RSBduplicates {
    public static void main(String[] args) {
        int[] arr = {4,4,5,6,7,7,8,0,1,2};

        int ans = findPivotduplicates(arr);
        int target = 1;
        int result = searchduplicates(arr,target,ans);
        System.out.println(arr[ans]);
        System.out.println(result);
    }
    static int findPivotduplicates(int[] arr){
        int start = 0;
        int end = arr.length -1 ;
        //int pivot = -1;
        while(start<= end){
            int mid = start + (end - start)/2;

            if(mid < end && arr[mid]>arr[mid+1]){
                //pivot = mid;
                return mid;
            }
            if (mid> start && arr[mid]<arr[mid-1]) {
                //pivot = mid -1;
                return mid-1;
            }
            if(arr[mid]<= arr[start]){
                end = mid -1;

            }
            else{
                start= mid +1;
            }


            //if mid = end = start
            //ignore duplicates
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {


                //is start is pivot
                if (arr[start] > arr[start + 1]) {
                    return start;
                }
                start++;

                // if end is pivot
                if (arr[end] < arr[end - 1]) {
                    return end - 1;
                }

            }
            // left side is sorted, so pivot should be in right
            else if(arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }
        return -1;
    }

    static int findPivot(int[] arr){
        int start = 0;
        int end = arr.length -1 ;
        //int pivot = -1;
        while(start<= end){
            int mid = start + (end - start)/2;

            if(mid < end && arr[mid]>arr[mid+1]){
                //pivot = mid;
                return mid;
            }
            if (mid> start && arr[mid]<arr[mid-1]) {
                //pivot = mid -1;
                return mid-1;
            }
            if(arr[mid]<= arr[start]){
                end = mid -1;

            }
            else{
                start= mid +1;
            }

        }
        return -1;
    }



    static int searchduplicates(int[] arr,int target, int pivot){
        int start=0,end = arr.length -1;
        if(pivot == -1){
            return binarysearch(arr,target,start,end);
        }
        if(arr[pivot] == target){
            return pivot ;
        }
        if(target >= arr[0]){

            return binarysearch(arr,target,start,pivot-1);
        }
        else {
            return binarysearch(arr,target,pivot+1,end);

        }

        //for duplicates values, we will ignore duplicates



    }

    static int binarysearch(int[] arr , int target, int start, int end){


        while(start  <= end){
            int mid = start + (end - start)/2;
            if(target>arr[mid]){
                start = mid + 1;

            }
            else if (target <  arr[mid]) {
                end = mid -1;
            }
            else{
                return mid;
            }


        }
        return -1;
    }

}
