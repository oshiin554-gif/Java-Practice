 public class  Creating2DArray{
   public static void main(String[] args) {
     int arr[][] ={ { 10,20,30},
                  {40, 50, 60} 
                  };
                  
     //print arr row and column
     System.out.println(arr[0][2]);
     System.out.println(arr[1][1]);

     // updating an element
      arr[0][1] = 22;
      System.out.println(arr[0][1]);
   }
}
