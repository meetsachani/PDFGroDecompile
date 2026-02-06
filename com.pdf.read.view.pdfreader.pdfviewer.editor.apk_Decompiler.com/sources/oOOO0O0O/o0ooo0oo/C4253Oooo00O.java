package oOOO0O0O.o0OOo0Oo;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo00O  reason: case insensitive filesystem */
public abstract class C4253Oooo00O {
    private static final int[] CHANNELS_BY_AMODE = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = Byte.MAX_VALUE;
    private static final byte FIRST_BYTE_LE = -2;
    private static final int[] SAMPLE_RATE_BY_SFREQ = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static Oooo000 HISPj7KHQ7(String str, String str2, byte[] bArr) {
        C4641OooOoOO oooOoOO;
        int i = 0;
        int i2 = -1;
        if (bArr[0] == Byte.MAX_VALUE) {
            oooOoOO = new C4641OooOoOO(bArr, bArr.length);
        } else {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            byte b2 = copyOf[0];
            if (b2 == -2 || b2 == -1) {
                for (int i3 = 0; i3 < copyOf.length - 1; i3 += 2) {
                    byte b3 = copyOf[i3];
                    int i4 = i3 + 1;
                    copyOf[i3] = copyOf[i4];
                    copyOf[i4] = b3;
                }
            }
            oooOoOO = new C4641OooOoOO(copyOf, copyOf.length);
            if (copyOf[0] == 31) {
                C4641OooOoOO oooOoOO2 = new C4641OooOoOO(copyOf, copyOf.length);
                while (oooOoOO2.Wja3o2vx62() >= 16) {
                    oooOoOO2.OooO0o0(2);
                    oooOoOO.R7N8DF4OVS(oooOoOO2.SJowARcXwM(14));
                }
            }
            oooOoOO.OooO0O0(copyOf, copyOf.length);
        }
        oooOoOO.OooO0o0(60);
        int i5 = CHANNELS_BY_AMODE[oooOoOO.SJowARcXwM(6)];
        int i6 = SAMPLE_RATE_BY_SFREQ[oooOoOO.SJowARcXwM(4)];
        int SJowARcXwM = oooOoOO.SJowARcXwM(5);
        int[] iArr = TWICE_BITRATE_KBPS_BY_RATE;
        if (SJowARcXwM < iArr.length) {
            i2 = (iArr[SJowARcXwM] * 1000) / 2;
        }
        oooOoOO.OooO0o0(10);
        if (oooOoOO.SJowARcXwM(2) > 0) {
            i = 1;
        }
        int i7 = i5 + i;
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.Oooo0(str);
        oooOooo.OoooOO0(MimeTypes.AUDIO_DTS);
        oooOooo.OooOo0o(i2);
        oooOooo.OooOo(i7);
        oooOooo.o000oOoO(i6);
        oooOooo.OooOoo((DrmInitData) null);
        oooOooo.Oooo0o0(str2);
        return new Oooo000(oooOooo);
    }
}
