class Solution {
    public int longestPalindrome(String s) {
        
        int freq[] = new int[52];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLowerCase(ch))
            freq[s.charAt(i)-'a']++;
            else if(Character.isUpperCase(ch))
            freq[s.charAt(i)-'A'+26]++;
        }
        int sum=0;
        boolean b = false;
        for(int i=0;i<freq.length;i++){
            if(freq[i]%2==0){
                sum = sum + freq[i];
            }
            else{
                sum = sum + freq[i]-1;
                b = true;
            }
        }
        if(b){
            sum++;
        }
        return sum;
    }
}