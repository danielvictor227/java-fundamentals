package fundamentals.printf;


public class precision {
    public static void main(String[] args) {
                double price1 = 9000.99;
                double price2 = 100000.15;
                double price3 = -54000.01;

                System.out.printf("%,.1f\n", price1);
                System.out.printf("%,.1f\n", price2);
                System.out.printf("%,.1f\n", price3);
    }
}
