public class findminINrotatedArray {

    public static void main(String[] args) {
        int[] arr = {4,5,7,7,7,7,8,1,2,2,2};
        int ans = findMinDuplicates(arr);
        System.out.println(ans);
    }
    static int findMinDuplicates(int[] arr) {

        int start = 0;
        int end = arr.length -1 ;

        while(start  < end){
            int mid = start + (end - start)/2;
            if(arr[end]>arr[mid]){
                end = mid;


            }
            else if (arr[end] <  arr[mid]) {
                start = mid + 1;
            }
            else{
                end--;
            }
        }
        return arr[start];
    }
}
