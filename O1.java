import java.util.Scanner;
import java.util.ArrayList;

public class O1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int inntekt;
        double trinnskatt;
        boolean kjørPåNytt;

        ArrayList<Double> skattesatser = new ArrayList<>();
        skattesatser.add(0.017);
        skattesatser.add(0.04);
        skattesatser.add(0.137);
        skattesatser.add(0.167);
        skattesatser.add(0.177);

        ArrayList<Integer> inntektsgrenser = new ArrayList<>();
        inntektsgrenser.add(217400);
        inntektsgrenser.add(306050);
        inntektsgrenser.add(697150);
        inntektsgrenser.add(942400);
        inntektsgrenser.add(1410750);

        do {
            kjørPåNytt = false;

            System.out.print("Hva er årsinntekten din? ");
            inntekt = input.nextInt();

            trinnskatt = 0;

            if (inntekt < 0) {
                System.out.println("Ugyldig inntekt, prøv igjen.");
                kjørPåNytt = true;
            }

            else{

            for(int i = skattesatser.size()-1; i > 0; i--){

                if(inntekt >= inntektsgrenser.get(i)){
                    trinnskatt = skattesatser.get(i);
                    break;
                }

                else{
                    continue;
                }

            }
        }
    } while (kjørPåNytt);

        input.close();

        double dinSkatt = inntekt * trinnskatt;
        System.out.printf("Du må betale: %,.2f kr i trinnskatt.", dinSkatt, trinnskatt);
    }
}

