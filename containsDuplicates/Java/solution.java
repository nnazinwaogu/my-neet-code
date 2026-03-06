//import java.util.HashSet;

class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> myHashSet = new HashSet<>();
        for (int num : nums) myHashSet.add(num);
        if (myHashSet.size() != nums.length) {
            return true;
        }
        return false;    
    }
}