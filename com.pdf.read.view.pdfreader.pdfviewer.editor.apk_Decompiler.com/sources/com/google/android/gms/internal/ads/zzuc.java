package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class zzuc {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzti zza() throws zztw {
        List zzd = zzd(MimeTypes.AUDIO_RAW, false, false);
        if (zzd.isEmpty()) {
            return null;
        }
        return (zzti) zzd.get(0);
    }

    @Nullable
    public static String zzb(zzz zzz) {
        Pair zza2;
        String str = zzz.zzo;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if ("video/dolby-vision".equals(str) && (zza2 = zzdk.zza(zzz)) != null) {
            int intValue = ((Integer) zza2.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return MimeTypes.VIDEO_H265;
            }
            if (intValue == 512) {
                return MimeTypes.VIDEO_H264;
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if (!"video/mv-hevc".equals(str)) {
            return null;
        }
        return MimeTypes.VIDEO_H265;
    }

    public static List zzc(zztr zztr, zzz zzz, boolean z, boolean z2) throws zztw {
        String zzb2 = zzb(zzz);
        return zzb2 == null ? zzfyq.zzn() : zztr.zza(zzb2, z, z2);
    }

    public static synchronized List zzd(String str, boolean z, boolean z2) throws zztw {
        synchronized (zzuc.class) {
            try {
                zztv zztv = new zztv(str, z, z2);
                HashMap hashMap = zzb;
                List list = (List) hashMap.get(zztv);
                if (list != null) {
                    return list;
                }
                ArrayList zzg = zzg(zztv, new zztz(z, z2, str.equals("video/mv-hevc")));
                if (z) {
                    zzg.isEmpty();
                }
                if (MimeTypes.AUDIO_RAW.equals(str)) {
                    zzh(zzg, new zztt());
                }
                if (Build.VERSION.SDK_INT < 32 && zzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzti) zzg.get(0)).zza)) {
                    zzg.add((zzti) zzg.remove(0));
                }
                zzfyq zzl = zzfyq.zzl(zzg);
                hashMap.put(zztv, zzl);
                return zzl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static List zze(zztr zztr, zzz zzz, boolean z, boolean z2) throws zztw {
        List zza2 = zztr.zza(zzz.zzo, z, z2);
        List zzc = zzc(zztr, zzz, z, z2);
        int i = zzfyq.zzd;
        zzfyn zzfyn = new zzfyn();
        zzfyn.zzh(zza2);
        zzfyn.zzh(zzc);
        return zzfyn.zzi();
    }

    @CheckResult
    public static List zzf(List list, zzz zzz) {
        ArrayList arrayList = new ArrayList(list);
        zzh(arrayList, new zztu(zzz));
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        r2 = new java.lang.StringBuilder();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x018e, code lost:
        r3 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:?, code lost:
        r2.append(r3);
        r2.append(".secure");
        r5.add(com.google.android.gms.internal.ads.zzti.zzd(r2.toString(), r15, r4, r9, r0, r20, r1, false, true));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01aa, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r12.endsWith(".secure") == false) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.ArrayList zzg(com.google.android.gms.internal.ads.zztv r23, com.google.android.gms.internal.ads.zztx r24) throws com.google.android.gms.internal.ads.zztw {
        /*
            r0 = r23
            r1 = r24
            java.lang.String r2 = "secure-playback"
            java.lang.String r3 = "tunneled-playback"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            r5.<init>()     // Catch:{ Exception -> 0x0033 }
            java.lang.String r15 = r0.zza     // Catch:{ Exception -> 0x0033 }
            int r14 = r24.zza()     // Catch:{ Exception -> 0x0033 }
            boolean r16 = r24.zze()     // Catch:{ Exception -> 0x0033 }
            r17 = 0
            r13 = r17
        L_0x001b:
            if (r13 >= r14) goto L_0x01df
            android.media.MediaCodecInfo r6 = r1.zzb(r13)     // Catch:{ Exception -> 0x0033 }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0033 }
            r8 = 29
            if (r7 < r8) goto L_0x0036
            boolean r7 = r6.isAlias()     // Catch:{ Exception -> 0x0033 }
            if (r7 == 0) goto L_0x0036
        L_0x002d:
            r22 = r13
            r18 = r14
            goto L_0x01d5
        L_0x0033:
            r0 = move-exception
            goto L_0x01e0
        L_0x0036:
            java.lang.String r12 = r6.getName()     // Catch:{ Exception -> 0x0033 }
            boolean r7 = r6.isEncoder()     // Catch:{ Exception -> 0x0033 }
            if (r7 != 0) goto L_0x002d
            java.lang.String r7 = ".secure"
            if (r16 != 0) goto L_0x004a
            boolean r9 = r12.endsWith(r7)     // Catch:{ Exception -> 0x0033 }
            if (r9 != 0) goto L_0x002d
        L_0x004a:
            java.lang.String[] r9 = r6.getSupportedTypes()     // Catch:{ Exception -> 0x0033 }
            int r10 = r9.length     // Catch:{ Exception -> 0x0033 }
            r11 = r17
        L_0x0051:
            if (r11 >= r10) goto L_0x0060
            r4 = r9[r11]     // Catch:{ Exception -> 0x0033 }
            boolean r18 = r4.equalsIgnoreCase(r15)     // Catch:{ Exception -> 0x0033 }
            if (r18 == 0) goto L_0x005d
            goto L_0x00dd
        L_0x005d:
            int r11 = r11 + 1
            goto L_0x0051
        L_0x0060:
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r15.equals(r4)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x008a
            java.lang.String r4 = "OMX.MS.HEVCDV.Decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x0074
            java.lang.String r4 = "video/hevcdv"
            goto L_0x00dd
        L_0x0074:
            java.lang.String r4 = "OMX.RTK.video.decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 != 0) goto L_0x0087
            java.lang.String r4 = "OMX.realtek.video.decoder.tunneled"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x0085
            goto L_0x0087
        L_0x0085:
            r4 = 0
            goto L_0x00dd
        L_0x0087:
            java.lang.String r4 = "video/dv_hevc"
            goto L_0x00dd
        L_0x008a:
            java.lang.String r4 = "video/mv-hevc"
            boolean r4 = r15.equals(r4)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x00a5
            java.lang.String r4 = "c2.qti.mvhevc.decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 != 0) goto L_0x00a2
            java.lang.String r4 = "c2.qti.mvhevc.decoder.secure"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x0085
        L_0x00a2:
            java.lang.String r4 = "video/x-mvhevc"
            goto L_0x00dd
        L_0x00a5:
            java.lang.String r4 = "audio/alac"
            boolean r4 = r15.equals(r4)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x00b8
            java.lang.String r4 = "OMX.lge.alac.decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x00b8
            java.lang.String r4 = "audio/x-lg-alac"
            goto L_0x00dd
        L_0x00b8:
            java.lang.String r4 = "audio/flac"
            boolean r4 = r15.equals(r4)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x00cb
            java.lang.String r4 = "OMX.lge.flac.decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x00cb
            java.lang.String r4 = "audio/x-lg-flac"
            goto L_0x00dd
        L_0x00cb:
            java.lang.String r4 = "audio/ac3"
            boolean r4 = r15.equals(r4)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x0085
            java.lang.String r4 = "OMX.lge.ac3.decoder"
            boolean r4 = r4.equals(r12)     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x0085
            java.lang.String r4 = "audio/lg-ac3"
        L_0x00dd:
            if (r4 == 0) goto L_0x002d
            android.media.MediaCodecInfo$CodecCapabilities r9 = r6.getCapabilitiesForType(r4)     // Catch:{ Exception -> 0x0114 }
            boolean r10 = r1.zzd(r3, r4, r9)     // Catch:{ Exception -> 0x0114 }
            boolean r11 = r1.zzc(r3, r4, r9)     // Catch:{ Exception -> 0x0114 }
            boolean r8 = r0.zzc     // Catch:{ Exception -> 0x0114 }
            if (r8 != 0) goto L_0x00f2
            if (r11 != 0) goto L_0x002d
            goto L_0x00f6
        L_0x00f2:
            if (r10 != 0) goto L_0x00f6
            goto L_0x002d
        L_0x00f6:
            boolean r8 = r1.zzd(r2, r4, r9)     // Catch:{ Exception -> 0x0114 }
            boolean r10 = r1.zzc(r2, r4, r9)     // Catch:{ Exception -> 0x0114 }
            boolean r11 = r0.zzb     // Catch:{ Exception -> 0x0114 }
            if (r11 != 0) goto L_0x0104
            if (r10 != 0) goto L_0x002d
        L_0x0104:
            if (r11 == 0) goto L_0x0109
            if (r8 == 0) goto L_0x002d
            r8 = 1
        L_0x0109:
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0114 }
            r0 = 29
            if (r10 < r0) goto L_0x0118
            boolean r0 = r6.isHardwareAccelerated()     // Catch:{ Exception -> 0x0114 }
            goto L_0x0122
        L_0x0114:
            r0 = move-exception
            r1 = r12
            goto L_0x01b1
        L_0x0118:
            boolean r0 = zzi(r6, r15)     // Catch:{ Exception -> 0x0114 }
            if (r0 != 0) goto L_0x0120
            r0 = 1
            goto L_0x0122
        L_0x0120:
            r0 = r17
        L_0x0122:
            boolean r20 = zzi(r6, r15)     // Catch:{ Exception -> 0x0114 }
            r1 = 29
            if (r10 < r1) goto L_0x012f
            boolean r1 = r6.isVendor()     // Catch:{ Exception -> 0x0114 }
            goto L_0x0153
        L_0x012f:
            java.lang.String r1 = r6.getName()     // Catch:{ Exception -> 0x0114 }
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfuv.zza(r1)     // Catch:{ Exception -> 0x0114 }
            java.lang.String r6 = "omx.google."
            boolean r6 = r1.startsWith(r6)     // Catch:{ Exception -> 0x0114 }
            if (r6 != 0) goto L_0x0151
            java.lang.String r6 = "c2.android."
            boolean r6 = r1.startsWith(r6)     // Catch:{ Exception -> 0x0114 }
            if (r6 != 0) goto L_0x0151
            java.lang.String r6 = "c2.google."
            boolean r1 = r1.startsWith(r6)     // Catch:{ Exception -> 0x0114 }
            if (r1 != 0) goto L_0x0151
            r1 = 1
            goto L_0x0153
        L_0x0151:
            r1 = r17
        L_0x0153:
            if (r16 == 0) goto L_0x0159
            if (r11 == r8) goto L_0x015e
            r10 = 1
            goto L_0x015a
        L_0x0159:
            r10 = r8
        L_0x015a:
            if (r16 != 0) goto L_0x017f
            if (r11 != 0) goto L_0x017f
        L_0x015e:
            r18 = 0
            r19 = 0
            r6 = r12
            r7 = r15
            r8 = r4
            r10 = r0
            r11 = r20
            r21 = r12
            r12 = r1
            r22 = r13
            r13 = r18
            r18 = r14
            r14 = r19
            com.google.android.gms.internal.ads.zzti r0 = com.google.android.gms.internal.ads.zzti.zzd(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x017b }
            r5.add(r0)     // Catch:{ Exception -> 0x017b }
            goto L_0x01d5
        L_0x017b:
            r0 = move-exception
            r1 = r21
            goto L_0x01b1
        L_0x017f:
            r21 = r12
            r22 = r13
            r18 = r14
            if (r16 != 0) goto L_0x01d5
            if (r10 == 0) goto L_0x01d5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01ad }
            r2.<init>()     // Catch:{ Exception -> 0x01ad }
            r3 = r21
            r2.append(r3)     // Catch:{ Exception -> 0x01aa }
            r2.append(r7)     // Catch:{ Exception -> 0x01aa }
            java.lang.String r6 = r2.toString()     // Catch:{ Exception -> 0x01aa }
            r13 = 0
            r14 = 1
            r7 = r15
            r8 = r4
            r10 = r0
            r11 = r20
            r12 = r1
            com.google.android.gms.internal.ads.zzti r0 = com.google.android.gms.internal.ads.zzti.zzd(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x01aa }
            r5.add(r0)     // Catch:{ Exception -> 0x01aa }
            goto L_0x01df
        L_0x01aa:
            r0 = move-exception
        L_0x01ab:
            r1 = r3
            goto L_0x01b1
        L_0x01ad:
            r0 = move-exception
            r3 = r21
            goto L_0x01ab
        L_0x01b1:
            java.lang.String r2 = "MediaCodecUtil"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0033 }
            r3.<init>()     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = "Failed to query codec "
            r3.append(r5)     // Catch:{ Exception -> 0x0033 }
            r3.append(r1)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r1 = " ("
            r3.append(r1)     // Catch:{ Exception -> 0x0033 }
            r3.append(r4)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r1 = ")"
            r3.append(r1)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x0033 }
            com.google.android.gms.internal.ads.zzea.zzc(r2, r1)     // Catch:{ Exception -> 0x0033 }
            throw r0     // Catch:{ Exception -> 0x0033 }
        L_0x01d5:
            int r13 = r22 + 1
            r0 = r23
            r1 = r24
            r14 = r18
            goto L_0x001b
        L_0x01df:
            return r5
        L_0x01e0:
            com.google.android.gms.internal.ads.zztw r1 = new com.google.android.gms.internal.ads.zztw
            r2 = 0
            r1.<init>(r0, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuc.zzg(com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zztx):java.util.ArrayList");
    }

    private static void zzh(List list, zzua zzua) {
        Collections.sort(list, new zzts(zzua));
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzay.zzh(str)) {
            return true;
        }
        String zza2 = zzfuv.zza(mediaCodecInfo.getName());
        if (zza2.startsWith("arc.")) {
            return false;
        }
        if (zza2.startsWith("omx.google.") || zza2.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((zza2.startsWith("omx.sec.") && zza2.contains(".sw.")) || zza2.equals("omx.qcom.video.decoder.hevcswvdec") || zza2.startsWith("c2.android.") || zza2.startsWith("c2.google.")) {
            return true;
        }
        if (!zza2.startsWith("omx.")) {
            return !zza2.startsWith("c2.");
        }
        return false;
    }
}
