class Solution {
    public int countEven(int num) {
        int sum=0;
        int count=0;
        int x=num;
       
            while(x>0){
               sum+=x%10;
                x/=10;
            }
            if(sum%2==0)return num/2;
            else return (num-1)/2;
    }
}