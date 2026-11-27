package org.example;

import java.util.Scanner;

public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("=== Taschenrechner ===");

            System.out.print("Erste Zahl: ");
            double zahl1 = scanner.nextDouble();

            System.out.print("Rechenzeichen: ");
            String operator = scanner.next();

            System.out.print("Zweite Zahl: ");
            double zahl2 = scanner.nextDouble();

            if (operator.equals("+")) {

                System.out.println("Ergebnis: " + (zahl1 + zahl2));

            } else if (operator.equals("-")) {

                System.out.println("Ergebnis: " + (zahl1 - zahl2));

            } else if (operator.equals("/")) {

                if (zahl2 == 0) {

                    System.out.println("Durch 0 kann man nicht teilen!");

                } else {

                    System.out.println("Ergebnis: " + (zahl1 / zahl2));

                }

            } else if (operator.equals("*")) {

                System.out.println("Ergebnis: " + (zahl1 * zahl2));

            } else {

                System.out.println("Ungültiger Operator!");

            }

            // Abfrage wiederholen, bis "ja" oder "nein" eingegeben wird
            String weiter;
            while (true) {
                System.out.print("Weitere Rechnung? (ja/nein): ");
                weiter = scanner.next();

                if (weiter.equalsIgnoreCase("ja") || weiter.equalsIgnoreCase("nein")) {
                    break;
                }

                System.out.println("Bitte nur \"ja\" oder \"nein\" eingeben!");
            }

            if (weiter.equalsIgnoreCase("nein")) {
                System.out.println("Taschenrechner beendet. Auf Wiedersehen!");
                break;
            }
        }
    } // ich kann net mehr
}