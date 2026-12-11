class Solution {
    public int calPoints(String[] operations) {
        int[]arr = new int[operations.length];
        int index = 0;
        for(String game:operations){
            switch (game){
                case "+":
                    arr[index] = arr[index-1]+arr[index-2];
                    index++;
                    break;
                case"D":
                    arr[index] = 2*arr[index-1];
                    index++;
                    break;
                case "C":
                    index--;
                    break;
                default:
                    arr[index] = Integer.valueOf(game);
                    index++;
                    break;
            }
        }
        int sum = 0;
        for(int i=0;i<index;i++){
            sum += arr[i];
        }
        return sum;
    }
}