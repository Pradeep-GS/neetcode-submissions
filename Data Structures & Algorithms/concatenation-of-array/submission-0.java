class Solution {
    public int[] getConcatenation(int[] nums) {
        int res [] = new int[nums.length*2];
        int in = 0;
        for(int i=0;i<nums.length;i++)
        {
            res[in++]=nums[i];
        }
        for(int j=0;j<nums.length;j++)
        {
            res[in++]=nums[j];
        }
        return res;
    }
}