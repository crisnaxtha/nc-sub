class Solution {
    public int maxArea(int[] heights) {
        int res = 0;

        int l = 0, r = heights.length - 1;

        while (l < r) {
            int minHeight = Math.min(heights[l], heights[r]);
            int width = r - l;
            res = Math.max(res, minHeight * width);

            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return res;
    }
}