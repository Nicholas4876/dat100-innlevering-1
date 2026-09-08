import java.util.Scanner;

public class Karakterskala {

    void main() {

        IO.println("KARAKTERSKALA");

        Scanner input = new Scanner(System.in);

        int student = 1;

        for (int i = 0; i < 10; i++) {
            IO.println("Skriv in poengsummen til student "+ student +":");

            int poeng = input.nextInt();

            if (poeng < 0 || poeng > 100) {
                IO.println("Ugydig poengsum");
                student--;

            } else if (poeng >= 0 && poeng <= 39) {
                IO.println("Student "+student+" sin karakter er F ");

            } else if (poeng <= 49) {
                IO.println("Student " + student +" sin karakter er E");

            } else if (poeng <= 59) {
                IO.println("Student " + student +" sin karakter er D");

            } else if (poeng <= 79) {
                IO.println("Student " + student +" sin karakter er C");

            } else if (poeng <= 89) {
                IO.println("Student " + student +" sin karakter er B");

            } else if (poeng <= 100) {
                IO.println("Student " + student +" sin karakter er A");

            }
            student++;

        }
    }
}
