package eu.bytebeats.backend.model;

public record CustomerResponse(
    String id,
    String firstName,
    String lastName,
    String email
) {
}
