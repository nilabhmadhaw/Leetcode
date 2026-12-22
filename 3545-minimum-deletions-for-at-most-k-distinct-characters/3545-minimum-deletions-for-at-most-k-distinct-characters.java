class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        int countUnique = 0;
        for(int count: freq){
            if(count> 0){
                countUnique++;
            }
        }
        if(countUnique<=k){
            return 0;
        }
        Arrays.sort(freq);
        int deletions = 0;
        for(int i= 26-countUnique; i< 26-k;i++){
            deletions += freq[i];
        }
        return deletions;
    }
}