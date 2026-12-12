class Solution {
    public long maxProduct(int[] nums) {
        long ak = 0; // Largest absolute value
        long qk = 0; // Second largest absolute value

        for (int ek : nums) {
            long vk = Math.abs((long) ek);
            if (vk > ak) {
                qk = ak;
                ak = vk;
            } else if (vk > qk) {
                qk = vk;
            }
        }

        return ak * qk * 100000L;
    }
}
