import java.lang.Math;
import java.util.Scanner;

public class Trinnskatt {
    void main() {
        IO.println("TRINNSKATTKALKULATOR");
        Scanner input = new Scanner(System.in);
        IO.print("Skriv inn bruttolønn: ");
        double lønn = input.nextInt();
        double skatt = lønn;

        if (lønn < 318300) {
            lønn = skatt - lønn * 0.983;

            IO.print("Skatten du må betale er: " + lønn + "kr");

        } else if (lønn < 725050) {
            lønn = skatt - lønn * 0.960;
            IO.print("Skatten du må betale er: " + lønn + "kr");

        } else if (lønn < 980100) {
            lønn = skatt - lønn * 0.863;
            IO.print("Skatten du må betale er: " + lønn + "kr");

        } else if (lønn < 1467200) {
            lønn = skatt - lønn * 0.832;
            IO.print("Skatten du må betale er: " + lønn + "kr");

        } else {
            lønn = skatt - lønn * 0.822;
            IO.print("Skatten du må betale er: " + lønn + "kr");
        }

    }
}
