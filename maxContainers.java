class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int maxContainers = 0;
        int tw=0;
        for (int i = 1; i <= n*n; i++) {
             tw += w;
            if (tw > maxWeight) {
                break; 
            }
            maxContainers++;
        }
        return maxContainers;
    }
}
