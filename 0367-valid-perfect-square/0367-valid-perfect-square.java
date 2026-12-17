class Solution {
    public boolean isPerfectSquare(int num) {
        for(long i=0;i<=num;i++){
           // if(num<0){
                //return false;
            //}
            
            if(i*i==num){
            return true;
        }
        }
        
        return false;
        
    }
}