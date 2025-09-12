import java.util.ArrayList;
import java.util.Scanner;

public class O2 {
    public static void main(String args[]){

        ArrayList<String> karakter = new ArrayList<>();
        karakter.add("F");
        karakter.add("E");
        karakter.add("D");
        karakter.add("C");
        karakter.add("B");
        karakter.add("A");

        ArrayList<Integer> poengsummer = new ArrayList<>();
        poengsummer.add(39);
        poengsummer.add(49);
        poengsummer.add(59);
        poengsummer.add(79);
        poengsummer.add(89);
        poengsummer.add(100);
        
        Scanner input = new Scanner(System.in);

        boolean kjør;

        int poeng;

        for(int i = 0; i < 10; i++){
            do{

            kjør = false;
            
            System.out.println("Skriv inn poengsum 1-100:");
            poeng = input.nextInt();

            if (poeng < 0 || poeng > 100) {
                kjør = true;
                System.out.println("Ugyldig poengsum, prøv igjen.");
            }
    

            } while(kjør);

            for(int n = 0; n <= poengsummer.size(); n++){
                
                if(poeng <= poengsummer.get(n)){
                    System.out.println(karakter.get(n));
                    break;
                }
            }
        }

        input.close();

    }

    public static void skrivUt(ArrayList<String> liste){

    }

}
