package eu.bytebeats.backend.exceptions;

public record ErrorInfo(
        String error,
        String path
) { }
