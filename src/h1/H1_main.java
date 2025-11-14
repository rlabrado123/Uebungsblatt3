package h1;

public class H1_main {
	public static void main(String[] args) {

        int zone = 90;       // Beispielwert, kann geändert werden
        double price = 0.0; // Hier wird der Ticketpreis gespeichert

        switch (zone) {
            case 1:
                // Basispreis: 2,00€
                price = 2.00;
                break;

            case 2:
                price = 2.35;
                break;

            case 3:
            case 4:
                price = 2.85;
                break;

            case 5:
                price = 3.55;
                break;

            default:
                // Ab 6 Zonen: pauschal 4,00€
                // zone ist laut Aufgabe immer positiv
                if (zone >= 6) {
                    price = 4.00;
                }
                break;
        }

        // Ausgabe
        System.out.println("Befahrene Zonen: " + zone);
        System.out.println("Ticketpreis: " + price + " €");
    }
}
