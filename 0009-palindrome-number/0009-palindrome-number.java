class Solution {
    public boolean isPalindrome(int x) {
        int org = x;
        int reversedNum = 0;
        if (x<0 || (x%10==0 && x!=0)){
            return false;
        }
        while(x>0){
            reversedNum = reversedNum*10 + x%10;
            x/=10; 
        }
        return reversedNum == org;
    }
}