class Solution {
    public String replaceDigits(String s) {
        char[] aa = s.toCharArray();
        
        for (int bb = 1; bb < aa.length; bb += 2) {
            aa[bb] = (char) (aa[bb - 1] + (aa[bb] - '0'));
        }
        
        return new String(aa);
    }
}
