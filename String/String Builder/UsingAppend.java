public class UsingAppend{
    public static void main(String[] args) {

        //creating the String Builder 
        StringBuilder sentence = new StringBuilder("java ");

        //using append method in string builder for adding more words
        sentence.append("is");
        sentence.append(" Programming language");

        System.out.println(sentence);
    }
}