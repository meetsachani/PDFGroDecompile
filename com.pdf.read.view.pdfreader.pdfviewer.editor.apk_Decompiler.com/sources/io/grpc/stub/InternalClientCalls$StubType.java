package io.grpc.stub;

public enum InternalClientCalls$StubType {
    BLOCKING(ClientCalls$StubType.BLOCKING),
    ASYNC(ClientCalls$StubType.ASYNC),
    FUTURE(ClientCalls$StubType.FUTURE);
    
    /* access modifiers changed from: private */
    public final ClientCalls$StubType internalType;

    private InternalClientCalls$StubType(ClientCalls$StubType clientCalls$StubType) {
        this.internalType = clientCalls$StubType;
    }

    public static InternalClientCalls$StubType of(ClientCalls$StubType clientCalls$StubType) {
        for (InternalClientCalls$StubType internalClientCalls$StubType : values()) {
            if (internalClientCalls$StubType.internalType == clientCalls$StubType) {
                return internalClientCalls$StubType;
            }
        }
        throw new AssertionError("Unknown StubType: " + clientCalls$StubType.name());
    }
}
