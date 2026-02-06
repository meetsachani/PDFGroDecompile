package oOOO0O0O.o0OOo0Oo;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOo0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C4268eyd3OXAZgV {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = {1, 2, 3, 6};
    private static final int[] CHANNEL_COUNT_BY_ACMOD = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] SAMPLE_RATE_BY_FSCOD = {48000, 44100, 32000};
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = {24000, 22050, 16000};
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = {69, 87, 104, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static Oooo000 BsUTWEAMAI(C4643OooOoo0 oooOoo0, String str, String str2, DrmInitData drmInitData) {
        oooOoo0.OooOoo0(2);
        int i = SAMPLE_RATE_BY_FSCOD[(oooOoo0.OooOOOo() & PsExtractor.AUDIO_STREAM) >> 6];
        int OooOOOo = oooOoo0.OooOOOo();
        int i2 = CHANNEL_COUNT_BY_ACMOD[(OooOOOo & 14) >> 1];
        if ((OooOOOo & 1) != 0) {
            i2++;
        }
        if (((oooOoo0.OooOOOo() & 30) >> 1) > 0 && (2 & oooOoo0.OooOOOo()) != 0) {
            i2 += 2;
        }
        String str3 = (oooOoo0.HISPj7KHQ7() <= 0 || (oooOoo0.OooOOOo() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC;
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.Oooo0(str);
        oooOooo.OoooOO0(str3);
        oooOooo.OooOo(i2);
        oooOooo.o000oOoO(i);
        oooOooo.OooOoo(drmInitData);
        oooOooo.Oooo0o0(str2);
        return new Oooo000(oooOooo);
    }

    public static C4266Wja3o2vx62 DxDJysLV5r(C4641OooOoOO oooOoOO) {
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C4641OooOoOO oooOoOO2 = oooOoOO;
        int BsUTWEAMAI = oooOoOO.BsUTWEAMAI();
        oooOoOO2.OooO0o0(40);
        boolean z = oooOoOO2.SJowARcXwM(5) > 10;
        oooOoOO2.OooO0OO(BsUTWEAMAI);
        int i11 = -1;
        if (z) {
            oooOoOO2.OooO0o0(16);
            int SJowARcXwM = oooOoOO2.SJowARcXwM(2);
            if (SJowARcXwM == 0) {
                i11 = 0;
            } else if (SJowARcXwM == 1) {
                i11 = 1;
            } else if (SJowARcXwM == 2) {
                i11 = 2;
            }
            oooOoOO2.OooO0o0(3);
            int SJowARcXwM2 = (oooOoOO2.SJowARcXwM(11) + 1) * 2;
            int SJowARcXwM3 = oooOoOO2.SJowARcXwM(2);
            if (SJowARcXwM3 == 3) {
                i5 = SAMPLE_RATE_BY_FSCOD2[oooOoOO2.SJowARcXwM(2)];
                i6 = 6;
                i7 = 3;
            } else {
                i7 = oooOoOO2.SJowARcXwM(2);
                i6 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[i7];
                i5 = SAMPLE_RATE_BY_FSCOD[SJowARcXwM3];
            }
            int i12 = i6 * 256;
            int SJowARcXwM4 = oooOoOO2.SJowARcXwM(3);
            boolean cWbN6pumKk = oooOoOO.cWbN6pumKk();
            i = CHANNEL_COUNT_BY_ACMOD[SJowARcXwM4] + (cWbN6pumKk ? 1 : 0);
            oooOoOO2.OooO0o0(10);
            if (oooOoOO.cWbN6pumKk()) {
                oooOoOO2.OooO0o0(8);
            }
            if (SJowARcXwM4 == 0) {
                oooOoOO2.OooO0o0(5);
                if (oooOoOO.cWbN6pumKk()) {
                    oooOoOO2.OooO0o0(8);
                }
            }
            if (i11 == 1 && oooOoOO.cWbN6pumKk()) {
                oooOoOO2.OooO0o0(16);
            }
            if (oooOoOO.cWbN6pumKk()) {
                if (SJowARcXwM4 > 2) {
                    oooOoOO2.OooO0o0(2);
                }
                if ((SJowARcXwM4 & 1) == 0 || SJowARcXwM4 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    oooOoOO2.OooO0o0(6);
                }
                if ((SJowARcXwM4 & 4) != 0) {
                    oooOoOO2.OooO0o0(i9);
                }
                if (cWbN6pumKk && oooOoOO.cWbN6pumKk()) {
                    oooOoOO2.OooO0o0(5);
                }
                if (i11 == 0) {
                    if (oooOoOO.cWbN6pumKk()) {
                        i10 = 6;
                        oooOoOO2.OooO0o0(6);
                    } else {
                        i10 = 6;
                    }
                    if (SJowARcXwM4 == 0 && oooOoOO.cWbN6pumKk()) {
                        oooOoOO2.OooO0o0(i10);
                    }
                    if (oooOoOO.cWbN6pumKk()) {
                        oooOoOO2.OooO0o0(i10);
                    }
                    int SJowARcXwM5 = oooOoOO2.SJowARcXwM(2);
                    if (SJowARcXwM5 == 1) {
                        oooOoOO2.OooO0o0(5);
                    } else if (SJowARcXwM5 == 2) {
                        oooOoOO2.OooO0o0(12);
                    } else if (SJowARcXwM5 == 3) {
                        int SJowARcXwM6 = oooOoOO2.SJowARcXwM(5);
                        if (oooOoOO.cWbN6pumKk()) {
                            oooOoOO2.OooO0o0(5);
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(4);
                            }
                            if (oooOoOO.cWbN6pumKk()) {
                                if (oooOoOO.cWbN6pumKk()) {
                                    oooOoOO2.OooO0o0(4);
                                }
                                if (oooOoOO.cWbN6pumKk()) {
                                    oooOoOO2.OooO0o0(4);
                                }
                            }
                        }
                        if (oooOoOO.cWbN6pumKk()) {
                            oooOoOO2.OooO0o0(5);
                            if (oooOoOO.cWbN6pumKk()) {
                                oooOoOO2.OooO0o0(7);
                                if (oooOoOO.cWbN6pumKk()) {
                                    oooOoOO2.OooO0o0(8);
                                }
                            }
                        }
                        oooOoOO2.OooO0o0((SJowARcXwM6 + 2) * 8);
                        oooOoOO.eyd3OXAZgV();
                    }
                    if (SJowARcXwM4 < 2) {
                        if (oooOoOO.cWbN6pumKk()) {
                            oooOoOO2.OooO0o0(14);
                        }
                        if (SJowARcXwM4 == 0 && oooOoOO.cWbN6pumKk()) {
                            oooOoOO2.OooO0o0(14);
                        }
                    }
                    if (oooOoOO.cWbN6pumKk()) {
                        if (i7 == 0) {
                            oooOoOO2.OooO0o0(5);
                        } else {
                            for (int i13 = 0; i13 < i6; i13++) {
                                if (oooOoOO.cWbN6pumKk()) {
                                    oooOoOO2.OooO0o0(5);
                                }
                            }
                        }
                    }
                }
            }
            if (oooOoOO.cWbN6pumKk()) {
                oooOoOO2.OooO0o0(5);
                if (SJowARcXwM4 == 2) {
                    oooOoOO2.OooO0o0(4);
                }
                if (SJowARcXwM4 >= 6) {
                    oooOoOO2.OooO0o0(2);
                }
                if (oooOoOO.cWbN6pumKk()) {
                    oooOoOO2.OooO0o0(8);
                }
                if (SJowARcXwM4 == 0 && oooOoOO.cWbN6pumKk()) {
                    oooOoOO2.OooO0o0(8);
                }
                if (SJowARcXwM3 < 3) {
                    oooOoOO.OooO0Oo();
                }
            }
            if (i11 == 0 && i7 != 3) {
                oooOoOO.OooO0Oo();
            }
            if (i11 != 2 || (i7 != 3 && !oooOoOO.cWbN6pumKk())) {
                i8 = 6;
            } else {
                i8 = 6;
                oooOoOO2.OooO0o0(6);
            }
            str = (oooOoOO.cWbN6pumKk() && oooOoOO2.SJowARcXwM(i8) == 1 && oooOoOO2.SJowARcXwM(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i3 = i12;
            i4 = SJowARcXwM2;
            i2 = i5;
        } else {
            oooOoOO2.OooO0o0(32);
            int SJowARcXwM7 = oooOoOO2.SJowARcXwM(2);
            String str2 = SJowARcXwM7 == 3 ? null : MimeTypes.AUDIO_AC3;
            int HISPj7KHQ7 = HISPj7KHQ7(SJowARcXwM7, oooOoOO2.SJowARcXwM(6));
            oooOoOO2.OooO0o0(8);
            int SJowARcXwM8 = oooOoOO2.SJowARcXwM(3);
            if (!((SJowARcXwM8 & 1) == 0 || SJowARcXwM8 == 1)) {
                oooOoOO2.OooO0o0(2);
            }
            if ((SJowARcXwM8 & 4) != 0) {
                oooOoOO2.OooO0o0(2);
            }
            if (SJowARcXwM8 == 2) {
                oooOoOO2.OooO0o0(2);
            }
            int[] iArr = SAMPLE_RATE_BY_FSCOD;
            if (SJowARcXwM7 < iArr.length) {
                i11 = iArr[SJowARcXwM7];
            }
            i = CHANNEL_COUNT_BY_ACMOD[SJowARcXwM8] + (oooOoOO.cWbN6pumKk() ? 1 : 0);
            i2 = i11;
            str = str2;
            i3 = AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
            i4 = HISPj7KHQ7;
        }
        return new C4266Wja3o2vx62(str, i, i2, i4, i3);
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

    public static Oooo000 Wja3o2vx62(C4643OooOoo0 oooOoo0, String str, String str2, DrmInitData drmInitData) {
        int i = SAMPLE_RATE_BY_FSCOD[(oooOoo0.OooOOOo() & PsExtractor.AUDIO_STREAM) >> 6];
        int OooOOOo = oooOoo0.OooOOOo();
        int i2 = CHANNEL_COUNT_BY_ACMOD[(OooOOOo & 56) >> 3];
        if ((OooOOOo & 4) != 0) {
            i2++;
        }
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.Oooo0(str);
        oooOooo.OoooOO0(MimeTypes.AUDIO_AC3);
        oooOooo.OooOo(i2);
        oooOooo.o000oOoO(i);
        oooOooo.OooOoo(drmInitData);
        oooOooo.Oooo0o0(str2);
        return new Oooo000(oooOooo);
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
