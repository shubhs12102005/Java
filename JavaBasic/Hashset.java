import java.util.*;
class Hashset {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> st = new HashSet<>();
        for(int num : nums) st.add(num);
        int MaxStreak = 0;

        for(int num: st){
           if(!st.contains(num-1)){    //Starting point
            int CurrNum = num;   //Using this for traversing while loop
            int CurrStreak = 1;
            while(st.contains(CurrNum + 1)){
                CurrNum++;
                CurrStreak++;
            }
            MaxStreak = Math.max(MaxStreak, CurrStreak);
           }
        }
        return MaxStreak;
    }
}