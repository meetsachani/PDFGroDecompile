package oOOO0O0O.oOO0oOOO;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk$SDKError;

/* renamed from: oOOO0O0O.oOO0oOOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9124Wja3o2vx62 {
    private static final int SABER_HASHBYTES = 32;
    private static final int SABER_KEYBYTES = 32;
    private static final int SABER_NOISE_SEEDBYTES = 32;
    private static final int SABER_SEEDBYTES = 32;
    private final int SABER_BYTES_CCA_DEC;
    private final int SABER_ET;
    private final int SABER_INDCPA_PUBLICKEYBYTES;
    private final int SABER_INDCPA_SECRETKEYBYTES;
    private final int SABER_L;
    private final int SABER_MU;
    private final int SABER_POLYBYTES;
    private final int SABER_POLYCOINBYTES;
    private final int SABER_POLYCOMPRESSEDBYTES;
    private final int SABER_POLYVECBYTES;
    private final int SABER_POLYVECCOMPRESSEDBYTES;
    private final int SABER_PUBLICKEYBYTES;
    private final int SABER_SCALEBYTES_KEM;
    private final int SABER_SECRETKEYBYTES;
    private final int defaultKeySize;
    private final int h1;
    private final int h2;
    private final C9122HISPj7KHQ7 poly;
    private final C9125cWbN6pumKk utils;

    public C9124Wja3o2vx62(int i, int i2) {
        this.defaultKeySize = i2;
        this.SABER_L = i;
        if (i == 2) {
            this.SABER_MU = 10;
            this.SABER_ET = 3;
        } else if (i == 3) {
            this.SABER_MU = 8;
            this.SABER_ET = 4;
        } else {
            this.SABER_MU = 6;
            this.SABER_ET = 6;
        }
        this.SABER_POLYCOINBYTES = (this.SABER_MU * 256) / 8;
        this.SABER_POLYBYTES = TTAdConstant.PACKAGE_NAME_CODE;
        int i3 = i * TTAdConstant.PACKAGE_NAME_CODE;
        this.SABER_POLYVECBYTES = i3;
        this.SABER_POLYCOMPRESSEDBYTES = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i4 = i * Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        this.SABER_POLYVECCOMPRESSEDBYTES = i4;
        int i5 = this.SABER_ET;
        int i6 = (i5 * 256) / 8;
        this.SABER_SCALEBYTES_KEM = i6;
        int i7 = i4 + 32;
        this.SABER_INDCPA_PUBLICKEYBYTES = i7;
        this.SABER_INDCPA_SECRETKEYBYTES = i3;
        this.SABER_PUBLICKEYBYTES = i7;
        this.SABER_SECRETKEYBYTES = i3 + i7 + 64;
        this.SABER_BYTES_CCA_DEC = i4 + i6;
        this.h1 = 4;
        this.h2 = 260 - (1 << (9 - i5));
        this.utils = new C9125cWbN6pumKk(this);
        this.poly = new C9122HISPj7KHQ7(this);
    }

    public final C9125cWbN6pumKk DxDJysLV5r() {
        return this.utils;
    }

    public final int HISPj7KHQ7() {
        return this.SABER_ET;
    }

    public final int Wja3o2vx62() {
        return this.SABER_L;
    }

    public final int eyd3OXAZgV() {
        return this.SABER_POLYBYTES;
    }
}
