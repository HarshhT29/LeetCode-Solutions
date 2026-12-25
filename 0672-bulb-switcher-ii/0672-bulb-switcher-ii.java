class Solution {
    public int flipLights(int n, int presses) {
        return Math.min(1 << (n = Math.min(3, n)), n * presses + 1);
    }
}