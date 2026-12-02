class Solution {
    public int reverse(int x) {
        Stack<Integer>st=new Stack<>();
        Stack<Integer>stc=new Stack<>();
        int n=x;
        int m=0;
        while(n!=0){
            int a=n%10;
            if (m > Integer.MAX_VALUE / 10 ||
                (m == Integer.MAX_VALUE / 10 && a > 7)) {
                return 0;
            }

            if (m < Integer.MIN_VALUE / 10 ||
                (m == Integer.MIN_VALUE / 10 && a < -8)) {
                return 0;
            }
            m*=10;
            m+=a; 
            n/=10;
        }
        return m;
    }
}