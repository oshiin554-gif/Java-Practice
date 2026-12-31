public class CharAtAndSetCharAt{
    public static void main(String[] args) {
        
        //using CahrAt method 
        //creating string builder containing the String
        StringBuilder sb = new StringBuilder("Education");
         Integer count = 0;

         //traverse through the loop 
        for(int i = 0; i<sb.length(); i++){

            //set every char to lowercase so it read both ch pass by user  
            char ch = Character.toLowerCase(sb.charAt(i));

            //cheking the vowels 
            if (ch == 'a'|| ch == 'e' || ch == 'i' || ch =='o' || ch == 'u'){
               count++;
            }
        }
        System.out.println("Total vowels in education is "+count);

        //starting the setcharAt method 
        StringBuilder fruit = new StringBuilder("Banana");

        //traversing through the String 
        for(int i =0; i<fruit.length(); i++){

            //check if the current ch is 'a'
            if(fruit.charAt(i) == 'a'){

                //changing the ch with 'o'
             fruit.setCharAt(i, 'o');
            }
        }
        System.out.println(fruit);
    }
}