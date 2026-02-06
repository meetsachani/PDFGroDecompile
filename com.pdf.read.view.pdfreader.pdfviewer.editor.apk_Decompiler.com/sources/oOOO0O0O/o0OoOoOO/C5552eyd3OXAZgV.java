package oOOO0O0O.o0OooooO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0OooooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5552eyd3OXAZgV extends C5705OooOooO implements o000OOo {
    public static final int APP_VERSION_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C5552eyd3OXAZgV DEFAULT_INSTANCE;
    public static final int LANGUAGE_CODE_FIELD_NUMBER = 3;
    private static volatile o00000O PARSER = null;
    public static final int PLATFORM_VERSION_FIELD_NUMBER = 2;
    public static final int TIME_ZONE_FIELD_NUMBER = 4;
    private String appVersion_ = "";
    private String languageCode_ = "";
    private String platformVersion_ = "";
    private String timeZone_ = "";

    static {
        C5552eyd3OXAZgV eyd3oxazgv = new C5552eyd3OXAZgV();
        DEFAULT_INSTANCE = eyd3oxazgv;
        C5705OooOooO.registerDefaultInstance(C5552eyd3OXAZgV.class, eyd3oxazgv);
    }

    public static void BsUTWEAMAI(C5552eyd3OXAZgV eyd3oxazgv, String str) {
        eyd3oxazgv.getClass();
        str.getClass();
        eyd3oxazgv.languageCode_ = str;
    }

    public static void DxDJysLV5r(C5552eyd3OXAZgV eyd3oxazgv, String str) {
        eyd3oxazgv.getClass();
        str.getClass();
        eyd3oxazgv.platformVersion_ = str;
    }

    public static C5551Wja3o2vx62 R7N8DF4OVS() {
        return (C5551Wja3o2vx62) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C5552eyd3OXAZgV eyd3oxazgv, String str) {
        eyd3oxazgv.getClass();
        str.getClass();
        eyd3oxazgv.appVersion_ = str;
    }

    public static void eyd3OXAZgV(C5552eyd3OXAZgV eyd3oxazgv, String str) {
        eyd3oxazgv.getClass();
        str.getClass();
        eyd3oxazgv.timeZone_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5550HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5552eyd3OXAZgV();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"appVersion_", "platformVersion_", "languageCode_", "timeZone_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5552eyd3OXAZgV.class) {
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
