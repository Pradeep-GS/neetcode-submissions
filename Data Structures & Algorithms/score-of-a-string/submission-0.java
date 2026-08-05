class Solution {
    public int scoreOfString(String s) {
        int score = 0;
        char c [] = s.toCharArray();
        for(int i=0;i<c.length-1;i++)
        {
            score += Math.abs((int) c[i]-c[i+1]);
        }
        return score;
    }
}