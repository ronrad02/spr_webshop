package eu.bytebeats.backend.model.order;

public record OrderPositionCreateRequest(
        String productId,
        int quantity
) {

}
