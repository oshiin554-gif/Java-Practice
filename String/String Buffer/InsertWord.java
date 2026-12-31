public class InsertWord{
    public static void main(String[] args) {
       //creating StringBuffer for inserting word  
        StringBuffer sentence = new StringBuffer("I Love Programming");

        //add java at index 6
        sentence.insert(6, " Java ");

        //printing final output
        System.out.println(sentence);
    }
}