package oOOO0O0O.oOO0oO0;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9092eyd3OXAZgV implements C8949eyd3OXAZgV {
    public static final C9092eyd3OXAZgV o0000OO = new C9092eyd3OXAZgV("hqc-192", 35851, 56, 640, 24, 33, 16, 100, 114, 114, 16742417, 5, new int[]{45, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 239, 24, 253, 104, 27, 40, 107, 50, 163, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 227, 134, 224, 158, 119, 13, 158, 1, 238, 164, 82, 43, 15, 232, 246, 142, 50, PsExtractor.PRIVATE_STREAM_1, 29, 232, 1});
    public static final C9092eyd3OXAZgV o0000OO0 = new C9092eyd3OXAZgV("hqc-128", 17669, 46, 384, 16, 31, 15, 66, 75, 75, 16767881, 4, new int[]{89, 69, 153, 116, 176, 117, 111, 75, 73, 233, 242, 233, 65, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 21, 139, 103, 173, 67, 118, 105, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 174, 110, 74, 69, 228, 82, 255, 181, 1});
    public static final C9092eyd3OXAZgV o0000OOO = new C9092eyd3OXAZgV("hqc-256", 57637, 90, 640, 32, 59, 29, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 149, 149, 16772367, 5, new int[]{49, 167, 49, 39, 200, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 91, PsExtractor.VIDEO_STREAM_MASK, 63, 148, 71, 150, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 87, 101, 32, Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 159, 71, 201, 115, 97, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 186, 183, ModuleDescriptor.MODULE_VERSION, Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 12, 31, 243, 180, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 152, 239, 99, ModuleDescriptor.MODULE_VERSION, 4, 246, 191, 144, 8, 232, 47, 27, ModuleDescriptor.MODULE_VERSION, 178, 130, 64, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 47, 39, 188, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 48, 199, 187, 1});
    private int delta;
    private int fft;
    private int g;
    private int[] generatorPoly;
    private C9090HISPj7KHQ7 hqcEngine;
    private int k;
    private int n;
    private int n1;
    private int n2;
    private final String name;
    private int utilRejectionThreshold;
    private int w;
    private int we;
    private int wr;

    public C9092eyd3OXAZgV(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        this.name = str;
        int i12 = i;
        this.n = i12;
        int i13 = i2;
        this.n1 = i13;
        int i14 = i3;
        this.n2 = i14;
        int i15 = i4;
        this.k = i15;
        int i16 = i6;
        this.delta = i16;
        int i17 = i7;
        this.w = i17;
        int i18 = i8;
        this.wr = i18;
        int i19 = i9;
        this.we = i19;
        int[] iArr2 = iArr;
        this.generatorPoly = iArr2;
        int i20 = i5;
        this.g = i20;
        int i21 = i10;
        this.utilRejectionThreshold = i21;
        int i22 = i11;
        this.fft = i22;
        this.hqcEngine = new C9090HISPj7KHQ7(i12, i13, i14, i15, i20, i16, i17, i18, i19, i21, i22, iArr2);
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }
}
