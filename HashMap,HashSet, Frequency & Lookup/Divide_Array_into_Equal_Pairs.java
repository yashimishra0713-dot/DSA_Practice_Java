class  Divide_Array_into_Equal_Pairs {
    public boolean divideArray(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int c:map.values()){
            if(c%2!=0){
                return false;
            }
        }
        return true;
        
    }
}

/*Brute: Count frequencies, then compare every pair of counts.
Optimized: Frequency map for elements + HashSet of frequency values; if freqSet.size() == freqMap.size(), all occurrences are unique.
Complexity: Time O(n), Space O(n). 
Note: Two distinct numbers can have the same count—only the counts themselves must be distinct.
*/
