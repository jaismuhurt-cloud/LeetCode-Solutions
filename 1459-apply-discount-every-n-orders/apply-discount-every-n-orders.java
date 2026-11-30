import java.util.HashMap;
import java.util.Map;

class Cashier {
    int a;
    int b;
    int c;
    Map<Integer, Integer> d;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        a = n;
        b = discount;
        c = 0;
        d = new HashMap<>();
        
        for (int e = 0; e < products.length; e++) {
            d.put(products[e], prices[e]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double f = 0;
        
        for (int g = 0; g < product.length; g++) {
            f += d.get(product[g]) * amount[g];
        }
        
        if (c % a == 0) {
            f = f * (100 - b) / 100.0;
        }
        
        return f;
    }
}
