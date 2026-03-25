public class orderAgnostic {
    public static void main(String[] args) {

    }

    static int orderbinarysearch(int[] arr, int target, int start, int end) {

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return target;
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
