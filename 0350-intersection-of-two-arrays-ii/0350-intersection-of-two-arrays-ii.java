class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<nums1.length;i++){
            l1.add(nums1[i]);
        }
        for(int j=0;j<nums2.length;j++){
            l2.add(nums2[j]);
        }

        for(int i=0;i<nums2.length;i++){
            if(l1.contains(nums2[i])){
                list.add(nums2[i]);
                l1.remove(Integer.valueOf(nums2[i]));
            }
        }
        int k=0;
        int ans[] = new int[list.size()];
        for(int i=0;i<ans.length;i++){
             ans[k++] = list.get(i);
        }
       
        return ans;
     }
}