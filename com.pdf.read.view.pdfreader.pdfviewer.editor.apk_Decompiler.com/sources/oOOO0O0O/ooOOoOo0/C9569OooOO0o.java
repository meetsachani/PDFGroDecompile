package oOOO0O0O.oOOoOOO0;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.commons.core.configs.AdConfig;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oOOoOOO0.OooOO0o  reason: case insensitive filesystem */
public abstract class C9569OooOO0o {
    private static final int[] CODE_TO_UNI = new int[256];
    private static final char REPLACEMENT_CHARACTER = '�';
    private static final Map<Character, Integer> UNI_TO_CODE = new HashMap(256);

    static {
        for (int i = 0; i < 256; i++) {
            if ((i <= 23 || i >= 32) && ((i <= 126 || i >= 161) && i != 173)) {
                eyd3OXAZgV((char) i, i);
            }
        }
        eyd3OXAZgV(728, 24);
        eyd3OXAZgV(711, 25);
        eyd3OXAZgV(710, 26);
        eyd3OXAZgV(729, 27);
        eyd3OXAZgV(733, 28);
        eyd3OXAZgV(731, 29);
        eyd3OXAZgV(730, 30);
        eyd3OXAZgV(732, 31);
        eyd3OXAZgV(REPLACEMENT_CHARACTER, 127);
        eyd3OXAZgV(8226, 128);
        eyd3OXAZgV(8224, 129);
        eyd3OXAZgV(8225, 130);
        eyd3OXAZgV(8230, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE);
        eyd3OXAZgV(8212, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        eyd3OXAZgV(8211, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
        eyd3OXAZgV(402, 134);
        eyd3OXAZgV(8260, 135);
        eyd3OXAZgV(8249, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
        eyd3OXAZgV(8250, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        eyd3OXAZgV(8722, 138);
        eyd3OXAZgV(8240, 139);
        eyd3OXAZgV(8222, 140);
        eyd3OXAZgV(8220, ModuleDescriptor.MODULE_VERSION);
        eyd3OXAZgV(8221, 142);
        eyd3OXAZgV(8216, 143);
        eyd3OXAZgV(8217, 144);
        eyd3OXAZgV(8218, 145);
        eyd3OXAZgV(8482, 146);
        eyd3OXAZgV(64257, 147);
        eyd3OXAZgV(64258, 148);
        eyd3OXAZgV(321, 149);
        eyd3OXAZgV(338, 150);
        eyd3OXAZgV(352, 151);
        eyd3OXAZgV(376, 152);
        eyd3OXAZgV(381, 153);
        eyd3OXAZgV(305, 154);
        eyd3OXAZgV(322, 155);
        eyd3OXAZgV(339, 156);
        eyd3OXAZgV(353, 157);
        eyd3OXAZgV(382, 158);
        eyd3OXAZgV(REPLACEMENT_CHARACTER, 159);
        eyd3OXAZgV(8364, 160);
    }

    public static String DxDJysLV5r(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int[] iArr = CODE_TO_UNI;
            if (b3 >= iArr.length) {
                sb.append('?');
            } else {
                sb.append((char) iArr[b3]);
            }
        }
        return sb.toString();
    }

    public static boolean HISPj7KHQ7(char c) {
        return UNI_TO_CODE.containsKey(Character.valueOf(c));
    }

    public static byte[] Wja3o2vx62(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (char valueOf : str.toCharArray()) {
            Integer num = UNI_TO_CODE.get(Character.valueOf(valueOf));
            if (num == null) {
                byteArrayOutputStream.write(0);
            } else {
                byteArrayOutputStream.write(num.intValue());
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void eyd3OXAZgV(char c, int i) {
        CODE_TO_UNI[i] = c;
        UNI_TO_CODE.put(Character.valueOf(c), Integer.valueOf(i));
    }
}
