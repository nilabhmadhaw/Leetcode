class Solution {
    public List<Integer> intersection(int[][] nums) {
        int n = nums.length;
        HashSet<Integer> set1 = new HashSet();
        for(int num : nums[0]){
            set1.add(num);
        }
        for(int i=1; i<n; i++){
            HashSet<Integer> set2 = new HashSet();
            for(int num : nums[i]){
                set2.add(num);
            }
            set1.retainAll(set2);
        }
        ArrayList<Integer> result = new ArrayList<>(set1);  
        Collections.sort(result);

        return result; 
        }
}