public class leetcode744 {
    public static void main(String[] args) {
        char[] letters = {'c','f','g','z'};
        int target = 'c';
        char ans = ceil_letters(letters, target);
        System.out.println(ans);
    }
    static char ceil_letters(char[] letters , int target){

        int start = 0;
        int end = letters.length -1 ;



        while(start  <= end){
            int mid = start + (end - start)/2;
            if(target<letters[mid]){
                end = mid - 1;

            }
            else {
                start = mid + 1;
            }

        }
        return letters[start% letters.length];

    }
}
