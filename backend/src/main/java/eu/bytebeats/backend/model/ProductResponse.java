package eu.bytebeats.backend.model;

import java.util.List;

public record ProductResponse(
        String id,
        String name,
        String description,
        int priceInCent,
        List<String> tags) {

}
