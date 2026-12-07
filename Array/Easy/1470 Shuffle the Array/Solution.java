import java.util.Arrays;

class Solution{

    public static void main(String... args){
        int[] nums = {1,2,3,4,5,6,7,8,9,0};
        int n = nums.length/2;
        Solution obj = new Solution();
        int[] result = obj.shuffle(nums, n);
        System.out.println(Arrays.toString(result));
    }

    public int[] shuffle(int[] nums, int n) {
        if ((nums.length%2)!=0) { return nums; }  
        int[] ans = new int[nums.length];
        int i=0, j=(nums.length/2), k=0;
        while (k!= (nums.length)){
            ans[k] = nums[i];
            ans[k+1] = nums[j];
            k+=2;
            i+=1;
            j+=1;
        }
        return ans;
    }

}
