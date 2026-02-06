package oOOO0O0O.o0o00ooO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00ooO.SJowARcXwM  reason: case insensitive filesystem */
public final class C6195SJowARcXwM extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C6195SJowARcXwM DEFAULT_INSTANCE;
    public static final int HOURS_FIELD_NUMBER = 1;
    public static final int MINUTES_FIELD_NUMBER = 2;
    public static final int NANOS_FIELD_NUMBER = 4;
    private static volatile o00000O PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 3;
    private int hours_;
    private int minutes_;
    private int nanos_;
    private int seconds_;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0o00ooO.SJowARcXwM, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C6195SJowARcXwM.class, oooOooO);
    }

    public static C6195SJowARcXwM Wja3o2vx62() {
        return DEFAULT_INSTANCE;
    }

    public static C6197cWbN6pumKk eyd3OXAZgV(C6195SJowARcXwM sJowARcXwM) {
        return (C6197cWbN6pumKk) DEFAULT_INSTANCE.createBuilder(sJowARcXwM);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C6194R7N8DF4OVS.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"hours_", "minutes_", "seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C6195SJowARcXwM.class) {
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
