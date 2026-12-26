class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>list=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int ans=bulbs.get(i);
            if(list.contains(ans)){
                list.remove(Integer.valueOf(ans));
            }
            else{
                list.add(ans);
            }
        }
        Collections.sort(list);
        return list;
    }
}