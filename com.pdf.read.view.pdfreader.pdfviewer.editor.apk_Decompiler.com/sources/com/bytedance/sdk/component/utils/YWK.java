package com.bytedance.sdk.component.utils;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.security.MessageDigest;

public class YWK {
    private static final char[] Is = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String Is(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
                    instance.update(str.getBytes(C.UTF8_NAME));
                    return Is(instance.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String Is(byte[] bArr) {
        if (bArr != null) {
            return Is(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String Is(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        } else if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i3 = i2 * 2;
            char[] cArr = new char[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                byte b2 = bArr[i5 + i];
                byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i6 = i4 + 1;
                char[] cArr2 = Is;
                cArr[i4] = cArr2[b3 >> 4];
                i4 += 2;
                cArr[i6] = cArr2[b2 & 15];
            }
            return new String(cArr, 0, i3);
        }
    }
}
