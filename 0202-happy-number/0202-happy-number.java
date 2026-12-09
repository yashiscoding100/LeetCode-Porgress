import java.util.HashSet;
class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while(n!=1){
            if(set.contains(n)){
                return false;
            }
            else{
                set.add(n);
            }
        
    
        int m = 0;
        int s = 0;
        while(n>0){
        s = n % 10;
        m =  m + s*s;
        n = n/10;
        }
        n = m;
    }
    return true;
     
    
    
     
    
  }
 
  
  

}
