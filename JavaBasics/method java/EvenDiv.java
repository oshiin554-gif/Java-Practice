public class EvenDiv {
    static void CheckEvenDiv(){
        for (int i = 1; i <= 20 ; i++){
               if((i % 2  == 0 ) && (i % 3 != 0 ) ){
                   System.out.println("Divisible by  2 & not by  3 : " + i  );
               }
                
             
            }
        }
        public static void main(String[]args){
            CheckEvenDiv();
    }
    


}

