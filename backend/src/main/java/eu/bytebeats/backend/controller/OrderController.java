package eu.bytebeats.backend.controller;

import eu.bytebeats.backend.model.order.OrderCreateRequest;
import eu.bytebeats.backend.model.order.OrderPositionCreateRequest;
import eu.bytebeats.backend.model.order.OrderPositionResponse;
import eu.bytebeats.backend.model.order.OrderResponse;
import eu.bytebeats.backend.service.OrderService;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public OrderResponse createOrder(@RequestBody OrderCreateRequest orderCreateRequest) throws Exception {
        return orderService.createOrder(orderCreateRequest);
    }

    @PostMapping("/orders/{id}/positions")
    public void createOrderPosition(
            @RequestBody OrderPositionCreateRequest orderPositionCreateRequest, @PathVariable(name = "id") String orderId) throws Exception {
        OrderPositionResponse orderPosition = orderService.createNewPositionForOrder(orderId, orderPositionCreateRequest);



    }

}
