class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int threshold = nums.length / 3;
        List<Integer> ans = new ArrayList<>();
        for(int num : nums) {
            int count = map.getOrDefault(num, 0) + 1;
            if(count == threshold + 1) {
                ans.add(num);
            }
            map.put(num, count);
        }
        return ans;
    }
}
