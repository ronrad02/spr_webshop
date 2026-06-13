package eu.bytebeats.backend.model.customer;

public record CustomerResponse(
    String id,
    String firstName,
    String lastName,
    String email
) {
}
