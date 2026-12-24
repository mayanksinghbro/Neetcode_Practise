class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> emptyset = new HashSet<>();
        for(int i:nums){
            if(emptyset.contains(i)){
                return true;
            }
            emptyset.add(i);
        }
        return false;
    }
}