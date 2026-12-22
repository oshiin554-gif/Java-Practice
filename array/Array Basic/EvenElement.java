public class EvenElement{
    public static void main(String args[]){
        int [] marks = { 65, 90, 77, 89, 96, 88 };
        for(int i = 0 ; i < marks.length; i++){
            if(marks[i] % 2 == 0){
                System.out.println(marks[i]);
            }
        }
    }
}