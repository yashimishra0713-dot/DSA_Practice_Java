class ContainsDuplicateII {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int j=map.get(nums[i]);
                if(Math.abs(i-j)<=k){
                    return true;
                }
                else{map.put(nums[i],i);
                }
            }
            else{
                map.put(nums[i],i);
            }
        }
        return false;
        
    }
}


/*219. Contains Duplicate II 
(Easy)Brute: For each i, check j up to min(n - 1, i + k).
Optimized / Alt: Maintain a sliding HashSet of size at most k (remove nums[i - k - 1] when i > k),
  or store lastIndex[val] in a map and check i - lastIndex[val] <= k.
  Complexity: Time $O(n)$, Space $O(min(n, k))$.
  Note: Remember to update lastIndex[val] = i even if the distance check fails.*/
