package eu.bytebeats.backend.model.order;

import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        String id,
        String customerId,
        LocalDateTime orderTime,
        OrderStatus status,
        List<OrderPositionResponse> orderPositions
) {
}
