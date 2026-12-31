 public class StringBuilding{
    public static void main(String[] args) {

      //creting variable for stringbuilding
         StringBuilder sb  = new StringBuilder ("");

         //starting loop for traversing through alphabet
          for( char ch ='a'; ch<='z'; ch++){

            //adding every word into variable
            sb.append(ch);
          }

          //printing the final output
          System.out.println(sb.length());
          System.out.println(sb);
    }
 }