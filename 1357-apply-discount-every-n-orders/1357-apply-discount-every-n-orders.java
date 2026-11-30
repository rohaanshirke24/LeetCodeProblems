class Cashier {
    private final int n;
    private final double discountFactor;
    private final int[] priceById;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100.0 - discount) / 100.0;
        this.priceById = new int[201];
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            this.priceById[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0.0;

        for (int i = 0; i < product.length; i++) {
            total += (double) priceById[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            total *= discountFactor;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */