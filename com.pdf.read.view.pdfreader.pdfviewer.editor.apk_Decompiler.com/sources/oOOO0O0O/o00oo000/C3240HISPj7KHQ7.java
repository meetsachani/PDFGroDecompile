package oOOO0O0O.o00oo000;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;

/* renamed from: oOOO0O0O.o00oo000.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3240HISPj7KHQ7 {
    private static final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f3640b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    public static String HISPj7KHQ7(byte[] bArr) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[(((bArr.length + 2) / 3) * 4)];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            bArr3[i] = (byte) ((byte) ((byte) ((byte) bArr2[(bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2])));
            int i3 = i2 + 1;
            bArr3[i + 1] = (byte) ((byte) ((byte) ((byte) bArr2[((bArr[i2] & 3) << 4) | ((bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)])));
            int i4 = i + 3;
            byte b2 = bArr[i3];
            int i5 = i2 + 2;
            bArr3[i + 2] = (byte) ((byte) ((byte) ((byte) bArr2[((b2 & 15) << 2) | ((bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 6)])));
            i += 4;
            bArr3[i4] = (byte) ((byte) ((byte) ((byte) bArr2[bArr[i5] & 63])));
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            bArr3[i] = (byte) ((byte) ((byte) ((byte) bArr2[(bArr[length] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2])));
            bArr3[i + 1] = (byte) ((byte) ((byte) ((byte) bArr2[(bArr[length] & 3) << 4])));
            byte b3 = (byte) ((byte) ((byte) ((byte) 61)));
            bArr3[i + 2] = b3;
            bArr3[i + 3] = b3;
        } else if (length2 == 2) {
            bArr3[i] = (byte) ((byte) ((byte) ((byte) bArr2[(bArr[length] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2])));
            byte b4 = bArr[length];
            int i6 = length + 1;
            bArr3[i + 1] = (byte) ((byte) ((byte) ((byte) bArr2[((b4 & 3) << 4) | ((bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)])));
            bArr3[i + 2] = (byte) ((byte) ((byte) ((byte) bArr2[(bArr[i6] & 15) << 2])));
            bArr3[i + 3] = (byte) ((byte) ((byte) ((byte) 61)));
        }
        try {
            return new String(bArr3, C.ASCII_NAME);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
