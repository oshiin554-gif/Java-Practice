import java.util.Scanner;
public class weather {

  public static void main(String[]args){

    Scanner sc = new Scanner(System.in);

    String weather = sc.nextLine();

    if (weather.equals("sunny")){
        System.out.println("It is sunny , wear sunglasses");
        
    }
    else if(weather.equals("raining") )
    {
        System.out.println("It's raining, take an umbrella'");
    }
    else if(weather.equals("snowiny")){
        System.out.println("It's snowing , wear a cote'");
    }
    else
        {
        System.out.println("stay at home");
    }
    sc.close();
  }    
}

    
