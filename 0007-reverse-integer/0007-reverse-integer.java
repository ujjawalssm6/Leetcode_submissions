
class Solution {
    public int reverse(int num) {
        
        int temp;
        int num2=0;
        

        while(num!=0){
            temp = num %10;
           
            if(num2>Integer.MAX_VALUE/10 )
            {
              return 0;   
            }
            if(num2==Integer.MAX_VALUE/10 && temp>7 )
            {
              return 0;   
            }
             if(num2<Integer.MIN_VALUE/10 )
            {
              return 0;   
            }
             if(num2==Integer.MIN_VALUE/10 && temp<-8 )
            {
              return 0;   
            }
            num2 = num2*10 + temp;
            num = num/10;
         }

        
        return num2;

    }
}