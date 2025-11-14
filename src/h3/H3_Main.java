package h3;

public class H3_Main {
	 public static void main(String[] args) {

	        // float-Variablen
	        float celsiusFloat = 14.2f;     // Beispielwert
	        float fahrenheitFloat;

	        // double-Variablen
	        double celsiusDouble = 14.2;    // Beispielwert
	        double fahrenheitDouble;

	        // Konvertierung: Celsius * 9/5 + 32
	        fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;
	        fahrenheitDouble = celsiusDouble * 9d / 5d + 32d;

	        // Ausgabe
	        System.out.println("=== FLOAT-Berechnung ===");
	        System.out.println("Celsius (float):     " + celsiusFloat);
	        System.out.println("Fahrenheit (float):  " + fahrenheitFloat);

	        System.out.println("\n=== DOUBLE-Berechnung ===");
	        System.out.println("Celsius (double):    " + celsiusDouble);
	        System.out.println("Fahrenheit (double): " + fahrenheitDouble);
	    }
}
