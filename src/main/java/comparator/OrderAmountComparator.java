package comparator;

import model.Order;

import java.util.Comparator;

public class OrderAmountComparator implements Comparator<Order> {

    @Override
    public int compare(Order a, Order b) {
        int byAmount = Double.compare(a.getAmount(), b.getAmount());
        if (byAmount != 0) {
            return byAmount;
        }
        return a.getOrderNumber().compareTo(b.getOrderNumber());
    }
}