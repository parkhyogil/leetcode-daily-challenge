class Cashier {
    int n, discount, cNo;
    int[] map;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new int[201];

        for (int i = 0; i < prices.length; i++) {
            map[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        int sum = 0;

        for (int i = 0; i < product.length; i++) {
            sum += amount[i] * map[product[i]];
        }

        cNo++;

        if (cNo == n) {
            cNo = 0;
            return sum * ((100.0 - discount) / 100);
        }
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
