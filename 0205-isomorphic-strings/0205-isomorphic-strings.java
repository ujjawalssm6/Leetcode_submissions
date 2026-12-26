class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
       
        for(int i=0;i<s.length();i++)
        { 
            int a=0;
            int b=0;
            for(int j=i+1;j<s.length();j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    a++;
                }
                 if(t.charAt(i)==t.charAt(j))
                {
                    b++;
                }
                if(a!=b)
                {
                    return false;
                }
                
            }

        }
        return true;
    }
}