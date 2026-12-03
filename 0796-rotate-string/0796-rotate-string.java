class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        if(s.equals(goal)) return true;
        int n=s.length();
         
        char []str=new char[2*n-1]; 

        for(int i=0;i<n;i++){
            str[i]=s.charAt(i);
        }
        for(int i=n;i<2*n-1;i++){
            str[i]=s.charAt(i%n);
        }

         for(int i=0;i<n;i++){
            int a=i+n-1;
            for(int j=i;j<i+n;j++){
                if(str[j]!=goal.charAt(j-i)) break;
                if(j==a) return true;
            }
         }
         
        return false;
    }
}