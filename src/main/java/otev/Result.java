package otev;

public class Result {


    public static double calculateDiscount(double amount) {

        if(amount > 20000)
            return amount * 0.20;

        else if(amount > 10000)
            return amount * 0.10;

        else
            return amount * 0.05;
    }

    public static void main(String[] args) {

        double amount = 25000;
        double discount = calculateDiscount(amount);

        System.out.println("Discount : " + discount);
    }
}