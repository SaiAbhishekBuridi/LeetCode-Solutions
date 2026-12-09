class Solution {
    public boolean isPalindrome(int x) {
        int reverse = 0;

        // Check for negative values and number ending with zero
        if(x<0 || (x%10==0 && x!=0)){
            return false;
        }

        // Reverse half
        while(x>reverse){
            reverse = reverse*10 + x%10;
            x/=10; 
        }

        // check same in case of even and od digits respectively
        return x==reverse || x==reverse/10;
    }
}