class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,String> map = new HashMap();

        for(int num : nums){
            String integer = map.get(num);
            if(integer == null){
                map.put(num,"num");
            }else{
                return true;
            }
        }
        return false;
        
    }
}