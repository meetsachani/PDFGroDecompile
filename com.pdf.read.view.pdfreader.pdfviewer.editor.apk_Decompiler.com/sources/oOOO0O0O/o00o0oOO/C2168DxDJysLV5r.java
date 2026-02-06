package oOOO0O0O.o00O0OoO;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Wja3o2vx62;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;

/* renamed from: oOOO0O0O.o00O0OoO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C2168DxDJysLV5r {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = {1, 2, 3, 6};
    private static final int[] CHANNEL_COUNT_BY_ACMOD = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] SAMPLE_RATE_BY_FSCOD = {48000, 44100, 32000};
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = {24000, 22050, 16000};
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = {69, 87, 104, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static Wja3o2vx62 BsUTWEAMAI(C1913OooOOOo oooOOOo, String str, String str2, DrmInitData drmInitData) {
        String str3;
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.OooO0OO(oooOOOo);
        int SJowARcXwM = oooOOOO.SJowARcXwM(13) * 1000;
        oooOOOO.OooO0oO(3);
        int i = SAMPLE_RATE_BY_FSCOD[oooOOOO.SJowARcXwM(2)];
        oooOOOO.OooO0oO(10);
        int i2 = CHANNEL_COUNT_BY_ACMOD[oooOOOO.SJowARcXwM(3)];
        if (oooOOOO.SJowARcXwM(1) != 0) {
            i2++;
        }
        oooOOOO.OooO0oO(3);
        int SJowARcXwM2 = oooOOOO.SJowARcXwM(4);
        oooOOOO.OooO0oO(1);
        if (SJowARcXwM2 > 0) {
            oooOOOO.OooO0oO(6);
            if (oooOOOO.SJowARcXwM(1) != 0) {
                i2 += 2;
            }
            oooOOOO.OooO0oO(1);
        }
        if (oooOOOO.Wja3o2vx62() > 7) {
            oooOOOO.OooO0oO(7);
            if (oooOOOO.SJowARcXwM(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
                oooOOOO.eyd3OXAZgV();
                oooOOOo.OooOooO(oooOOOO.DxDJysLV5r());
                OooOO0O oooOO0O = new OooOO0O();
                oooOO0O.OoooO0(str);
                oooOO0O.OooooOo(str3);
                oooOO0O.OooOooo(i2);
                oooOO0O.Oooooo0(i);
                oooOO0O.Oooo0o0(drmInitData);
                oooOO0O.o000oOoO(str2);
                oooOO0O.OoooOoo(SJowARcXwM);
                return new Wja3o2vx62(oooOO0O);
            }
        }
        str3 = MimeTypes.AUDIO_E_AC3;
        oooOOOO.eyd3OXAZgV();
        oooOOOo.OooOooO(oooOOOO.DxDJysLV5r());
        OooOO0O oooOO0O2 = new OooOO0O();
        oooOO0O2.OoooO0(str);
        oooOO0O2.OooooOo(str3);
        oooOO0O2.OooOooo(i2);
        oooOO0O2.Oooooo0(i);
        oooOO0O2.Oooo0o0(drmInitData);
        oooOO0O2.o000oOoO(str2);
        oooOO0O2.OoooOoo(SJowARcXwM);
        return new Wja3o2vx62(oooOO0O2);
    }

    public static C2219eyd3OXAZgV DxDJysLV5r(OooOOOO oooOOOO) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        OooOOOO oooOOOO2 = oooOOOO;
        int BsUTWEAMAI = oooOOOO.BsUTWEAMAI();
        oooOOOO2.OooO0oO(40);
        boolean z = oooOOOO2.SJowARcXwM(5) > 10;
        oooOOOO2.OooO0o0(BsUTWEAMAI);
        int i12 = -1;
        if (z) {
            oooOOOO2.OooO0oO(16);
            int SJowARcXwM = oooOOOO2.SJowARcXwM(2);
            if (SJowARcXwM == 0) {
                i12 = 0;
            } else if (SJowARcXwM == 1) {
                i12 = 1;
            } else if (SJowARcXwM == 2) {
                i12 = 2;
            }
            oooOOOO2.OooO0oO(3);
            int SJowARcXwM2 = (oooOOOO2.SJowARcXwM(11) + 1) * 2;
            int SJowARcXwM3 = oooOOOO2.SJowARcXwM(2);
            if (SJowARcXwM3 == 3) {
                i8 = SAMPLE_RATE_BY_FSCOD2[oooOOOO2.SJowARcXwM(2)];
                i7 = 3;
                i6 = 6;
            } else {
                int SJowARcXwM4 = oooOOOO2.SJowARcXwM(2);
                int i13 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[SJowARcXwM4];
                i7 = SJowARcXwM4;
                i8 = SAMPLE_RATE_BY_FSCOD[SJowARcXwM3];
                i6 = i13;
            }
            int i14 = i6 * 256;
            int i15 = (SJowARcXwM2 * i8) / (i6 * 32);
            int SJowARcXwM5 = oooOOOO2.SJowARcXwM(3);
            boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
            int i16 = CHANNEL_COUNT_BY_ACMOD[SJowARcXwM5] + (cWbN6pumKk ? 1 : 0);
            oooOOOO2.OooO0oO(10);
            if (oooOOOO.cWbN6pumKk()) {
                oooOOOO2.OooO0oO(8);
            }
            if (SJowARcXwM5 == 0) {
                oooOOOO2.OooO0oO(5);
                if (oooOOOO.cWbN6pumKk()) {
                    oooOOOO2.OooO0oO(8);
                }
            }
            if (i12 == 1 && oooOOOO.cWbN6pumKk()) {
                oooOOOO2.OooO0oO(16);
            }
            if (oooOOOO.cWbN6pumKk()) {
                if (SJowARcXwM5 > 2) {
                    oooOOOO2.OooO0oO(2);
                }
                if ((SJowARcXwM5 & 1) == 0 || SJowARcXwM5 <= 2) {
                    i10 = 6;
                } else {
                    i10 = 6;
                    oooOOOO2.OooO0oO(6);
                }
                if ((SJowARcXwM5 & 4) != 0) {
                    oooOOOO2.OooO0oO(i10);
                }
                if (cWbN6pumKk && oooOOOO.cWbN6pumKk()) {
                    oooOOOO2.OooO0oO(5);
                }
                if (i12 == 0) {
                    if (oooOOOO.cWbN6pumKk()) {
                        i11 = 6;
                        oooOOOO2.OooO0oO(6);
                    } else {
                        i11 = 6;
                    }
                    if (SJowARcXwM5 == 0 && oooOOOO.cWbN6pumKk()) {
                        oooOOOO2.OooO0oO(i11);
                    }
                    if (oooOOOO.cWbN6pumKk()) {
                        oooOOOO2.OooO0oO(i11);
                    }
                    int SJowARcXwM6 = oooOOOO2.SJowARcXwM(2);
                    if (SJowARcXwM6 == 1) {
                        oooOOOO2.OooO0oO(5);
                    } else if (SJowARcXwM6 == 2) {
                        oooOOOO2.OooO0oO(12);
                    } else if (SJowARcXwM6 == 3) {
                        int SJowARcXwM7 = oooOOOO2.SJowARcXwM(5);
                        if (oooOOOO.cWbN6pumKk()) {
                            oooOOOO2.OooO0oO(5);
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(4);
                            }
                            if (oooOOOO.cWbN6pumKk()) {
                                if (oooOOOO.cWbN6pumKk()) {
                                    oooOOOO2.OooO0oO(4);
                                }
                                if (oooOOOO.cWbN6pumKk()) {
                                    oooOOOO2.OooO0oO(4);
                                }
                            }
                        }
                        if (oooOOOO.cWbN6pumKk()) {
                            oooOOOO2.OooO0oO(5);
                            if (oooOOOO.cWbN6pumKk()) {
                                oooOOOO2.OooO0oO(7);
                                if (oooOOOO.cWbN6pumKk()) {
                                    oooOOOO2.OooO0oO(8);
                                }
                            }
                        }
                        oooOOOO2.OooO0oO((SJowARcXwM7 + 2) * 8);
                        oooOOOO.eyd3OXAZgV();
                    }
                    if (SJowARcXwM5 < 2) {
                        if (oooOOOO.cWbN6pumKk()) {
                            oooOOOO2.OooO0oO(14);
                        }
                        if (SJowARcXwM5 == 0 && oooOOOO.cWbN6pumKk()) {
                            oooOOOO2.OooO0oO(14);
                        }
                    }
                    if (oooOOOO.cWbN6pumKk()) {
                        if (i7 == 0) {
                            oooOOOO2.OooO0oO(5);
                        } else {
                            for (int i17 = 0; i17 < i6; i17++) {
                                if (oooOOOO.cWbN6pumKk()) {
                                    oooOOOO2.OooO0oO(5);
                                }
                            }
                        }
                    }
                }
            }
            if (oooOOOO.cWbN6pumKk()) {
                oooOOOO2.OooO0oO(5);
                if (SJowARcXwM5 == 2) {
                    oooOOOO2.OooO0oO(4);
                }
                if (SJowARcXwM5 >= 6) {
                    oooOOOO2.OooO0oO(2);
                }
                if (oooOOOO.cWbN6pumKk()) {
                    oooOOOO2.OooO0oO(8);
                }
                if (SJowARcXwM5 == 0 && oooOOOO.cWbN6pumKk()) {
                    oooOOOO2.OooO0oO(8);
                }
                if (SJowARcXwM3 < 3) {
                    oooOOOO.OooO0o();
                }
            }
            if (i12 == 0 && i7 != 3) {
                oooOOOO.OooO0o();
            }
            if (i12 != 2 || (i7 != 3 && !oooOOOO.cWbN6pumKk())) {
                i9 = 6;
            } else {
                i9 = 6;
                oooOOOO2.OooO0oO(6);
            }
            i3 = SJowARcXwM2;
            i4 = i8;
            i = i15;
            i5 = i16;
            str = (oooOOOO.cWbN6pumKk() && oooOOOO2.SJowARcXwM(i9) == 1 && oooOOOO2.SJowARcXwM(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i2 = i14;
        } else {
            oooOOOO2.OooO0oO(32);
            int SJowARcXwM8 = oooOOOO2.SJowARcXwM(2);
            String str2 = SJowARcXwM8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int SJowARcXwM9 = oooOOOO2.SJowARcXwM(6);
            int i18 = BITRATE_BY_HALF_FRMSIZECOD[SJowARcXwM9 / 2] * 1000;
            int HISPj7KHQ7 = HISPj7KHQ7(SJowARcXwM8, SJowARcXwM9);
            oooOOOO2.OooO0oO(8);
            int SJowARcXwM10 = oooOOOO2.SJowARcXwM(3);
            if (!((SJowARcXwM10 & 1) == 0 || SJowARcXwM10 == 1)) {
                oooOOOO2.OooO0oO(2);
            }
            if ((SJowARcXwM10 & 4) != 0) {
                oooOOOO2.OooO0oO(2);
            }
            if (SJowARcXwM10 == 2) {
                oooOOOO2.OooO0oO(2);
            }
            int[] iArr = SAMPLE_RATE_BY_FSCOD;
            if (SJowARcXwM8 < iArr.length) {
                i12 = iArr[SJowARcXwM8];
            }
            boolean cWbN6pumKk2 = oooOOOO.cWbN6pumKk();
            str = str2;
            i2 = AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
            i = i18;
            i4 = i12;
            i3 = HISPj7KHQ7;
            i5 = CHANNEL_COUNT_BY_ACMOD[SJowARcXwM10] + (cWbN6pumKk2 ? 1 : 0);
        }
        return new C2219eyd3OXAZgV(str, i5, i4, i3, i2, i);
    }

    public static int HISPj7KHQ7(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = SAMPLE_RATE_BY_FSCOD;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return ((i2 % 2) + iArr2[i3]) * 2;
        }
        int i5 = BITRATE_BY_HALF_FRMSIZECOD[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static Wja3o2vx62 Wja3o2vx62(C1913OooOOOo oooOOOo, String str, String str2, DrmInitData drmInitData) {
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.OooO0OO(oooOOOo);
        int i = SAMPLE_RATE_BY_FSCOD[oooOOOO.SJowARcXwM(2)];
        oooOOOO.OooO0oO(8);
        int i2 = CHANNEL_COUNT_BY_ACMOD[oooOOOO.SJowARcXwM(3)];
        if (oooOOOO.SJowARcXwM(1) != 0) {
            i2++;
        }
        int i3 = BITRATE_BY_HALF_FRMSIZECOD[oooOOOO.SJowARcXwM(5)] * 1000;
        oooOOOO.eyd3OXAZgV();
        oooOOOo.OooOooO(oooOOOO.DxDJysLV5r());
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OoooO0(str);
        oooOO0O.OooooOo(MimeTypes.AUDIO_AC3);
        oooOO0O.OooOooo(i2);
        oooOO0O.Oooooo0(i);
        oooOO0O.Oooo0o0(drmInitData);
        oooOO0O.o000oOoO(str2);
        oooOO0O.OooOooO(i3);
        oooOO0O.OoooOoo(i3);
        return new Wja3o2vx62(oooOO0O);
    }

    public static int eyd3OXAZgV(ByteBuffer byteBuffer) {
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) <= 10) {
            return AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
        }
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
        }
        return BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[i] * 256;
    }
}
