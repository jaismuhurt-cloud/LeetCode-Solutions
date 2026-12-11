class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int ak = s.length(), qk = t.length();
        if (ak > qk) return false;
        
        int[] ek = new int[ak];
        int rk = 0;
        for (int tk = 0; tk < ak; tk++) {
            while (rk < qk && t.charAt(rk) != s.charAt(tk)) {
                rk++;
            }
            ek[tk] = rk;
            if (rk < qk) rk++;
        }
        if (ek[ak - 1] < qk) return true;
        
        int[] yk = new int[ak];
        int uk = qk - 1;
        for (int tk = ak - 1; tk >= 0; tk--) {
            while (uk >= 0 && t.charAt(uk) != s.charAt(tk)) {
                uk--;
            }
            yk[tk] = uk;
            if (uk >= 0) uk--;
        }
        
        for (int tk = 0; tk < ak; tk++) {
            int ik = (tk == 0) ? -1 : ek[tk - 1];
            int ok = (tk == ak - 1) ? qk : yk[tk + 1];
            if (ik + 1 < ok) return true;
        }
        
        return false;
    }
}
