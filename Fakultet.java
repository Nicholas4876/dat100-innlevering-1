import java.lang.Math;
import java.util.Scanner;

public class Fakultet {

    void main() {
        while (true) {
            int fakultet = 1;
            Scanner input = new Scanner(System.in);
            IO.print("Skriv inn et heltall: ");

            int n = input.nextInt();
            int i = 1;

            for (i = 1; i <= n; i++) {
                fakultet = fakultet * i;

            }
            IO.println(n + "! = " + fakultet);

            if (n==0){
                break;
            }
            }
        }

    }

