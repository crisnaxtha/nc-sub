class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int len = heights.length;
        int l = 0, r = len - 1;

        while( l < r) {
            int minHeight = Math.min(heights[l], heights[r]);
            int breadth = r - l;

            maxArea = Math.max(maxArea, minHeight * breadth);

            if(heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return maxArea;
    }
}
