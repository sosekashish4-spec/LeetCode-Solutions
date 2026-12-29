class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int []answer=new int[n];
        int m=bookings.length;

        for(int []ele:bookings){
            int seats=ele[2];
            for(int i=ele[0];i<=ele[1];i++) answer[i-1]+=seats;
        }
         
        return answer;
    }
}