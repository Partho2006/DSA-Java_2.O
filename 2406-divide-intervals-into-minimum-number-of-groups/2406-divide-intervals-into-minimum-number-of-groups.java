class Solution {
    public int minGroups(int[][] intervals) {
        int n=intervals.length;
        int[] st=new int[n];
        int[] end=new int[n];

        for (int i=0; i<n; i++){
            st[i]=intervals[i][0];
            end[i]=intervals[i][1];
        }
        Arrays.sort(st);
        Arrays.sort(end);

        int end_ptr=0, c=0;
        for (int j : st) {
            if (j > end[end_ptr]) {
                end_ptr++;
            } else {
                c++;
            }
        }
        return c;
    }
}