class Solution {
    public boolean canAliceWin(int n) {
        if(n<10){
            return false;
        }
        int a=10;
        int c=0;
        while(n>=0){
            n=n-a;
            a--;
            c++;
        }
        if(c%2==0){
            return true;
        }
        return false;
    }
}