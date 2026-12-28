class Solution {
    public int reverse(int x) {
        int rev = 0;
        while(x != 0)
        {
            int nextrev = rev*10 + x%10;

            if((nextrev-(x%10))/10 != rev)
            {
                return 0;
            }

            rev = nextrev;
            x = x/10;
        }
        return rev;
    }
}