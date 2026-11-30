class Cashier {
    Map<Integer,Integer>mp;
    int cnt = 0;
    int dis;
    int N;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        mp = new HashMap<>(); 
        int m = products.length;
        for(int i = 0; i < m; i++){
            mp.put(products[i],prices[i]);
        }
        dis = discount;
        N = n;
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double totalBill = 0;
        for(int i = 0; i < product.length; i++){
            totalBill += (double) mp.get(product[i]) * amount[i];

        }
        if(cnt % N == 0){
            totalBill = totalBill * ((100.0 - dis) / 100.0);
        }

        return totalBill;

        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */