package io.ktor.websocket;

public enum FrameParser$State {
    HEADER0,
    LENGTH,
    MASK_KEY,
    BODY
}
