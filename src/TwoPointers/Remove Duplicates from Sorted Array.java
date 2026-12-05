class Solution {
    public int removeDuplicates(int[] a) {
        int count = 0;
	        int l=0, n=a.length;
	        for(int i=0;i<n;i++) {
	        	if(a[i] != a[l]) {
	        		l++;
	        		a[l] = a[i];
	        	}
	        }
	        return l+1;
    }
}
