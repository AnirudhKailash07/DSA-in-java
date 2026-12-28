class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int area = 0;
        int ans = 0;

        while(left < right) {
            area = (right - left)*Math.min(height[left], height[right]);
            if(ans < area) {
                ans = area;
            }
            if(height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return ans;
    }
}
