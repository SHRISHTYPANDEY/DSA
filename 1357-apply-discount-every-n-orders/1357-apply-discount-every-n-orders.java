import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap = new HashMap<>();
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) amount[i] * priceMap.get(product[i]);
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}