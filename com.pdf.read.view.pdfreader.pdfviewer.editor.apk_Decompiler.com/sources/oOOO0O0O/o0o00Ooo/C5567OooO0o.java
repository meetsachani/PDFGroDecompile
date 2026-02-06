package oOOO0O0O.o0o00oOO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oOO.OooO0o  reason: case insensitive filesystem */
public final class C5567OooO0o extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C5567OooO0o DEFAULT_INSTANCE;
    public static final int EXPIRATION_EPOCH_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    public static final int MESSAGES_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private long expirationEpochTimestampMillis_;
    private C6147OoooOOo messages_ = C5705OooOooO.emptyProtobufList();

    static {
        C5567OooO0o oooO0o = new C5567OooO0o();
        DEFAULT_INSTANCE = oooO0o;
        C5705OooOooO.registerDefaultInstance(C5567OooO0o.class, oooO0o);
    }

    public static C5568OooO0o0 R7N8DF4OVS() {
        return (C5568OooO0o0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C5567OooO0o oooO0o, long j) {
        oooO0o.expirationEpochTimestampMillis_ = j;
    }

    public static C5567OooO0o eyd3OXAZgV() {
        return DEFAULT_INSTANCE;
    }

    public static o00000O parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final C6147OoooOOo BsUTWEAMAI() {
        return this.messages_;
    }

    public final long DxDJysLV5r() {
        return this.expirationEpochTimestampMillis_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5566OooO0Oo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5567OooO0o();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"messages_", C5556R7N8DF4OVS.class, "expirationEpochTimestampMillis_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5567OooO0o.class) {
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
