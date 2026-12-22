public class TrappedAcid{
    public static void main(String[] args) {
        int acid[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int n = acid.length;
        // calculate left max boundary (leftmax = Math.max(n[i] , left[i-1]))
         int leftmax[] =new int[n];
         leftmax[0] = acid[0];
         for(int i = 1; i<n; i++){
            leftmax[i] = Math.max(acid[i], leftmax[i-1]); 
         } 
                //calculate right max boundary (rightmax = Math.max(n[i] , right[i+1]))

          int rightmax [] = new int[n];
          rightmax[n-1] = acid[n-1];
          for(int i = n-2; i>0; i--){
            rightmax[i] = Math.max(acid[i], rightmax[i+1]);
          }
         // for loop
         int trappedacid = 0;
         //acidlevel = Math.min( leftmax[i] , right[i])
          for(int i = 0; i<n; i++){
            int acidlevel = Math.min(leftmax[i], rightmax[i]);
               //trappedacid += acilevel +  n[i]
               trappedacid += acidlevel - acid[i];
          }
          System.out.println(trappedacid);
      
    }
}