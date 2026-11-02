public class evenCB {
    public static void main(String[]args){
        int i ;
        for(i= 0 ; i <= 20; i++){
           
            if(i % 2 == 0){
                continue;
            }
            if( i == 15){
                break;
            }
           System.out.println(i);
        } 
        

    } 
}
