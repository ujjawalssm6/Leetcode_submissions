class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        String s="";
        
        for(int i=0;i<strs[0].length();i++)
        {
            int count=0;
            for(int j=0;j<strs.length;j++)
            {
                if(i>= strs[j].length() || strs[0].charAt(i)!=strs[j].charAt(i))
                {
                    return s;
                    
                } 
                count++;
                    
            }
            if(count==strs.length)
            {
                s=s+strs[0].charAt(i);
            }
            
        }
        return s;
    }
}