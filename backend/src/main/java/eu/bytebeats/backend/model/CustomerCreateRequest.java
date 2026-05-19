package eu.bytebeats.backend.model;

public record CustomerCreateRequest(
        String firstName,
        String lastName,
        String email
) {
}
