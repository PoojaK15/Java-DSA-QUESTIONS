public class findminInuniqueArray {
    public static void main(String[] args) {
        int[] arr = {4,5,7,8,0,1,2};
        int ans = findMin(arr);
        System.out.println(ans);
    }
    static int findMin(int[] arr) {

        int start = 0;
        int end = arr.length -1 ;

        while(start  < end){
            int mid = start + (end - start)/2;
            if(arr[end]>arr[mid]){
                end = mid;


            }
            if (arr[end] <  arr[mid]) {
                start = mid + 1;
            }


        }
        return arr[start];
    }
}
