class Solution {
    public boolean isPalindrome(int x) {
        int temp = x;
        int rev=0;
        if(x<0){
            return false;
        }
        while(temp!=0){
            int y=temp%10;
            rev=rev*10+y;
            temp=temp/10;  
        }
        // if(rev==x){
        //     return true;
        // }
        return rev==x;
    }
}