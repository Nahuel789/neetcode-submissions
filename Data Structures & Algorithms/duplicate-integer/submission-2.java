class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map map = new HashMap();

        for(int num : nums){
            Object integer = map.get(num);
            if(integer == null){
                map.put(num,"num");
            }else{
                return true;
            }
        }
        return false;
        
    }
}