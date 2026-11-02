public class PRSalary {
    public static int CalculateSalary(int Salary, int bonus){
          
      int TotalSalary = Salary + bonus;
               return TotalSalary;
   }
   public static void main(String args[]){
      int s = 50000;
      int b = 10000;
      CalculateSalary(s, b);
      System.out.println(CalculateSalary(s, b));

   }
}
