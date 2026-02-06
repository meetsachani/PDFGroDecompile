package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.Ooooo00  reason: case insensitive filesystem */
public final class C4985Ooooo00 extends C5705OooOooO implements o000OOo {
    public static final int CITY_FIELD_NUMBER = 6;
    public static final int COUNTRY_ISO2_CODE_FIELD_NUMBER = 2;
    public static final int COUNTRY_ISO3_CODE_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C4985Ooooo00 DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 3;
    public static final int LONGITUDE_FIELD_NUMBER = 4;
    private static volatile o00000O PARSER = null;
    public static final int REGION_FIELD_NUMBER = 7;
    public static final int ZIP_CODE_FIELD_NUMBER = 5;
    private String city_ = "";
    private String countryIso2Code_ = "";
    private String countryIso3Code_ = "";
    private float latitude_;
    private float longitude_;
    private String region_ = "";
    private String zipCode_ = "";

    static {
        C4985Ooooo00 ooooo00 = new C4985Ooooo00();
        DEFAULT_INSTANCE = ooooo00;
        C5705OooOooO.registerDefaultInstance(C4985Ooooo00.class, ooooo00);
    }

    public final float BsUTWEAMAI() {
        return this.latitude_;
    }

    public final String DxDJysLV5r() {
        return this.countryIso3Code_;
    }

    public final float R7N8DF4OVS() {
        return this.longitude_;
    }

    public final String Wja3o2vx62() {
        return this.city_;
    }

    public final String cWbN6pumKk() {
        return this.zipCode_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4979OoooOO0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4985Ooooo00();
            case 2:
                return new R7N8DF4OVS(14);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0001\u0004\u0001\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"countryIso3Code_", "countryIso2Code_", "latitude_", "longitude_", "zipCode_", "city_", "region_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4985Ooooo00.class) {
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

    public final String eyd3OXAZgV() {
        return this.countryIso2Code_;
    }
}
