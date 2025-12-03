package h1;

public class H1_main {
    public static void main(String[] args) {
        Zahl zahl = new Zahl();
        zahl.setEven();
        zahl.setSmall();
        zahl.setPositive();

        System.out.println("Zahl: " + zahl.num);
        System.out.println("Even: " + zahl.even);
        System.out.println("Small: " + zahl.small);
        System.out.println("Positive: " + zahl.positive);
    }

}
