class Solution {
    public int smallestEvenMultiple(int n) {
         int spi = 0;
        if(n%2==0){
            spi = n;
        }
        else{
           spi = n*2; 
        }
        return spi;
    }
}