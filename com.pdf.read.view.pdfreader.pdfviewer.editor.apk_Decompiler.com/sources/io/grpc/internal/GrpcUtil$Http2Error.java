package io.grpc.internal;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public enum GrpcUtil$Http2Error {
    NO_ERROR(0, r1),
    PROTOCOL_ERROR(1, r3),
    INTERNAL_ERROR(2, r3),
    FLOW_CONTROL_ERROR(3, r3),
    SETTINGS_TIMEOUT(4, r3),
    STREAM_CLOSED(5, r3),
    FRAME_SIZE_ERROR(6, r3),
    REFUSED_STREAM(7, r1),
    CANCEL(8, C7622o0000oO.Wja3o2vx62),
    COMPRESSION_ERROR(9, r3),
    CONNECT_ERROR(10, r3),
    ENHANCE_YOUR_CALM(11, C7622o0000oO.cWbN6pumKk.OooO0OO("Bandwidth exhausted")),
    INADEQUATE_SECURITY(12, C7622o0000oO.BsUTWEAMAI.OooO0OO("Permission denied as protocol is not secure enough to call")),
    HTTP_1_1_REQUIRED(13, C7622o0000oO.eyd3OXAZgV);
    
    private static final GrpcUtil$Http2Error[] codeMap = null;
    private final int code;
    private final C7622o0000oO status;

    static {
        codeMap = buildHttp2CodeMap();
    }

    private GrpcUtil$Http2Error(int i, C7622o0000oO o0000oo) {
        this.code = i;
        String str = "HTTP/2 error code: " + name();
        if (o0000oo.OyIbF7L6XB() != null) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " (");
            OooOO0o.append(o0000oo.OyIbF7L6XB());
            OooOO0o.append(")");
            str = OooOO0o.toString();
        }
        this.status = o0000oo.OooO0OO(str);
    }

    private static GrpcUtil$Http2Error[] buildHttp2CodeMap() {
        GrpcUtil$Http2Error[] values = values();
        GrpcUtil$Http2Error[] grpcUtil$Http2ErrorArr = new GrpcUtil$Http2Error[(((int) values[values.length - 1].code()) + 1)];
        for (GrpcUtil$Http2Error grpcUtil$Http2Error : values) {
            grpcUtil$Http2ErrorArr[(int) grpcUtil$Http2Error.code()] = grpcUtil$Http2Error;
        }
        return grpcUtil$Http2ErrorArr;
    }

    public static GrpcUtil$Http2Error forCode(long j) {
        GrpcUtil$Http2Error[] grpcUtil$Http2ErrorArr = codeMap;
        if (j >= ((long) grpcUtil$Http2ErrorArr.length) || j < 0) {
            return null;
        }
        return grpcUtil$Http2ErrorArr[(int) j];
    }

    public static C7622o0000oO statusForCode(long j) {
        GrpcUtil$Http2Error forCode = forCode(j);
        if (forCode != null) {
            return forCode.status();
        }
        C7622o0000oO BsUTWEAMAI = C7622o0000oO.BsUTWEAMAI(INTERNAL_ERROR.status().SJowARcXwM().value());
        return BsUTWEAMAI.OooO0OO("Unrecognized HTTP/2 error code: " + j);
    }

    public long code() {
        return (long) this.code;
    }

    public C7622o0000oO status() {
        return this.status;
    }
}
