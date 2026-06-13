package eu.bytebeats.backend.model.order;

public record OrderPositionResponse(
        String id,
        String productId,
        int quantity
) {
}
