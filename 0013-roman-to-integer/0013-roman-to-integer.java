class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> roman = new HashMap<>();
        roman.put('I',1);
        roman.put('V',5);
        roman.put('X',10);
        roman.put('L',50);
        roman.put('C',100);
        roman.put('D',500);
        roman.put('M',1000);
        int n =  s.length();
        int number = 0;
        for(int i=0;i<n-1;i++){
            int curr = roman.get(s.charAt(i));
            int next = roman.get(s.charAt(i+1));
            if(curr >= next){
                number += curr;
            }
            else if(curr<next){
                number -= curr;
            }
            else{
                number+=curr;
            }
        }
        number+=roman.get(s.charAt(n-1));
        return number;
    }
}