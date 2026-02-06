package io.grpc;

import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;

public class StatusRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    private final boolean fillInStackTrace;
    private final C7622o0000oO status;
    private final o0OO00O trailers;

    public StatusRuntimeException(C7622o0000oO o0000oo) {
        this(o0000oo, (o0OO00O) null);
    }

    public synchronized Throwable fillInStackTrace() {
        return this.fillInStackTrace ? super.fillInStackTrace() : this;
    }

    public final C7622o0000oO getStatus() {
        return this.status;
    }

    public final o0OO00O getTrailers() {
        return this.trailers;
    }

    public StatusRuntimeException(C7622o0000oO o0000oo, o0OO00O o0oo00o) {
        this(o0000oo, o0oo00o, true);
    }

    public StatusRuntimeException(C7622o0000oO o0000oo, o0OO00O o0oo00o, boolean z) {
        super(C7622o0000oO.DxDJysLV5r(o0000oo), o0000oo.cWbN6pumKk());
        this.status = o0000oo;
        this.trailers = o0oo00o;
        this.fillInStackTrace = z;
        fillInStackTrace();
    }
}
