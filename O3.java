import java.util.Scanner;

public class O3 {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in);
        System.out.println("Skriv inn et tall:");
        int tall = input.nextInt();
        int start_tall = 1;

        for(int i = 1; i <= tall; i++){
            start_tall = start_tall * i;
            System.out.println(start_tall);
        }
    
        input.close();

    }

    
}
