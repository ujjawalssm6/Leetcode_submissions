class Solution {
    public String largestOddNumber(String num) {
        String m=num;
        for(int i=0;i<num.length();i++)
        {
            if(m.charAt(m.length()-1) % 2!=0){
               return m;
            }
            else
            {
                
               m=m.substring(0,m.length()-1);
            }
        }
        return "";
    }
}