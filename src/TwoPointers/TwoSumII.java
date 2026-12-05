class Solution {
    public  int[] twoSum(int[] a, int target) {
        int[] result = new int[2];
        int l=0;
        int r=a.length-1;
       // int sum = 0;
        
        while(l<r) {
        	// sum = a[l] + a[r];
        	if(a[l] + a[r] < target) {
        		l++;
        	}
        	else if(a[l] + a[r] > target) { 
        		r--;
        	}
        	else {
                return new int[]{l+1,r+1};

        	}
        }
        return new int[]{-1, -1};
    }
}
