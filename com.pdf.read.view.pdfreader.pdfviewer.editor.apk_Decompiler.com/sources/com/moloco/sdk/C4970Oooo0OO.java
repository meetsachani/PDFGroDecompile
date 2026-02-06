package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.Oooo0OO  reason: case insensitive filesystem */
public final class C4970Oooo0OO extends C5705OooOooO implements o000OOo {
    public static final int ANDROID_CONFIG_FIELD_NUMBER = 1;
    public static final int COMMON_CONFIGS_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final C4970Oooo0OO DEFAULT_INSTANCE;
    public static final int IOS_CONFIG_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER;
    private int clientConfigsCase_ = 0;
    private Object clientConfigs_;
    private Oooo0 commonConfigs_;

    static {
        C4970Oooo0OO oooo0OO = new C4970Oooo0OO();
        DEFAULT_INSTANCE = oooo0OO;
        C5705OooOooO.registerDefaultInstance(C4970Oooo0OO.class, oooo0OO);
    }

    public static C4970Oooo0OO eyd3OXAZgV() {
        return DEFAULT_INSTANCE;
    }

    public final boolean DxDJysLV5r() {
        return this.commonConfigs_ != null;
    }

    public final Oooo0 Wja3o2vx62() {
        Oooo0 oooo0 = this.commonConfigs_;
        return oooo0 == null ? Oooo0.Wja3o2vx62() : oooo0;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (Oooo000.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4970Oooo0OO();
            case 2:
                return new R7N8DF4OVS(3);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003\t", new Object[]{"clientConfigs_", "clientConfigsCase_", C4967Oooo00O.class, C4969Oooo0O0.class, "commonConfigs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4970Oooo0OO.class) {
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
