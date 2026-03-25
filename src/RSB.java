public class RSB {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,8,0,1,2};

        int ans = findPivot(arr);
        int target = 1;
        int result = search(arr,target,ans);
        System.out.println(ans);
        System.out.println(result);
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

    static int search(int[] arr,int target, int pivot){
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
