  public class  NoelementLength{
   public static void main(String[] args) {
     int arr[][] = {
        {10, 20, 30, 40},
        {50, 60, 70, 80},
        {90, 100, 110, 120}
     };
     
     // counting num rows
      int rows = arr.length;

      // counting num of column in array
      int column = arr[0].length;

      //counting totalelement applying formula 
      int totalelement = rows * column; 
      
      System.out.println("Number of rows in array =  " + rows);
      System.out.println( " Number of column in array = " + column);
      System.out.println( "total elements  in array = " + totalelement);
   }
 }