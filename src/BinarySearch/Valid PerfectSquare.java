class Solution {
    public boolean isPerfectSquare(int num) {
        long l = 0;
        long h = num;
        while(l<=h) {
          long m = l+(h-l)/2;
          long sq = m*m;

          if(sq == num) {
            return true;
          } 
           else if(sq > num) {
            h = m-1;
           }
           else {
            l = m+1;
           }
        }
        return false;
    }
}
