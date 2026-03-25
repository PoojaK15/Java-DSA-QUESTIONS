public class posOfElementIninfiniteArray {
    public static void main(String[] args) {
            int[] num = {2,3,5,6,7,8,10,13,15,20,23,30};
            int ans = position( num , 15);
        System.out.println(ans);

    }
    static int position(int[] num, int target) {
        int start = 0, end = 1;
        int temp = 0;
        while (target > num[end]) {
            temp = end + 1;
            end = end + (end - start + 1);
            start = temp;
        }
        return binarysearch( num, start, end , target);

    }

    static int binarysearch(int[] num, int start, int end, int target){

        while(start  <= end){
            int mid = start + (end - start)/2;
            if(target> num[mid]){
                start = mid + 1;

            }
            else if (target <  num[mid]) {
                end = mid -1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
