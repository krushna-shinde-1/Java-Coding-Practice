class Solution {
    public boolean isPerfect(int n) {
        int sum= 0;
       // int original= n;

        if(n <= 0){
            return false;
        }

        for(int i=1; i < n; i++){

            if(n % i== 0){
                sum += i;

            }
        }

        return sum == n;
    }
}