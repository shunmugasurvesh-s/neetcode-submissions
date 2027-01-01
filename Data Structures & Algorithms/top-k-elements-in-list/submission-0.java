class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        ArrayList<Integer>[] sup = new ArrayList[nums.length+1];

        int cnt=0;
        for(int num : nums){
            sup[cnt] = new ArrayList<>();
            cnt++;
            int temp = freq.getOrDefault(num,0);
            freq.put(num, temp+1);
        }
        sup[cnt]= new ArrayList<>();

        for(int key : freq.keySet()){
            sup[freq.get(key)].add(key);
        }

        int ans[] =new int[k];
        cnt=0;

        for(int i=sup.length-1;i>0;i--){
            for(int j : sup[i]){
                ans[cnt]=j;
                cnt++;
                if(cnt==k){
                    return ans;
                }
            }
        }

        return ans;
    }
}