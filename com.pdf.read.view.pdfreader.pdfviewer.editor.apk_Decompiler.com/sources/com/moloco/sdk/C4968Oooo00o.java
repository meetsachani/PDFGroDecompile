package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.Oooo00o  reason: case insensitive filesystem */
public final class C4968Oooo00o extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4968Oooo00o DEFAULT_INSTANCE;
    public static final int MIN_STREAMING_PLAYABLE_DURATION_ON_TIMEOUT_SECS_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER = null;
    public static final int STREAMING_CHUNK_SIZE_KILOBYTES_FIELD_NUMBER = 1;
    private int bitField0_;
    private double minStreamingPlayableDurationOnTimeoutSecs_;
    private long streamingChunkSizeKilobytes_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.Oooo00o, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C4968Oooo00o.class, oooOooO);
    }

    public static C4968Oooo00o Wja3o2vx62() {
        return DEFAULT_INSTANCE;
    }

    public final long DxDJysLV5r() {
        return this.streamingChunkSizeKilobytes_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (Oooo000.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new R7N8DF4OVS(5);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002က\u0001", new Object[]{"bitField0_", "streamingChunkSizeKilobytes_", "minStreamingPlayableDurationOnTimeoutSecs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4968Oooo00o.class) {
                        try {
                            o00000o = PARSER;
                            if (o00000o == null) {
                                o00000o = new C6136Oooo0OO(DEFAULT_INSTANCE);
                                PARSER = o00000o;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return o00000o;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final double eyd3OXAZgV() {
        return this.minStreamingPlayableDurationOnTimeoutSecs_;
    }
}
