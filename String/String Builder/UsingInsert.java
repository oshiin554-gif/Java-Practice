public class UsingInsert{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("12345");

        //using insert method to add specific text in the string
        sb.insert(2, "ABC"); 
        sb.insert(0, "XYZ");
        System.out.println(sb);
    }
}