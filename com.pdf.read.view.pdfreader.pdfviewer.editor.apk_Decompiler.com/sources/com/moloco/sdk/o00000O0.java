package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import java.util.ArrayList;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o00000O0 extends C5705OooOooO implements o000OOo {
    public static final int BUTTONS_FIELD_NUMBER = 5;
    public static final int CLICK_POS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final o00000O0 DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int SCREEN_SIZE_FIELD_NUMBER = 2;
    public static final int VIEW_POS_FIELD_NUMBER = 3;
    public static final int VIEW_SIZE_FIELD_NUMBER = 4;
    private C6147OoooOOo buttons_ = C5705OooOooO.emptyProtobufList();
    private C4999o0000oo clickPos_;
    private o0000O0 screenSize_;
    private C4999o0000oo viewPos_;
    private o0000O0 viewSize_;

    static {
        o00000O0 o00000o0 = new o00000O0();
        DEFAULT_INSTANCE = o00000o0;
        C5705OooOooO.registerDefaultInstance(o00000O0.class, o00000o0);
    }

    public static void BsUTWEAMAI(o00000O0 o00000o0, o0000O0 o0000o0) {
        o00000o0.getClass();
        o00000o0.viewSize_ = o0000o0;
    }

    public static void DxDJysLV5r(o00000O0 o00000o0, C4999o0000oo o0000oo) {
        o00000o0.getClass();
        o00000o0.viewPos_ = o0000oo;
    }

    public static void HISPj7KHQ7(o00000O0 o00000o0, ArrayList arrayList) {
        C6147OoooOOo ooooOOo = o00000o0.buttons_;
        if (!ooooOOo.isModifiable()) {
            o00000o0.buttons_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(arrayList, o00000o0.buttons_);
    }

    public static void Wja3o2vx62(o00000O0 o00000o0, C4999o0000oo o0000oo) {
        o00000o0.getClass();
        o00000o0.clickPos_ = o0000oo;
    }

    public static o00000 cWbN6pumKk() {
        return (o00000) DEFAULT_INSTANCE.createBuilder();
    }

    public static void eyd3OXAZgV(o00000O0 o00000o0, o0000O0 o0000o0) {
        o00000o0.getClass();
        o00000o0.screenSize_ = o0000o0;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o00000O0();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\u001b", new Object[]{"clickPos_", "screenSize_", "viewPos_", "viewSize_", "buttons_", C4994o000000o.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o00000O0.class) {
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
