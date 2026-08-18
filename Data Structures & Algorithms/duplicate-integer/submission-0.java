class Solution {
    public boolean hasDuplicate(int[] nums) 
    {
    Set<Integer> set=new HashSet<>();
    for(int x : nums)
    {
    if(!set.add(x)) return true;
    set.add(x);
    }
    return false;
        
    }
}