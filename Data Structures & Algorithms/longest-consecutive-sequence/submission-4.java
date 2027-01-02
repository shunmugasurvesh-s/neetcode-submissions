class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],nums[i]+1);
        }

        HashMap<Integer, Integer> cpy = new HashMap<>(map);

        int max = 0;
        for(int key : map.keySet()){
            if(!cpy.containsKey(key)){
                continue;
            }
            if(cpy.containsKey(key-1)){
                cpy.remove(key);
                continue;
            }

            int temp =key;

            int res=1;
            while(true){
                if(map.containsKey(map.get(temp))){
                    res++;
                    cpy.remove(temp);
                    temp = map.get(temp);
                    
                }
                else{
                    cpy.remove(temp);
                    break;
                }
            }
            if(res>max){
                max=res;
            }
        }
        return max;

    }
}
