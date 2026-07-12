package hr.abysalto.hiring.api.junior.manager;

import hr.abysalto.hiring.api.junior.model.Order;
import hr.abysalto.hiring.api.junior.repository.OrderRepository;
import hr.abysalto.hiring.api.junior.model.OrderStatus;
import hr.abysalto.hiring.api.junior.model.OrderItem;


import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderManagerImpl implements OrderManager{
    private Order orderRepository;

    public Order createOrder(Order order){
        return null;
    }

    @Override
    public List<Order> getOrders(Sort sort) {
        return null;
    }

    @Override
    public Order getOrderByID(int orderID) {
        return null;
    }

    @Override
    public Order updateStatus(int orderID, OrderStatus status) {
        return null;
    }
}
