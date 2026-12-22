class Solution {
    public boolean isPalindrome(int x) {
        int num=x;
        int count=0; 
        int temp=0;
        
        if(x<0)
        {
            return false;
        }
        
        while(num>0){
            num=num/10;
            count++;
         }

       
        for(int i =1 ;i<=count/2;i++)
        {
            temp=temp*10+(x%10);
            x=x/10;

        }
        if(count%2!=0)
        {
            x=x/10;
        }
        if(temp==x)
        {
            return true;
        }
        return false;
    }
}