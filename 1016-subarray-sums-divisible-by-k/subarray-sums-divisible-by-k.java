class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] ab = new int[k];
        ab[0] = 1;
        int cd = 0;
        int ef = 0;

        for (int gh : nums) {
            cd = (cd + gh % k + k) % k;
            ef += ab[cd];
            ab[cd]++;
        }

        return ef;
    }
}
