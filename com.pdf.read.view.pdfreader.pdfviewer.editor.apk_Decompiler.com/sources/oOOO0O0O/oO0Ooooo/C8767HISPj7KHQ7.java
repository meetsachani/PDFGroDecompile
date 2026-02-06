package oOOO0O0O.oO0oooOO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8767HISPj7KHQ7 {
    @NotNull
    private static final byte[] BASE64 = C8771OooO0OO.eyd3OXAZgV("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
    @NotNull
    private static final byte[] BASE64_URL_SAFE = C8771OooO0OO.eyd3OXAZgV("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        ByteString.Companion.getClass();
    }

    public static final String HISPj7KHQ7(byte[] bArr, byte[] bArr2) {
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        C8255OooO0o0.OooOOO0(bArr2, "map");
        byte[] bArr3 = new byte[(((bArr.length + 2) / 3) * 4)];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b2 = bArr[i];
            int i3 = i + 2;
            byte b3 = bArr[i + 1];
            i += 3;
            byte b4 = bArr[i3];
            bArr3[i2] = bArr2[(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
            bArr3[i2 + 1] = bArr2[((b2 & 3) << 4) | ((b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
            int i4 = i2 + 3;
            bArr3[i2 + 2] = bArr2[((b3 & 15) << 2) | ((b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr2[b4 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b5 = bArr[i];
            bArr3[i2] = bArr2[(b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
            bArr3[i2 + 1] = bArr2[(b5 & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b6 = bArr[i];
            byte b7 = bArr[i5];
            bArr3[i2] = bArr2[(b6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
            bArr3[i2 + 1] = bArr2[((b6 & 3) << 4) | ((b7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
            bArr3[i2 + 2] = bArr2[(b7 & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        return new String(bArr3, eyd3OXAZgV.HISPj7KHQ7);
    }

    public static final byte[] eyd3OXAZgV() {
        return BASE64_URL_SAFE;
    }
}
