import java.util.*;

class Solution {
    int[] ab;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int cd = s.length();
        ab = new int[cd];
        for (int ef = 0; ef < cd; ef++) {
            ab[ef] = ef;
        }

        for (List<Integer> gh : pairs) {
            ij(gh.get(0), gh.get(1));
        }

        Map<Integer, PriorityQueue<Character>> kl = new HashMap<>();
        for (int mn = 0; mn < cd; mn++) {
            int op = qr(mn);
            kl.computeIfAbsent(op, st -> new PriorityQueue<>()).offer(s.charAt(mn));
        }

        StringBuilder uv = new StringBuilder();
        for (int wx = 0; wx < cd; wx++) {
            uv.append(kl.get(qr(wx)).poll());
        }

        return uv.toString();
    }

    int qr(int yz) {
        if (ab[yz] != yz) {
            ab[yz] = qr(ab[yz]);
        }
        return ab[yz];
    }

    void ij(int aa, int bb) {
        int cc = qr(aa);
        int dd = qr(bb);
        if (cc != dd) {
            ab[cc] = dd;
        }
    }
}
