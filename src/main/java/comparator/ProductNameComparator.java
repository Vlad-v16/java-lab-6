package comparator;

import model.Product;

import java.util.Comparator;

public class ProductNameComparator implements Comparator<Product> {

    @Override
    public int compare(Product a, Product b) {
        int byName = a.getName().compareToIgnoreCase(b.getName());
        if (byName != 0) {
            return byName;
        }
        return a.getSku().compareTo(b.getSku());
    }
}