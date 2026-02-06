package com.moloco.sdk;

import com.artifex.mupdf.fitz.PDFWidget;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.itextpdf.text.pdf.PdfFormField;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class OooOOO extends C5705OooOooO implements o000OOo {
    public static final int BRAND_FIELD_NUMBER = 23;
    public static final int CARRIER_FIELD_NUMBER = 6;
    public static final int DBT_FIELD_NUMBER = 15;
    /* access modifiers changed from: private */
    public static final OooOOO DEFAULT_INSTANCE;
    public static final int DEVICETYPE_FIELD_NUMBER = 7;
    public static final int GEO_FIELD_NUMBER = 9;
    public static final int HARDWARE_FIELD_NUMBER = 22;
    public static final int HAS_GY_FIELD_NUMBER = 17;
    public static final int HWV_FIELD_NUMBER = 5;
    public static final int H_FIELD_NUMBER = 11;
    public static final int JS_FIELD_NUMBER = 8;
    public static final int KB_LOC_FIELD_NUMBER = 18;
    public static final int LANGUAGE_FIELD_NUMBER = 1;
    public static final int LOCALE_FIELD_NUMBER = 19;
    public static final int MAKE_FIELD_NUMBER = 3;
    public static final int MODEL_FIELD_NUMBER = 4;
    public static final int ORTN_FIELD_NUMBER = 16;
    public static final int OSV_FIELD_NUMBER = 2;
    public static final int OS_FIELD_NUMBER = 14;
    private static volatile o00000O PARSER = null;
    public static final int PPI_FIELD_NUMBER = 12;
    public static final int PXRATIO_FIELD_NUMBER = 13;
    public static final int W_FIELD_NUMBER = 10;
    public static final int XDPI_FIELD_NUMBER = 20;
    public static final int YDPI_FIELD_NUMBER = 21;
    private int bitField0_;
    private String brand_ = "";
    private String carrier_ = "";
    private long dbt_;
    private int devicetype_;
    private C4953OooOOo geo_;
    private int h_;
    private String hardware_ = "";
    private boolean hasGy_;
    private String hwv_ = "";
    private int js_;
    private String kbLoc_ = "";
    private String language_ = "";
    private String locale_ = "";
    private String make_ = "";
    private String model_ = "";
    private int ortn_;
    private String os_ = "";
    private String osv_ = "";
    private int ppi_;
    private double pxratio_;
    private int w_;
    private float xdpi_;
    private float ydpi_;

    static {
        OooOOO oooOOO = new OooOOO();
        DEFAULT_INSTANCE = oooOOO;
        C5705OooOooO.registerDefaultInstance(OooOOO.class, oooOOO);
    }

    public static void BsUTWEAMAI(OooOOO oooOOO, C4953OooOOo oooOOo) {
        oooOOO.getClass();
        oooOOo.getClass();
        oooOOO.geo_ = oooOOo;
        oooOOO.bitField0_ |= 256;
    }

    public static void DxDJysLV5r(OooOOO oooOOO, int i) {
        oooOOO.bitField0_ |= 64;
        oooOOO.devicetype_ = i;
    }

    public static void HISPj7KHQ7(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= PdfFormField.FF_DONOTSPELLCHECK;
        oooOOO.brand_ = str;
    }

    public static void OooO(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 2;
        oooOOO.osv_ = str;
    }

    public static void OooO00o(OooOOO oooOOO) {
        oooOOO.bitField0_ |= 128;
        oooOOO.js_ = 1;
    }

    public static void OooO0O0(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        str.getClass();
        oooOOO.bitField0_ |= 131072;
        oooOOO.kbLoc_ = str;
    }

    public static void OooO0OO(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 1;
        oooOOO.language_ = str;
    }

    public static void OooO0Oo(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        str.getClass();
        oooOOO.bitField0_ |= 262144;
        oooOOO.locale_ = str;
    }

    public static void OooO0o(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 8;
        oooOOO.model_ = str;
    }

    public static void OooO0o0(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 4;
        oooOOO.make_ = str;
    }

    public static void OooO0oO(OooOOO oooOOO, BidToken$ClientBidTokenComponents$Device$Orientation bidToken$ClientBidTokenComponents$Device$Orientation) {
        oooOOO.getClass();
        oooOOO.ortn_ = bidToken$ClientBidTokenComponents$Device$Orientation.getNumber();
        oooOOO.bitField0_ |= 32768;
    }

    public static void OooO0oo(OooOOO oooOOO) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 8192;
        oooOOO.os_ = "android";
    }

    public static void OooOO0(OooOOO oooOOO, int i) {
        oooOOO.bitField0_ |= 2048;
        oooOOO.ppi_ = i;
    }

    public static void OooOO0O(OooOOO oooOOO, double d) {
        oooOOO.bitField0_ |= 4096;
        oooOOO.pxratio_ = d;
    }

    public static void OooOO0o(OooOOO oooOOO, int i) {
        oooOOO.bitField0_ |= 512;
        oooOOO.w_ = i;
    }

    public static void OooOOO(OooOOO oooOOO, float f) {
        oooOOO.bitField0_ |= 1048576;
        oooOOO.ydpi_ = f;
    }

    public static void OooOOO0(OooOOO oooOOO, float f) {
        oooOOO.bitField0_ |= PDFWidget.PDF_CH_FIELD_IS_SORT;
        oooOOO.xdpi_ = f;
    }

    public static OooOOO0 OooOOOo() {
        return (OooOOO0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void OyIbF7L6XB(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 16;
        oooOOO.hwv_ = str;
    }

    public static void R7N8DF4OVS(OooOOO oooOOO, int i) {
        oooOOO.bitField0_ |= 1024;
        oooOOO.h_ = i;
    }

    public static void SJowARcXwM(OooOOO oooOOO, boolean z) {
        oooOOO.bitField0_ |= 65536;
        oooOOO.hasGy_ = z;
    }

    public static void Wja3o2vx62(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 32;
        oooOOO.carrier_ = str;
    }

    public static void cWbN6pumKk(OooOOO oooOOO, String str) {
        oooOOO.getClass();
        oooOOO.bitField0_ |= 2097152;
        oooOOO.hardware_ = str;
    }

    public static void eyd3OXAZgV(OooOOO oooOOO, long j) {
        oooOOO.bitField0_ |= 16384;
        oooOOO.dbt_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new OooOOO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ဋ\u0006\bဋ\u0007\tဉ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rက\f\u000eለ\r\u000fဃ\u000e\u0010ဌ\u000f\u0011ဇ\u0010\u0012ለ\u0011\u0013ለ\u0012\u0014ခ\u0013\u0015ခ\u0014\u0016ለ\u0015\u0017ለ\u0016", new Object[]{"bitField0_", "language_", "osv_", "make_", "model_", "hwv_", "carrier_", "devicetype_", "js_", "geo_", "w_", "h_", "ppi_", "pxratio_", "os_", "dbt_", "ortn_", "hasGy_", "kbLoc_", "locale_", "xdpi_", "ydpi_", "hardware_", "brand_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (OooOOO.class) {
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
