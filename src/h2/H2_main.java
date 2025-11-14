package h2;

public class H2_main {
	public static void main(String[] args) {

        // Variablen deklarieren
        boolean x, y;
        boolean a, b, c;
        int input = 0;   // Beispielwert – kann geändert werden

        // x nur dann true, wenn input 10 oder 11 ist
        if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }

        // y nur dann true, wenn input 11 oder 1 ist
        if (input == 11 || input == 1) {
            y = true;
        } else {
            y = false;
        }

        // Eigenschaften:
        boolean E1 = x;          // x ist wahr
        boolean E2 = y;          // y ist wahr
        boolean E3 = (x != y);   // unterschiedlich

        // a ist true, wenn E1 UND E2 erfüllt sind
        a = (E1 && E2);

        // b ist true, wenn E1 ODER E3 erfüllt ist
        b = (E1 || E3);

        // c gemäß Wahrheitstabelle:
        // x y c
        // t t f
        // t f t
        // f t f
        // f f t
        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else { // !x && !y
            c = true;
        }

        // Ausgabe
        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
