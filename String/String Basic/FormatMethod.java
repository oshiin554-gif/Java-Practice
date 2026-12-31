public class FormatMethod{
    public static void main(String[] args) {
        String name = "Oshin";
        int age =  21;

        // using format method to adding the value in the string directly 
        //for adding variable value we need to put , and then variable name 
        System.out.println(String.format("My name is %s and age is %d ", name, age));
    }
}