package comparator;

import model.Order;

import java.util.Comparator;

public class OrderDateComparator implements Comparator<Order> {

    @Override
    public int compare(Order a, Order b) {
        int byDate = a.getDate().compareTo(b.getDate());
        if (byDate != 0) {
            return byDate;
        }
        return a.getOrderNumber().compareTo(b.getOrderNumber());
    }
}