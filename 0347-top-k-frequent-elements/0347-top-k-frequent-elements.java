class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map = new HashMap<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(!map.containsKey(nums[i])) map.put(nums[i],1);
            else{
                int freq = map.get(nums[i]);
                freq++;
                map.put(nums[i],freq);
            }
        }
        PriorityQueue<Integer>pq = new PriorityQueue<>((a,b)->Integer.compare(map.get(a),map.get(b)));
        for(int ele:map.keySet()){
            pq.add(ele);
            if(pq.size()>k) pq.remove();
        }
        int[]arr = new int[k];
        int i=0;
        while(pq.size()>0){
            arr[i] = pq.remove();
            i++;
        }
        return arr;
    }
}

