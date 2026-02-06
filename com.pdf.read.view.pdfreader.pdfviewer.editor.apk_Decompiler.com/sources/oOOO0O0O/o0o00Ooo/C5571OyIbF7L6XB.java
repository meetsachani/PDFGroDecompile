package oOOO0O0O.o0o00oOO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5571OyIbF7L6XB extends C5705OooOooO implements o000OOo {
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int APP_INSTANCE_ID_TOKEN_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final C5571OyIbF7L6XB DEFAULT_INSTANCE;
    public static final int GMP_APP_ID_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private String appInstanceIdToken_ = "";
    private String appInstanceId_ = "";
    private String gmpAppId_ = "";

    static {
        C5571OyIbF7L6XB oyIbF7L6XB = new C5571OyIbF7L6XB();
        DEFAULT_INSTANCE = oyIbF7L6XB;
        C5705OooOooO.registerDefaultInstance(C5571OyIbF7L6XB.class, oyIbF7L6XB);
    }

    public static C5573SJowARcXwM BsUTWEAMAI() {
        return (C5573SJowARcXwM) DEFAULT_INSTANCE.createBuilder();
    }

    public static void DxDJysLV5r(C5571OyIbF7L6XB oyIbF7L6XB, String str) {
        oyIbF7L6XB.getClass();
        str.getClass();
        oyIbF7L6XB.appInstanceIdToken_ = str;
    }

    public static void Wja3o2vx62(C5571OyIbF7L6XB oyIbF7L6XB, String str) {
        oyIbF7L6XB.getClass();
        str.getClass();
        oyIbF7L6XB.gmpAppId_ = str;
    }

    public static void eyd3OXAZgV(C5571OyIbF7L6XB oyIbF7L6XB, String str) {
        oyIbF7L6XB.getClass();
        str.getClass();
        oyIbF7L6XB.appInstanceId_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5575cWbN6pumKk.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5571OyIbF7L6XB();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"gmpAppId_", "appInstanceId_", "appInstanceIdToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5571OyIbF7L6XB.class) {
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
