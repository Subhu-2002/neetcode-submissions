class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer>[] list = new List[nums.length+1];
        int []res = new int[k];

        for(int num : nums) 
            map.put(num, map.getOrDefault(num, 0)+1);

        for(int key : map.keySet()) {
            if(list[map.get(key)] == null) 
                list[map.get(key)] = new ArrayList<>();

            list[map.get(key)].add(key);
        }

        int count = 0;
        for(int i=list.length-1; i>=0; i--) {
            List<Integer> lst = list[i];
            if(lst != null) {
                for(int num : lst) {
                    res[count++] = num;

                    if(count == k) return res;
                }
            }
        }

        return res;
    }
}
