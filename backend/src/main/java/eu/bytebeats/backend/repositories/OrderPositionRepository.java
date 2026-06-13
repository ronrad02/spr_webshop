package eu.bytebeats.backend.repositories;

import eu.bytebeats.backend.model.order.OrderPositionCreateRequest;
import eu.bytebeats.backend.model.order.OrderPositionResponse;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderPositionRepository {

    private final List<OrderPositionResponse> orderPositionList = new ArrayList<>();

    public void save(OrderPositionResponse orderPositionResponse) {
        orderPositionList.add(orderPositionResponse);
    }

}
