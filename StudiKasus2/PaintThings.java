package StudiKasus2;

import java.text.DecimalFormat;

public class PaintThings {
    public static void main(String[] args) {
        final double COVERAGE = 350.0; // luas area yang bisa dicat per 1 galon
        Paint paint = new Paint(COVERAGE);

        Rectangle deck = new Rectangle(20, 35);   // 20 x 35 foot rectangle
        Sphere bigBall = new Sphere(15);          // sphere radius 15
        Cylinder tank = new Cylinder(10, 30);     // cylinder radius 10, height 30

        double deckAmt = paint.amount(deck);
        double ballAmt = paint.amount(bigBall);
        double tankAmt = paint.amount(tank);

        DecimalFormat fmt = new DecimalFormat("0.##");

        System.out.println("\nNumber of gallons of paint needed . . .\n");
        System.out.println("Deck: " + fmt.format(deckAmt));
        System.out.println("Big Ball: " + fmt.format(ballAmt));
        System.out.println("Tank: " + fmt.format(tankAmt));
    }
}