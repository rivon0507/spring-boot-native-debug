package io.github.rivon0507.springbootnativedebug;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootNativeDebugApplication {

    private final OrderRepository orderRepository;

    public SpringBootNativeDebugApplication(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    static void main(String[] args) {
        SpringApplication.run(SpringBootNativeDebugApplication.class, args);
    }

    @GetMapping("/hello")
    public String hello() {
        Order order = new Order();
        order.setItem("item");
        orderRepository.save(order);
        return "Hello World!" + order;
    }
}

