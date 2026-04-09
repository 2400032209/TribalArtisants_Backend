package com.klu.controller;

import com.klu.entity.CartItem;
import com.klu.entity.OrderItem;
import com.klu.entity.Orders;
import com.klu.entity.User;
import com.klu.repository.CartRepository;
import com.klu.repository.OrdersItemRepository;
import com.klu.repository.OrdersRepository;
import com.klu.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrdersRepository ordersRepository;
    private final OrdersItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderController(OrdersRepository ordersRepository,
                           OrdersItemRepository orderItemRepository,
                           CartRepository cartRepository,
                           UserRepository userRepository) {
        this.ordersRepository = ordersRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/customer/{customerId}")
    public List<Orders> getCustomerOrders(@PathVariable Long customerId) {
        return ordersRepository.findByCustomerId(customerId);
    }

    @PostMapping("/checkout/{customerId}")
    public Orders checkout(@PathVariable Long customerId, @RequestBody Orders orderRequest) {
        User customer = userRepository.findById(customerId).orElseThrow();
        List<CartItem> cartItems = cartRepository.findByCustomer_Id(customerId);

        Orders order = new Orders();
        order.setCustomer(customer);
        order.setFullName(orderRequest.getFullName());
        order.setAddress(orderRequest.getAddress());
        order.setCity(orderRequest.getCity());
        order.setState(orderRequest.getState());
        order.setPincode(orderRequest.getPincode());
        order.setPhone(orderRequest.getPhone());
        order.setEmail(orderRequest.getEmail());
        order.setSubtotal(orderRequest.getSubtotal());
        order.setTax(orderRequest.getTax());
        order.setTotal(orderRequest.getTotal());
        order.setStatus("PLACED");

        Orders savedOrder = ordersRepository.save(order);

        for (CartItem item : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setProduct(item.getProduct());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getProduct().getPrice());
            orderItemRepository.save(orderItem);
        }

        cartRepository.deleteAll(cartItems);
        return savedOrder;
    }
}