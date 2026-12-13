class Solution {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> freqmap = new HashMap<>();
        for(int num : nums){
            freqmap.put(num,freqmap.getOrDefault(num,0)+1);
                  }
        int maxfreq = 0;
        for(int num : freqmap.values()){
            maxfreq = Math.max(maxfreq,num);
        }
        int ans = 0;
        for(int num : freqmap.values()){
            if(num==maxfreq){
                ans = ans+maxfreq; 
            }
        }
        return ans;
    }
}