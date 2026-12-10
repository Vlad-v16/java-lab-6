package comparator;

import model.Product;

import java.util.Comparator;

public class ProductPriceComparator implements Comparator<Product> {

    @Override
    public int compare(Product a, Product b) {
        int byPrice = Double.compare(a.getPrice(), b.getPrice());
        if (byPrice != 0) {
            return byPrice;
        }
        return a.getSku().compareTo(b.getSku());
    }
}