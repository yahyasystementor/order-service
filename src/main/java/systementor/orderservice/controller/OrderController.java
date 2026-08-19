package systementor.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import systementor.orderservice.model.Order;
import systementor.orderservice.repo.OrderRepository;

@RestController
public class OrderController {

    private final OrderRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/orders/1")
    public String getOrders(){
        Order order = repository.findById(1L).orElseThrow();

        String customer = restTemplate.getForObject("http://customer-service:8080/customers" + order.getCustomerId(), String.class);

        return "Order" + order.getId() + "belongs to " + customer;
    }



}
