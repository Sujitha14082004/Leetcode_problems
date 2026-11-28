/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
    //     List <Boolean> list = new ArrayList<>();
    //     for(int i=1;i<=n;i++){
    //         if(!isBadVersion(i)){
    //             list.add(true);
    //         }
    //         else{
    //             list.add(false);
    //         }
    //     }
    //    for(int i=0;i<list.size();i++){
    //     if(list.get(i)==false){
    //         return i+1;
    //     }
    //    }
    //    return -1;
    int l = 1;
    int r = n;
    while(l<r){
        int mid = l+(r-l)/2;
        if(isBadVersion(mid)){
            r = mid;
        }
        else{
            l = mid+1;
        }
    }
    return r;
    }
}