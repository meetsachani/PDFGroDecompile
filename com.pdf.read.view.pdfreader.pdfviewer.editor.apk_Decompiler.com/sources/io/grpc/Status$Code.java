package io.grpc;

import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public enum Status$Code {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);
    
    private final int value;
    private final byte[] valueAscii;

    private Status$Code(int i) {
        this.value = i;
        this.valueAscii = Integer.toString(i).getBytes(C5391OyIbF7L6XB.HISPj7KHQ7);
    }

    /* access modifiers changed from: private */
    public byte[] valueAscii() {
        return this.valueAscii;
    }

    public C7622o0000oO toStatus() {
        return (C7622o0000oO) C7622o0000oO.STATUS_LIST.get(this.value);
    }

    public int value() {
        return this.value;
    }
}
