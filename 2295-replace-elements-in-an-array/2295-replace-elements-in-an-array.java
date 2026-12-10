class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i], i);
        }
        for(int[] ops: operations) {
            int idx = map.getOrDefault(ops[0], -1);
            int val = ops[1];
            if(idx>=0) {
                nums[idx] = val;
                map.put(nums[idx], idx);
            }
        }
        return nums;
    }
}