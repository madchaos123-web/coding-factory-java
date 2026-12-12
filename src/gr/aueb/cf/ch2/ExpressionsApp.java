package gr.aueb.cf.ch2;

/**
 * Expressions Demo
 */
public class ExpressionsApp {

    public static void main(String[] args) {

        int wallet = 50;
        int productCost = 10;
        int productCount = 5;
        int totalCost = 0;

        totalCost = productCost * productCount;
        wallet -= totalCost;

        productCount++;
        productCost--;
        wallet += 100;

        System.out.printf("Product count = %d\nProduct cost = %d\n", productCount, productCost);
        System.out.printf("Wallet = %d\n", wallet);


    }
}
