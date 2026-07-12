package hr.abysalto.hiring.api.junior.manager;

import hr.abysalto.hiring.api.junior.model.Order;
import hr.abysalto.hiring.api.junior.model.OrderStatus;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface OrderManager {
    Order createOrder(Order order);
    List<Order> getOrders(Sort sort);
    Order getOrderByID(int orderID);
    Order updateStatus(int orderID, OrderStatus status);
}
