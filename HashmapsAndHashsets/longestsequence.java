class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        if(nums.length == 0) {
            return 0;
        }
        for(int i = 0; i < nums.length; i++) {
            seen.add(nums[i]);
        }
        int longest = 0;
        for(int num : seen) {
            int currentnum = 0;
            int currentstreak = 0;
            if(!seen.contains(num - 1)) {
                currentnum = num;
                currentstreak++;

                while(seen.contains(currentnum+1)) {
                    currentnum++;
                    currentstreak++;
                }
            }
            longest = Math.max(longest, currentstreak);
        }
        return longest;
    }
}
