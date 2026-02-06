package oOOO0O0O.oOOO00oO;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.ByteArrayOutputStream;
import java.security.AccessController;

public abstract class OooO00o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static String LINE_SEPARATOR;

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, java.security.PrivilegedAction] */
    static {
        try {
            LINE_SEPARATOR = (String) AccessController.doPrivileged(new Object());
        } catch (Exception unused) {
            try {
                LINE_SEPARATOR = String.format("%n", new Object[0]);
            } catch (Exception unused2) {
                LINE_SEPARATOR = "\n";
            }
        }
    }

    public static void BsUTWEAMAI(char[] cArr, ByteArrayOutputStream byteArrayOutputStream) {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < cArr.length) {
            char c = cArr[i3];
            char c2 = c;
            if (c >= 128) {
                if (c < 2048) {
                    i2 = (c >> 6) | PsExtractor.AUDIO_STREAM;
                } else if (c < 55296 || c > 57343) {
                    byteArrayOutputStream.write((c >> 12) | 224);
                    i2 = ((c >> 6) & 63) | 128;
                } else {
                    i3++;
                    if (i3 < cArr.length) {
                        char c3 = cArr[i3];
                        if (c <= 56319) {
                            i = (((c & 1023) << 10) | (c3 & 1023)) + 0;
                            byteArrayOutputStream.write((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            byteArrayOutputStream.write(((i >> 12) & 63) | 128);
                            byteArrayOutputStream.write(((i >> 6) & 63) | 128);
                            c2 = (i & true) | true;
                        } else {
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                    } else {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                }
                byteArrayOutputStream.write(i2);
                i = c;
                c2 = (i & true) | true;
            }
            byteArrayOutputStream.write(c2);
            i3++;
        }
    }

    public static String DxDJysLV5r(String str) {
        char[] charArray = str.toCharArray();
        boolean z = false;
        for (int i = 0; i != charArray.length; i++) {
            char c = charArray[i];
            if ('A' <= c && 'Z' >= c) {
                charArray[i] = (char) (c + ' ');
                z = true;
            }
        }
        return z ? new String(charArray) : str;
    }

    public static String HISPj7KHQ7(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i != length; i++) {
            cArr[i] = (char) (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        return new String(cArr);
    }

    public static String R7N8DF4OVS(String str) {
        char[] charArray = str.toCharArray();
        boolean z = false;
        for (int i = 0; i != charArray.length; i++) {
            char c = charArray[i];
            if ('a' <= c && 'z' >= c) {
                charArray[i] = (char) (c - ' ');
                z = true;
            }
        }
        return z ? new String(charArray) : str;
    }

    public static String Wja3o2vx62() {
        return LINE_SEPARATOR;
    }

    public static byte[] eyd3OXAZgV(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i != length; i++) {
            bArr[i] = (byte) str.charAt(i);
        }
        return bArr;
    }
}
