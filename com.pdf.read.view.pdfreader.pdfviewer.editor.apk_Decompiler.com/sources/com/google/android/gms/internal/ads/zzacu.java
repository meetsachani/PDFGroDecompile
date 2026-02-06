package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;

public final class zzacu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) <= 10) {
            return 1536;
        }
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
        }
        return zzb[i] * 256;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            int i = ((bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[2] & 7) << 8)) + 1;
            return i + i;
        }
        byte b2 = bArr[4];
        return zzf((b2 & 192) >> 6, b2 & 63);
    }

    public static zzz zzc(zzen zzen, String str, @Nullable String str2, @Nullable zzs zzs) {
        zzem zzem = new zzem();
        zzem.zzj(zzen);
        int i = zzc[zzem.zzd(2)];
        zzem.zzn(8);
        int i2 = zze[zzem.zzd(3)];
        if (zzem.zzd(1) != 0) {
            i2++;
        }
        int i3 = zzf[zzem.zzd(5)] * 1000;
        zzem.zzf();
        zzen.zzL(zzem.zzb());
        zzx zzx = new zzx();
        zzx.zzS(str);
        zzx.zzah(MimeTypes.AUDIO_AC3);
        zzx.zzD(i2);
        zzx.zzai(i);
        zzx.zzL(zzs);
        zzx.zzW(str2);
        zzx.zzC(i3);
        zzx.zzac(i3);
        return zzx.zzan();
    }

    public static zzz zzd(zzen zzen, String str, @Nullable String str2, @Nullable zzs zzs) {
        String str3;
        zzem zzem = new zzem();
        zzem.zzj(zzen);
        int zzd2 = zzem.zzd(13) * 1000;
        zzem.zzn(3);
        int i = zzc[zzem.zzd(2)];
        zzem.zzn(10);
        int i2 = zze[zzem.zzd(3)];
        if (zzem.zzd(1) != 0) {
            i2++;
        }
        zzem.zzn(3);
        int zzd3 = zzem.zzd(4);
        zzem.zzn(1);
        if (zzd3 > 0) {
            zzem.zzn(6);
            if (zzem.zzd(1) != 0) {
                i2 += 2;
            }
            zzem.zzn(1);
        }
        if (zzem.zza() > 7) {
            zzem.zzn(7);
            if (zzem.zzd(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
                zzem.zzf();
                zzen.zzL(zzem.zzb());
                zzx zzx = new zzx();
                zzx.zzS(str);
                zzx.zzah(str3);
                zzx.zzD(i2);
                zzx.zzai(i);
                zzx.zzL(zzs);
                zzx.zzW(str2);
                zzx.zzac(zzd2);
                return zzx.zzan();
            }
        }
        str3 = MimeTypes.AUDIO_E_AC3;
        zzem.zzf();
        zzen.zzL(zzem.zzb());
        zzx zzx2 = new zzx();
        zzx2.zzS(str);
        zzx2.zzah(str3);
        zzx2.zzD(i2);
        zzx2.zzai(i);
        zzx2.zzL(zzs);
        zzx2.zzW(str2);
        zzx2.zzac(zzd2);
        return zzx2.zzan();
    }

    public static zzacs zze(zzem zzem) {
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
        int i11;
        zzem zzem2 = zzem;
        int zzc2 = zzem.zzc();
        zzem2.zzn(40);
        int zzd2 = zzem2.zzd(5);
        zzem2.zzl(zzc2);
        int i12 = -1;
        if (zzd2 > 10) {
            zzem2.zzn(16);
            int zzd3 = zzem2.zzd(2);
            if (zzd3 == 0) {
                i12 = 0;
            } else if (zzd3 == 1) {
                i12 = 1;
            } else if (zzd3 == 2) {
                i12 = 2;
            }
            zzem2.zzn(3);
            int zzd4 = zzem2.zzd(11) + 1;
            int zzd5 = zzem2.zzd(2);
            if (zzd5 == 3) {
                i9 = zzd[zzem2.zzd(2)];
                i7 = 6;
                i8 = 3;
            } else {
                int zzd6 = zzem2.zzd(2);
                int i13 = zzb[zzd6];
                i8 = zzd6;
                i9 = zzc[zzd5];
                i7 = i13;
            }
            int i14 = zzd4 + zzd4;
            int i15 = (i14 * i9) / (i7 * 32);
            int zzd7 = zzem2.zzd(3);
            boolean zzp = zzem.zzp();
            i = zze[zzd7] + (zzp ? 1 : 0);
            zzem2.zzn(10);
            if (zzem.zzp()) {
                zzem2.zzn(8);
            }
            if (zzd7 == 0) {
                zzem2.zzn(5);
                if (zzem.zzp()) {
                    zzem2.zzn(8);
                }
                i10 = 0;
                zzd7 = 0;
            } else {
                i10 = zzd7;
            }
            if (i12 == 1) {
                if (zzem.zzp()) {
                    zzem2.zzn(16);
                }
                i11 = 1;
            } else {
                i11 = i12;
            }
            if (zzem.zzp()) {
                if (i10 > 2) {
                    zzem2.zzn(2);
                }
                if ((i10 & 1) != 0 && i10 > 2) {
                    zzem2.zzn(6);
                }
                if ((i10 & 4) != 0) {
                    zzem2.zzn(6);
                }
                if (zzp && zzem.zzp()) {
                    zzem2.zzn(5);
                }
                if (i11 == 0) {
                    if (zzem.zzp()) {
                        zzem2.zzn(6);
                    }
                    if (i10 == 0 && zzem.zzp()) {
                        zzem2.zzn(6);
                    }
                    if (zzem.zzp()) {
                        zzem2.zzn(6);
                    }
                    int zzd8 = zzem2.zzd(2);
                    if (zzd8 == 1) {
                        zzem2.zzn(5);
                    } else if (zzd8 == 2) {
                        zzem2.zzn(12);
                    } else if (zzd8 == 3) {
                        int zzd9 = zzem2.zzd(5);
                        if (zzem.zzp()) {
                            zzem2.zzn(5);
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                zzem2.zzn(4);
                            }
                            if (zzem.zzp()) {
                                if (zzem.zzp()) {
                                    zzem2.zzn(4);
                                }
                                if (zzem.zzp()) {
                                    zzem2.zzn(4);
                                }
                            }
                        }
                        if (zzem.zzp()) {
                            zzem2.zzn(5);
                            if (zzem.zzp()) {
                                zzem2.zzn(7);
                                if (zzem.zzp()) {
                                    zzem2.zzn(8);
                                }
                            }
                        }
                        zzem2.zzn((zzd9 + 2) * 8);
                        zzem.zzf();
                    }
                    if (i10 < 2) {
                        if (zzem.zzp()) {
                            zzem2.zzn(14);
                        }
                        if (zzd7 == 0 && zzem.zzp()) {
                            zzem2.zzn(14);
                        }
                    }
                    if (zzem.zzp()) {
                        if (i8 == 0) {
                            zzem2.zzn(5);
                            i11 = 0;
                            i8 = 0;
                        } else {
                            for (int i16 = 0; i16 < i7; i16++) {
                                if (zzem.zzp()) {
                                    zzem2.zzn(5);
                                }
                            }
                        }
                    }
                    i11 = 0;
                }
            }
            if (zzem.zzp()) {
                zzem2.zzn(5);
                if (i10 == 2) {
                    zzem2.zzn(4);
                    i10 = 2;
                }
                if (i10 >= 6) {
                    zzem2.zzn(2);
                }
                if (zzem.zzp()) {
                    zzem2.zzn(8);
                }
                if (i10 == 0 && zzem.zzp()) {
                    zzem2.zzn(8);
                }
                if (zzd5 < 3) {
                    zzem.zzm();
                }
            }
            if (i11 == 0 && i8 != 3) {
                zzem.zzm();
            }
            if (i11 == 2 && (i8 == 3 || zzem.zzp())) {
                zzem2.zzn(6);
            }
            str = (zzem.zzp() && zzem2.zzd(6) == 1 && zzem2.zzd(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i2 = i12;
            i4 = i14;
            i5 = i9;
            i6 = i7 * 256;
            i3 = i15;
        } else {
            zzem2.zzn(32);
            int zzd10 = zzem2.zzd(2);
            String str2 = zzd10 == 3 ? null : MimeTypes.AUDIO_AC3;
            int zzd11 = zzem2.zzd(6);
            int i17 = zzf[zzd11 / 2] * 1000;
            int zzf2 = zzf(zzd10, zzd11);
            zzem2.zzn(8);
            int zzd12 = zzem2.zzd(3);
            if (!((zzd12 & 1) == 0 || zzd12 == 1)) {
                zzem2.zzn(2);
            }
            if ((zzd12 & 4) != 0) {
                zzem2.zzn(2);
            }
            if (zzd12 == 2) {
                zzem2.zzn(2);
            }
            int i18 = zzd10 < 3 ? zzc[zzd10] : -1;
            i = zze[zzd12] + (zzem.zzp() ? 1 : 0);
            i2 = -1;
            str = str2;
            i3 = i17;
            i4 = zzf2;
            i5 = i18;
            i6 = 1536;
        }
        return new zzacs(str, i2, i, i5, i4, i6, i3, (zzact) null);
    }

    private static int zzf(int i, int i2) {
        int i3;
        if (i < 0 || i >= 3 || i2 < 0 || (i3 = i2 >> 1) >= 19) {
            return -1;
        }
        int i4 = zzc[i];
        if (i4 == 44100) {
            int i5 = zzg[i3] + (i2 & 1);
            return i5 + i5;
        }
        int i6 = zzf[i3];
        return i4 == 32000 ? i6 * 6 : i6 * 4;
    }
}
