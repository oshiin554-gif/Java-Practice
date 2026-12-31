public class FindLargest{
    public static void main(String[] args) {
        
        //declaring the string array
        String fruits[] = {"apple", "mango", "banana"};

        //creating variable name largest  for comparing largest value
        String largest = fruits[0];

        //traverse through every string array
        for(int i = 1; i<fruits.length; i++){

            //comparing array string for finding largest string 
            if(largest.compareTo(fruits[i]) < 0){
                 largest = fruits[i];
            }
           
        } 
        //printing final output
        System.out.println(largest);
    }
}