package eu.bytebeats.backend.repositories;

import eu.bytebeats.backend.model.order.OrderCreateRequest;
import eu.bytebeats.backend.model.order.OrderResponse;
import eu.bytebeats.backend.model.order.OrderStatus;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class OrderRepository {

    private final List<OrderResponse> orderList = new ArrayList<>();

    public OrderResponse save(OrderCreateRequest orderCreateRequest) {
        OrderResponse order = new OrderResponse(
                UUID.randomUUID().toString(),
                orderCreateRequest.customerId(),
                LocalDateTime.now(),
                OrderStatus.NEW,
                List.of()
        );
        orderList.add(order);
        return order;
    }

    public Optional<OrderResponse> findById(String id) {
        return orderList.stream().filter(o -> o.id().equals(id)).findFirst();
    }


}
