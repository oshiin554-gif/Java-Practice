public class TrappingRainwater{
    public static void main(String[] args) {
        int height [] = {4, 2, 0, 6, 3, 2, 5};
          int  n = height.length;
          //max of left_boundary_array  - current_arr
        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for(int i = 1; i<n; i++){
            leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }
         // max of right_boundary_array  - current_arr
         int rightmax[] = new int[n];
         rightmax[n-1] = height[n-1];
         for(int i = n-2; i>=0; i--){
         rightmax[i]= Math.max(height[i], rightmax[i+1]);
         }
         //loop 
         //calculating trappedwater
         int trappedwater =0;
         for(int i=0; i<n; i++){
         //waterlevel calculate = min(maxleft , maxright) 
         int waterlevel = Math.min(leftmax[i], rightmax[i]);
         //trapped rainwater  = waterlevel -height[i]
         trappedwater += waterlevel - height[i];
         }
         System.out.println("The level of trapping rainwater is = " + trappedwater);
        
    }
}