package com.moloco.sdk;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class OooO00o extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final OooO00o DEFAULT_INSTANCE;
    public static final int ES_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    private ByteString es_;
    private ByteString payload_;

    static {
        OooO00o oooO00o = new OooO00o();
        DEFAULT_INSTANCE = oooO00o;
        C5705OooOooO.registerDefaultInstance(OooO00o.class, oooO00o);
    }

    public OooO00o() {
        ByteString byteString = ByteString.EMPTY;
        this.es_ = byteString;
        this.payload_ = byteString;
    }

    public static OyIbF7L6XB DxDJysLV5r() {
        return (OyIbF7L6XB) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(OooO00o oooO00o, ByteString byteString) {
        oooO00o.getClass();
        byteString.getClass();
        oooO00o.es_ = byteString;
    }

    public static void Wja3o2vx62(OooO00o oooO00o, ByteString byteString) {
        oooO00o.getClass();
        byteString.getClass();
        oooO00o.payload_ = byteString;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new OooO00o();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\n", new Object[]{"es_", "payload_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (OooO00o.class) {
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
}
