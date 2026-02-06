package oOOO0O0O.oOO00oOO;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.Hashtable;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;

/* renamed from: oOOO0O0O.oOO00oOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C8960DxDJysLV5r {
    public static final Hashtable HISPj7KHQ7;

    static {
        Hashtable hashtable = new Hashtable();
        HISPj7KHQ7 = hashtable;
        hashtable.put("SHA-1", 128);
        hashtable.put("SHA-224", Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashtable.put("SHA-256", 256);
        hashtable.put("SHA-384", 256);
        hashtable.put("SHA-512", 256);
        hashtable.put("SHA-512/224", Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashtable.put("SHA-512/256", 256);
    }

    public static byte[] HISPj7KHQ7(C8939OooO00o oooO00o, byte[] bArr, int i) {
        int i2 = (i + 7) / 8;
        byte[] bArr2 = new byte[i2];
        int DxDJysLV5r = i2 / oooO00o.DxDJysLV5r();
        int DxDJysLV5r2 = oooO00o.DxDJysLV5r();
        byte[] bArr3 = new byte[DxDJysLV5r2];
        int i3 = 1;
        int i4 = 0;
        for (int i5 = 0; i5 <= DxDJysLV5r; i5++) {
            oooO00o.Wja3o2vx62((byte) i3);
            oooO00o.Wja3o2vx62((byte) (i >> 24));
            oooO00o.Wja3o2vx62((byte) (i >> 16));
            oooO00o.Wja3o2vx62((byte) (i >> 8));
            oooO00o.Wja3o2vx62((byte) i);
            oooO00o.cWbN6pumKk(0, bArr.length, bArr);
            oooO00o.R7N8DF4OVS(0, bArr3);
            int i6 = i5 * DxDJysLV5r2;
            int i7 = i2 - i6;
            if (i7 > DxDJysLV5r2) {
                i7 = DxDJysLV5r2;
            }
            System.arraycopy(bArr3, 0, bArr2, i6, i7);
            i3++;
        }
        int i8 = i % 8;
        if (i8 != 0) {
            int i9 = 8 - i8;
            byte b2 = 0;
            while (i4 != i2) {
                byte b3 = bArr2[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                bArr2[i4] = (byte) ((b2 << (8 - i9)) | (b3 >>> i9));
                i4++;
                b2 = b3;
            }
        }
        return bArr2;
    }
}
