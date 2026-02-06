package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.Nullable;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class zzti {
    public final String zza;
    public final String zzb;
    public final String zzc;
    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzi;
    private int zzj = -1;
    private int zzk = -1;
    private float zzl = -3.4028235E38f;

    public zzti(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z;
        this.zze = z4;
        this.zzf = z6;
        this.zzh = z7;
        this.zzi = zzay.zzj(str2);
    }

    public static zzti zzd(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = codecCapabilities;
        boolean z7 = codecCapabilities2 != null && codecCapabilities2.isFeatureSupported("adaptive-playback");
        boolean z8 = codecCapabilities2 != null && codecCapabilities2.isFeatureSupported("tunneled-playback");
        boolean z9 = z5 || (codecCapabilities2 != null && codecCapabilities2.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities2 != null && codecCapabilities2.isFeatureSupported("detached-surface")) {
            String str4 = Build.MANUFACTURER;
            if (!str4.equals("Xiaomi") && !str4.equals("OPPO") && !str4.equals("realme")) {
                z6 = true;
                return new zzti(str, str2, str3, codecCapabilities, z, z2, z3, z7, z8, z9, z6);
            }
        }
        z6 = false;
        return new zzti(str, str2, str3, codecCapabilities, z, z2, z3, z7, z8, z9, z6);
    }

    private static Point zzj(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzex.zza;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzk(String str) {
        String str2 = zzex.zza;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("NoSupport [", str, "] [");
        OooOOO0.append(this.zza);
        OooOOO0.append(", ");
        zzea.zzb(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooOOO0.OooO0Oo(OooOOO0, this.zzb, "] [", str2, d9.i.e));
    }

    private static boolean zzl(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point zzj2 = zzj(videoCapabilities, i, i2);
        int i3 = zzj2.x;
        int i4 = zzj2.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double floor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, floor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
    }

    private final boolean zzm(zzz zzz, boolean z) {
        int i = zzuc.zza;
        Pair zza2 = zzdk.zza(zzz);
        String str = zzz.zzo;
        char c = 65535;
        if (str != null && str.equals("video/mv-hevc")) {
            String zze2 = zzay.zze(this.zzc);
            if (!zze2.equals("video/mv-hevc")) {
                if (zze2.equals(MimeTypes.VIDEO_H265)) {
                    String zzh2 = zzfv.zzh(zzz.zzr);
                    if (zzh2 == null) {
                        zza2 = null;
                    } else {
                        String trim = zzh2.trim();
                        String str2 = zzex.zza;
                        zza2 = zzdk.zzb(zzh2, trim.split("\\.", -1), zzz.zzE);
                    }
                }
            }
            return true;
        }
        if (zza2 != null) {
            int intValue = ((Integer) zza2.first).intValue();
            int intValue2 = ((Integer) zza2.second).intValue();
            if ("video/dolby-vision".equals(str)) {
                String str3 = this.zzb;
                int hashCode = str3.hashCode();
                if (hashCode != -1662735862) {
                    if (hashCode != -1662541442) {
                        if (hashCode == 1331836730 && str3.equals(MimeTypes.VIDEO_H264)) {
                            c = 0;
                        }
                    } else if (str3.equals(MimeTypes.VIDEO_H265)) {
                        c = 1;
                    }
                } else if (str3.equals("video/av01")) {
                    c = 2;
                }
                if (c == 0) {
                    intValue = 8;
                } else if (c == 1 || c == 2) {
                    intValue = 2;
                }
                intValue2 = 0;
            }
            if (!this.zzi) {
                if (intValue == 42) {
                    intValue = 42;
                }
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzi()) {
                if (codecProfileLevel.profile == intValue && (codecProfileLevel.level >= intValue2 || !z)) {
                    if (MimeTypes.VIDEO_H265.equals(this.zzb) && intValue == 2) {
                        String str4 = Build.DEVICE;
                        if (!"sailfish".equals(str4) && !"marlin".equals(str4)) {
                        }
                    }
                }
            }
            zzk(OooOOO0.OooO0O0("codec.profileLevel, ", zzz.zzk, ", ", this.zzc));
            return false;
        }
        return true;
    }

    private final boolean zzn(zzz zzz) {
        return !Objects.equals(zzz.zzo, MimeTypes.AUDIO_FLAC) || zzz.zzI != 22 || Build.VERSION.SDK_INT >= 34 || !this.zza.equals("c2.android.flac.decoder");
    }

    private final boolean zzo(zzz zzz) {
        String str = this.zzb;
        return str.equals(zzz.zzo) || str.equals(zzuc.zzb(zzz));
    }

    public final String toString() {
        return this.zza;
    }

    public final float zza(int i, int i2) {
        if (!this.zzi) {
            return -3.4028235E38f;
        }
        float f = this.zzl;
        if (f != -3.4028235E38f && this.zzj == i && this.zzk == i2) {
            return f;
        }
        float f2 = 1024.0f;
        if (!zzh(i, i2, 1024.0d)) {
            float f3 = 0.0f;
            while (true) {
                float f4 = f2 - f3;
                if (Math.abs(f4) <= 5.0f) {
                    break;
                }
                float f5 = (f4 / 2.0f) + f3;
                boolean zzh2 = zzh(i, i2, (double) f5);
                if (true == zzh2) {
                    f3 = f5;
                }
                if (true != zzh2) {
                    f2 = f5;
                }
            }
            f2 = f3;
        }
        this.zzl = f2;
        this.zzj = i;
        this.zzk = i2;
        return f2;
    }

    @Nullable
    public final Point zzb(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzj(videoCapabilities, i, i2);
    }

    public final zzie zzc(zzz zzz, zzz zzz2) {
        int i;
        int i2 = 2;
        boolean z = false;
        int i3 = true != Objects.equals(zzz.zzo, zzz2.zzo) ? 8 : 0;
        if (this.zzi) {
            if (zzz.zzA != zzz2.zzA) {
                i3 |= 1024;
            }
            if (!(zzz.zzv == zzz2.zzv && zzz.zzw == zzz2.zzw)) {
                z = true;
            }
            if (!this.zze && z) {
                i3 |= 512;
            }
            zzk zzk2 = zzz.zzE;
            if ((!zzk.zzg(zzk2) || !zzk.zzg(zzz2.zzE)) && !Objects.equals(zzk2, zzz2.zzE)) {
                i3 |= 2048;
            }
            String str = this.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzz.zzd(zzz2)) {
                i3 |= 2;
            }
            int i4 = zzz.zzx;
            if (i4 != -1 && (i = zzz.zzy) != -1 && i4 == zzz2.zzx && i == zzz2.zzy && z) {
                i3 |= 2;
            }
            if (i3 == 0) {
                if (true == zzz.zzd(zzz2)) {
                    i2 = 3;
                }
                return new zzie(str, zzz, zzz2, i2, 0);
            }
        } else {
            if (zzz.zzG != zzz2.zzG) {
                i3 |= 4096;
            }
            if (zzz.zzH != zzz2.zzH) {
                i3 |= 8192;
            }
            if (zzz.zzI != zzz2.zzI) {
                i3 |= 16384;
            }
            if (i3 == 0 && MimeTypes.AUDIO_AAC.equals(this.zzb)) {
                int i5 = zzuc.zza;
                Pair zza2 = zzdk.zza(zzz);
                Pair zza3 = zzdk.zza(zzz2);
                if (!(zza2 == null || zza3 == null)) {
                    int intValue = ((Integer) zza2.first).intValue();
                    int intValue2 = ((Integer) zza3.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new zzie(this.zza, zzz, zzz2, 3, 0);
                    }
                }
            }
            if (!zzz.zzd(zzz2)) {
                i3 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new zzie(this.zza, zzz, zzz2, 1, 0);
            }
        }
        return new zzie(this.zza, zzz, zzz2, 0, i3);
    }

    public final boolean zze(zzz zzz) {
        return zzo(zzz) && zzm(zzz, false) && zzn(zzz);
    }

    public final boolean zzf(zzz zzz) throws zztw {
        int i;
        if (!zzo(zzz) || !zzm(zzz, true) || !zzn(zzz)) {
            return false;
        }
        if (this.zzi) {
            int i2 = zzz.zzv;
            if (i2 <= 0 || (i = zzz.zzw) <= 0) {
                return true;
            }
            return zzh(i2, i, (double) zzz.zzz);
        }
        int i3 = zzz.zzH;
        if (i3 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzk("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzk("sampleRate.aCaps");
                return false;
            } else if (!audioCapabilities.isSampleRateSupported(i3)) {
                zzk(C2371HISPj7KHQ7.cWbN6pumKk(i3, "sampleRate.support, "));
                return false;
            }
        }
        int i4 = zzz.zzG;
        if (i4 == -1) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
        if (codecCapabilities2 == null) {
            zzk("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            zzk("channelCount.aCaps");
            return false;
        }
        String str = this.zza;
        String str2 = this.zzb;
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2)) {
            int i5 = MimeTypes.AUDIO_AC3.equals(str2) ? 6 : MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
            zzea.zzf(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i5 + d9.i.e);
            maxInputChannelCount = i5;
        }
        if (maxInputChannelCount >= i4) {
            return true;
        }
        zzk(C2371HISPj7KHQ7.cWbN6pumKk(i4, "channelCount.support, "));
        return false;
    }

    public final boolean zzg(zzz zzz) {
        if (this.zzi) {
            return this.zze;
        }
        int i = zzuc.zza;
        Pair zza2 = zzdk.zza(zzz);
        return zza2 != null && ((Integer) zza2.first).intValue() == 42;
    }

    public final boolean zzh(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzk("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzk("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int zza2 = zztk.zza(videoCapabilities, i, i2, d);
            if (zza2 != 2) {
                if (zza2 == 1) {
                    StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.cover, ", "x", "@");
                    BsUTWEAMAI.append(d);
                    zzk(BsUTWEAMAI.toString());
                    return false;
                }
            }
            return true;
        }
        if (!zzl(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.zza;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && zzl(videoCapabilities, i2, i, d)) {
                    StringBuilder BsUTWEAMAI2 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.rotated, ", "x", "@");
                    BsUTWEAMAI2.append(d);
                    String sb = BsUTWEAMAI2.toString();
                    zzea.zzb(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, OooOOO0.OooO0Oo(OooOOO0.OooO0oo("AssumedSupport [", sb, "] [", str, ", "), this.zzb, "] [", zzex.zza, d9.i.e));
                }
            }
            StringBuilder BsUTWEAMAI3 = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "sizeAndRate.support, ", "x", "@");
            BsUTWEAMAI3.append(d);
            zzk(BsUTWEAMAI3.toString());
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.profileLevels;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.media.MediaCodecInfo.CodecProfileLevel[] zzi() {
        /*
            r1 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r1.zzd
            if (r0 == 0) goto L_0x0008
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = r0.profileLevels
            if (r0 != 0) goto L_0x000b
        L_0x0008:
            r0 = 0
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = new android.media.MediaCodecInfo.CodecProfileLevel[r0]
        L_0x000b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzti.zzi():android.media.MediaCodecInfo$CodecProfileLevel[]");
    }
}
