class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int max=n*n*w;
        if(maxWeight>max){
            return n*n;
        }
        return maxWeight/w;
    }
}