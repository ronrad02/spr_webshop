package eu.bytebeats.backend.model;

import java.util.List;

public record ProductCreateRequest(
        String name,
        String description,
        int priceInCent,
        List<String> tags
) { }
