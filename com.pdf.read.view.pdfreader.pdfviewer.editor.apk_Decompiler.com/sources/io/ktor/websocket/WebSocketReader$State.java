package io.ktor.websocket;

enum WebSocketReader$State {
    HEADER,
    BODY,
    CLOSED
}
