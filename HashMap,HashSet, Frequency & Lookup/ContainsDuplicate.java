class  ContainsDuplicate{
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}

//Brute: Nested loop comparing every pair.
//Optimized / Alt: HashSet returning true on first duplicate, or sort and check adjacent equality (nums[i] == nums[i-1]).
//Complexity: Time O(n) with set (O(n \log n) sorting), 
//Space O(n) with set (O(1) sorting). Note: Set is faster; sorting saves memory.
