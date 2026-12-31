class TwoSum {
    public int[] twoSum(int[] nums, int target) {
    int[] ans=new int[2];
    HashMap<Integer,Integer> set=new HashMap<>();
    for(int i=0;i<nums.length;i++){
        int n=target-nums[i];
        if(set.containsKey(n)){
            ans[0]=set.get(n);
            ans[1]=i;
            break;
        }
        set.put(nums[i],i);
    }
    return ans;
}
        
    
}
