package oOOO0O0O.o00O0OoO;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOOO;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o00O0OoO.OooOOOO  reason: case insensitive filesystem */
public abstract class C2184OooOOOO {
    private static final int[] CHANNELS_BY_AMODE = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = Byte.MAX_VALUE;
    private static final byte FIRST_BYTE_EXTSS_BE = 100;
    private static final byte FIRST_BYTE_EXTSS_LE = 37;
    private static final byte FIRST_BYTE_LE = -2;
    private static final byte FIRST_BYTE_UHD_FTOC_NONSYNC_BE = 113;
    private static final byte FIRST_BYTE_UHD_FTOC_NONSYNC_LE = -24;
    private static final byte FIRST_BYTE_UHD_FTOC_SYNC_BE = 64;
    private static final byte FIRST_BYTE_UHD_FTOC_SYNC_LE = -14;
    private static final int[] SAMPLE_RATE_BY_INDEX = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    private static final int[] SAMPLE_RATE_BY_SFREQ = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_EXTSS_BE = 1683496997;
    private static final int SYNC_VALUE_EXTSS_LE = 622876772;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int SYNC_VALUE_UHD_FTOC_NONSYNC_BE = 1908687592;
    private static final int SYNC_VALUE_UHD_FTOC_NONSYNC_LE = -398277519;
    private static final int SYNC_VALUE_UHD_FTOC_SYNC_BE = 1078008818;
    private static final int SYNC_VALUE_UHD_FTOC_SYNC_LE = -233094848;
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] UHD_AUDIO_CHUNK_ID_LENGTH_TABLE = {2, 4, 6, 8};
    private static final int[] UHD_AUDIO_CHUNK_SIZE_LENGTH_TABLE = {9, 11, 13, 16};
    private static final int[] UHD_FTOC_PAYLOAD_LENGTH_TABLE = {5, 8, 10, 12};
    private static final int[] UHD_HEADER_SIZE_LENGTH_TABLE = {5, 8, 10, 12};
    private static final int[] UHD_METADATA_CHUNK_SIZE_LENGTH_TABLE = {6, 9, 12, 15};

    public static int BsUTWEAMAI(byte[] bArr) {
        OooOOOO HISPj7KHQ7 = HISPj7KHQ7(bArr);
        HISPj7KHQ7.OooO0oO(32);
        return R7N8DF4OVS(HISPj7KHQ7, UHD_HEADER_SIZE_LENGTH_TABLE) + 1;
    }

    public static C2182OooOOO DxDJysLV5r(byte[] bArr, AtomicInteger atomicInteger) {
        int i;
        long j;
        int i2;
        int i3;
        OooOOOO HISPj7KHQ7 = HISPj7KHQ7(bArr);
        int i4 = HISPj7KHQ7.SJowARcXwM(32) == SYNC_VALUE_UHD_FTOC_SYNC_BE ? 1 : 0;
        int R7N8DF4OVS = R7N8DF4OVS(HISPj7KHQ7, UHD_FTOC_PAYLOAD_LENGTH_TABLE);
        int i5 = R7N8DF4OVS + 1;
        if (i4 == 0) {
            i = -2147483647;
            j = C.TIME_UNSET;
        } else if (HISPj7KHQ7.cWbN6pumKk()) {
            int i6 = R7N8DF4OVS - 1;
            int i7 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            byte b2 = (bArr[R7N8DF4OVS] & 255) | ((bArr[i6] << 8) & 65535);
            int i8 = C1919OooOo0o.HISPj7KHQ7;
            for (int i9 = 0; i9 < i6; i9++) {
                byte b3 = bArr[i9];
                i7 = C1919OooOo0o.OooO00o(b3 & 15, C1919OooOo0o.OooO00o((b3 & 255) >> 4, i7));
            }
            if (b2 == i7) {
                int SJowARcXwM = HISPj7KHQ7.SJowARcXwM(2);
                if (SJowARcXwM == 0) {
                    i2 = 512;
                } else if (SJowARcXwM == 1) {
                    i2 = 480;
                } else if (SJowARcXwM == 2) {
                    i2 = 384;
                } else {
                    throw ParserException.createForMalformedContainer("Unsupported base duration index in DTS UHD header: " + SJowARcXwM, (Throwable) null);
                }
                int SJowARcXwM2 = (HISPj7KHQ7.SJowARcXwM(3) + 1) * i2;
                int SJowARcXwM3 = HISPj7KHQ7.SJowARcXwM(2);
                if (SJowARcXwM3 == 0) {
                    i3 = 32000;
                } else if (SJowARcXwM3 == 1) {
                    i3 = 44100;
                } else if (SJowARcXwM3 == 2) {
                    i3 = 48000;
                } else {
                    throw ParserException.createForMalformedContainer("Unsupported clock rate index in DTS UHD header: " + SJowARcXwM3, (Throwable) null);
                }
                if (HISPj7KHQ7.cWbN6pumKk()) {
                    HISPj7KHQ7.OooO0oO(36);
                }
                i = (1 << HISPj7KHQ7.SJowARcXwM(2)) * i3;
                j = C1919OooOo0o.OooOoo0((long) SJowARcXwM2, 1000000, (long) i3, RoundingMode.FLOOR);
            } else {
                throw ParserException.createForMalformedContainer("CRC check failed", (Throwable) null);
            }
        } else {
            throw ParserException.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
        }
        int i10 = i;
        long j2 = j;
        int i11 = 0;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 += R7N8DF4OVS(HISPj7KHQ7, UHD_METADATA_CHUNK_SIZE_LENGTH_TABLE);
        }
        for (int i13 = 0; i13 < 1; i13++) {
            if (i4 != 0) {
                atomicInteger.set(R7N8DF4OVS(HISPj7KHQ7, UHD_AUDIO_CHUNK_ID_LENGTH_TABLE));
            } else {
                AtomicInteger atomicInteger2 = atomicInteger;
            }
            i11 += atomicInteger.get() != 0 ? R7N8DF4OVS(HISPj7KHQ7, UHD_AUDIO_CHUNK_SIZE_LENGTH_TABLE) : 0;
        }
        return new C2182OooOOO("audio/vnd.dts.uhd;profile=p2", 2, i10, i5 + i11, j2);
    }

    public static OooOOOO HISPj7KHQ7(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == Byte.MAX_VALUE || b2 == 100 || b2 == 64 || b2 == 113) {
            return new OooOOOO(bArr, bArr.length);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = copyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b4 = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b4;
            }
        }
        OooOOOO oooOOOO = new OooOOOO(copyOf, copyOf.length);
        if (copyOf[0] == 31) {
            OooOOOO oooOOOO2 = new OooOOOO(copyOf, copyOf.length);
            while (oooOOOO2.Wja3o2vx62() >= 16) {
                oooOOOO2.OooO0oO(2);
                oooOOOO.R7N8DF4OVS(oooOOOO2.SJowARcXwM(14));
            }
        }
        oooOOOO.OooO0Oo(copyOf, copyOf.length);
        return oooOOOO;
    }

    public static int R7N8DF4OVS(OooOOOO oooOOOO, int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && oooOOOO.cWbN6pumKk(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return oooOOOO.SJowARcXwM(iArr[i]) + i3;
    }

    public static Wja3o2vx62 Wja3o2vx62(String str, String str2, int i, byte[] bArr) {
        OooOOOO HISPj7KHQ7 = HISPj7KHQ7(bArr);
        HISPj7KHQ7.OooO0oO(60);
        int i2 = CHANNELS_BY_AMODE[HISPj7KHQ7.SJowARcXwM(6)];
        int i3 = SAMPLE_RATE_BY_SFREQ[HISPj7KHQ7.SJowARcXwM(4)];
        int SJowARcXwM = HISPj7KHQ7.SJowARcXwM(5);
        int[] iArr = TWICE_BITRATE_KBPS_BY_RATE;
        int i4 = SJowARcXwM >= iArr.length ? -1 : (iArr[SJowARcXwM] * 1000) / 2;
        HISPj7KHQ7.OooO0oO(10);
        int i5 = i2 + (HISPj7KHQ7.SJowARcXwM(2) > 0 ? 1 : 0);
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OoooO0(str);
        oooOO0O.OooooOo(MimeTypes.AUDIO_DTS);
        oooOO0O.OooOooO(i4);
        oooOO0O.OooOooo(i5);
        oooOO0O.Oooooo0(i3);
        oooOO0O.Oooo0o0((DrmInitData) null);
        oooOO0O.o000oOoO(str2);
        oooOO0O.OooooO0(i);
        return new Wja3o2vx62(oooOO0O);
    }

    public static C2182OooOOO eyd3OXAZgV(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        OooOOOO HISPj7KHQ7 = HISPj7KHQ7(bArr);
        HISPj7KHQ7.OooO0oO(40);
        int SJowARcXwM = HISPj7KHQ7.SJowARcXwM(2);
        if (!HISPj7KHQ7.cWbN6pumKk()) {
            i2 = 16;
            i = 8;
        } else {
            i2 = 20;
            i = 12;
        }
        HISPj7KHQ7.OooO0oO(i);
        int SJowARcXwM2 = HISPj7KHQ7.SJowARcXwM(i2) + 1;
        boolean cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
        int i7 = 0;
        if (cWbN6pumKk) {
            i3 = HISPj7KHQ7.SJowARcXwM(2);
            int SJowARcXwM3 = (HISPj7KHQ7.SJowARcXwM(3) + 1) * 512;
            if (HISPj7KHQ7.cWbN6pumKk()) {
                HISPj7KHQ7.OooO0oO(36);
            }
            int SJowARcXwM4 = HISPj7KHQ7.SJowARcXwM(3) + 1;
            int SJowARcXwM5 = HISPj7KHQ7.SJowARcXwM(3) + 1;
            if (SJowARcXwM4 == 1 && SJowARcXwM5 == 1) {
                int i8 = SJowARcXwM + 1;
                int SJowARcXwM6 = HISPj7KHQ7.SJowARcXwM(i8);
                for (int i9 = 0; i9 < i8; i9++) {
                    if (((SJowARcXwM6 >> i9) & 1) == 1) {
                        HISPj7KHQ7.OooO0oO(8);
                    }
                }
                if (HISPj7KHQ7.cWbN6pumKk()) {
                    HISPj7KHQ7.OooO0oO(2);
                    int SJowARcXwM7 = (HISPj7KHQ7.SJowARcXwM(2) + 1) << 2;
                    int SJowARcXwM8 = HISPj7KHQ7.SJowARcXwM(2) + 1;
                    while (i7 < SJowARcXwM8) {
                        HISPj7KHQ7.OooO0oO(SJowARcXwM7);
                        i7++;
                    }
                }
                i7 = SJowARcXwM3;
            } else {
                throw ParserException.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
            }
        } else {
            i3 = -1;
        }
        HISPj7KHQ7.OooO0oO(i2);
        HISPj7KHQ7.OooO0oO(12);
        if (cWbN6pumKk) {
            if (HISPj7KHQ7.cWbN6pumKk()) {
                HISPj7KHQ7.OooO0oO(4);
            }
            if (HISPj7KHQ7.cWbN6pumKk()) {
                HISPj7KHQ7.OooO0oO(24);
            }
            if (HISPj7KHQ7.cWbN6pumKk()) {
                HISPj7KHQ7.OooO0oo(HISPj7KHQ7.SJowARcXwM(10) + 1);
            }
            HISPj7KHQ7.OooO0oO(5);
            int i10 = SAMPLE_RATE_BY_INDEX[HISPj7KHQ7.SJowARcXwM(4)];
            i4 = HISPj7KHQ7.SJowARcXwM(8) + 1;
            i5 = i10;
        } else {
            i5 = -2147483647;
            i4 = -1;
        }
        if (cWbN6pumKk) {
            if (i3 == 0) {
                i6 = 32000;
            } else if (i3 == 1) {
                i6 = 44100;
            } else if (i3 == 2) {
                i6 = 48000;
            } else {
                throw ParserException.createForMalformedContainer("Unsupported reference clock code in DTS HD header: " + i3, (Throwable) null);
            }
            long j2 = (long) i6;
            int i11 = C1919OooOo0o.HISPj7KHQ7;
            j = C1919OooOo0o.OooOoo0((long) i7, 1000000, j2, RoundingMode.FLOOR);
        } else {
            j = C.TIME_UNSET;
        }
        return new C2182OooOOO(MimeTypes.AUDIO_DTS_EXPRESS, i4, i5, SJowARcXwM2, j);
    }
}
