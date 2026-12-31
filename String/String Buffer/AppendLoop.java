 public class AppendLoop{
    public static void main(String[] args) {

        //declaring String Buffer
        StringBuffer num = new StringBuffer();

        //starting loop for traverse from 1 to 10  
        for(int i = 1; i<= 10; i++){

            //add every number into variable  using append
            num.append(i);
        }
        System.out.println(num);
    }
}