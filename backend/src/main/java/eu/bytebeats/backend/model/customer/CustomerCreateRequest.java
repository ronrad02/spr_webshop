package eu.bytebeats.backend.model.customer;

public record CustomerCreateRequest(
        String firstName,
        String lastName,
        String email
) {
}
