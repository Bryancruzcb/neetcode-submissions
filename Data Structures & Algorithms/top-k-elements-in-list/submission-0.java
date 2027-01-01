class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> count = new HashMap<>();
        List<Integer>[] bucket = new ArrayList[nums.length + 1];

        for(int i: nums){
            int current = count.getOrDefault(i,0);
            count.put(i, current + 1);
        }
        
        for(int key: count.keySet()){
            int frequency = count.get(key);

            if(bucket[frequency] == null){
                bucket[frequency] = new ArrayList<>();
            }
        bucket[frequency].add(key);
        }

        int[] result = new int[k];
        int index = 0;

        for(int i = bucket.length - 1; i > 0; i--){
            if(bucket[i] != null){
                for (int num : bucket[i]){
                    result[index] = num;
                    index++;
                    if(index == k){
                        return result;
                    }
                }
            }
        }
    return result;

    }
}
