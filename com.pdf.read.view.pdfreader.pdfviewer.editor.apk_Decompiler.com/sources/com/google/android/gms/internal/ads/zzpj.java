package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00O00o.C1938OooO;

public final class zzpj {
    public static final zzpj zza = new zzpj(zzfyq.zzo(zzpi.zza));
    static final zzfyt zzb;
    private static final zzfyq zzc = zzfyq.zzq(2, 5, 6);
    private final SparseArray zzd = new SparseArray();
    private final int zze;

    static {
        zzfys zzfys = new zzfys();
        zzfys.zza(5, 6);
        zzfys.zza(17, 6);
        zzfys.zza(7, 6);
        zzfys.zza(30, 10);
        zzfys.zza(18, 6);
        zzfys.zza(6, 8);
        zzfys.zza(8, 8);
        zzfys.zza(14, 8);
        zzb = zzfys.zzc();
    }

    private zzpj(List list) {
        for (int i = 0; i < list.size(); i++) {
            zzpi zzpi = (zzpi) list.get(i);
            this.zzd.put(zzpi.zzb, zzpi);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzd.size(); i3++) {
            i2 = Math.max(i2, ((zzpi) this.zzd.valueAt(i3)).zzc);
        }
        this.zze = i2;
    }

    @Nullable
    public static Uri zza() {
        if (zzf()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public static zzpj zzc(Context context, zze zze2, @Nullable zzpp zzpp) {
        return zzd(context, context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zze2, zzpp);
    }

    public static zzpj zzd(Context context, @Nullable Intent intent, zze zze2, @Nullable zzpp zzpp) {
        AudioManager zzc2 = zzcj.zzc(context);
        if (zzpp == null) {
            zzpp zzpp2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                List OooO0oo = zzc2.getAudioDevicesForAttributes(zze2.zza().zza);
                if (!OooO0oo.isEmpty()) {
                    zzpp2 = new zzpp((AudioDeviceInfo) OooO0oo.get(0));
                }
            }
            zzpp = zzpp2;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 33 || (!zzex.zzN(context) && !zzex.zzJ(context))) {
            AudioDeviceInfo[] devices = zzpp == null ? zzc2.getDevices(2) : new AudioDeviceInfo[]{zzpp.zza};
            zzfyu zzfyu = new zzfyu();
            zzfyu.zzg(8, 7);
            if (i >= 31) {
                zzfyu.zzg(26, 27);
            }
            if (i >= 33) {
                zzfyu.zzf(30);
            }
            zzfyv zzi = zzfyu.zzi();
            for (AudioDeviceInfo type : devices) {
                if (zzi.contains(Integer.valueOf(type.getType()))) {
                    return zza;
                }
            }
            zzfyu zzfyu2 = new zzfyu();
            zzfyu2.zzf(2);
            if (Build.VERSION.SDK_INT < 29 || (!zzex.zzN(context) && !zzex.zzJ(context))) {
                ContentResolver contentResolver = context.getContentResolver();
                boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
                if ((z || zzf()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    zzfyu2.zzh(zzc);
                }
                if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
                    return new zzpj(zze(zzgbt.zzi(zzfyu2.zzi()), 10));
                }
                int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
                if (intArrayExtra != null) {
                    zzfyu2.zzh(zzgbt.zzh(intArrayExtra));
                }
                return new zzpj(zze(zzgbt.zzi(zzfyu2.zzi()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
            }
            int i2 = zzfyq.zzd;
            zzfyn zzfyn = new zzfyn();
            zzgaw zze3 = zzb.keySet().iterator();
            while (zze3.hasNext()) {
                Integer num = (Integer) zze3.next();
                int intValue = num.intValue();
                if (Build.VERSION.SDK_INT >= zzex.zzh(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), zze2.zza().zza)) {
                    zzfyn.zzf(num);
                }
            }
            zzfyn.zzf(2);
            zzfyu2.zzh(zzfyn.zzi());
            return new zzpj(zze(zzgbt.zzi(zzfyu2.zzi()), 10));
        }
        List OooOOOO = zzc2.getDirectProfilesForAttributes(zze2.zza().zza);
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(zzgbt.zzh(12)));
        for (int i3 = 0; i3 < OooOOOO.size(); i3++) {
            AudioProfile BsUTWEAMAI = C1938OooO.BsUTWEAMAI(OooOOOO.get(i3));
            if (BsUTWEAMAI.getEncapsulationType() != 1) {
                int OooOOoo = BsUTWEAMAI.getFormat();
                if (zzex.zzK(OooOOoo) || zzb.containsKey(Integer.valueOf(OooOOoo))) {
                    Integer valueOf = Integer.valueOf(OooOOoo);
                    if (hashMap.containsKey(valueOf)) {
                        Set set = (Set) hashMap.get(valueOf);
                        set.getClass();
                        set.addAll(zzgbt.zzh(BsUTWEAMAI.getChannelMasks()));
                    } else {
                        hashMap.put(valueOf, new HashSet(zzgbt.zzh(BsUTWEAMAI.getChannelMasks())));
                    }
                }
            }
        }
        int i4 = zzfyq.zzd;
        zzfyn zzfyn2 = new zzfyn();
        for (Map.Entry entry : hashMap.entrySet()) {
            zzfyn2.zzf(new zzpi(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new zzpj(zzfyn2.zzi());
    }

    private static zzfyq zze(@Nullable int[] iArr, int i) {
        int i2 = zzfyq.zzd;
        zzfyn zzfyn = new zzfyn();
        for (int zzpi : iArr) {
            zzfyn.zzf(new zzpi(zzpi, i));
        }
        return zzfyn.zzi();
    }

    private static boolean zzf() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r1.contentEquals(r3) != false) goto L_0x0040;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(@androidx.annotation.Nullable java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r9 instanceof com.google.android.gms.internal.ads.zzpj
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.gms.internal.ads.zzpj r9 = (com.google.android.gms.internal.ads.zzpj) r9
            android.util.SparseArray r1 = r8.zzd
            android.util.SparseArray r3 = r9.zzd
            java.lang.String r4 = com.google.android.gms.internal.ads.zzex.zza
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r4 < r5) goto L_0x001f
            boolean r1 = r1.contentEquals(r3)
            if (r1 == 0) goto L_0x0047
            goto L_0x0040
        L_0x001f:
            int r4 = r1.size()
            int r5 = r3.size()
            if (r4 != r5) goto L_0x0047
            r5 = r2
        L_0x002a:
            if (r5 >= r4) goto L_0x0040
            int r6 = r1.keyAt(r5)
            java.lang.Object r7 = r1.valueAt(r5)
            java.lang.Object r6 = r3.get(r6)
            boolean r6 = java.util.Objects.equals(r7, r6)
            if (r6 == 0) goto L_0x0047
            int r5 = r5 + r0
            goto L_0x002a
        L_0x0040:
            int r1 = r8.zze
            int r9 = r9.zze
            if (r1 != r9) goto L_0x0047
            return r0
        L_0x0047:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpj.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i;
        String str = zzex.zza;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzd;
        if (i2 >= 31) {
            i = sparseArray.contentHashCode();
        } else {
            int i3 = 17;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int keyAt = sparseArray.keyAt(i4);
                i3 = Objects.hashCode(sparseArray.valueAt(i4)) + ((keyAt + (i3 * 31)) * 31);
            }
            i = i3;
        }
        return (i * 31) + this.zze;
    }

    public final String toString() {
        String obj = this.zzd.toString();
        return "AudioCapabilities[maxChannelCount=" + this.zze + ", audioProfiles=" + obj + d9.i.e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0044, code lost:
        if (com.google.android.gms.internal.ads.zzex.zzH(r9.zzd, 30) == false) goto L_0x0038;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair zzb(com.google.android.gms.internal.ads.zzz r10, com.google.android.gms.internal.ads.zze r11) {
        /*
            r9 = this;
            java.lang.String r0 = r10.zzo
            r0.getClass()
            java.lang.String r1 = r10.zzk
            int r1 = com.google.android.gms.internal.ads.zzay.zza(r0, r1)
            com.google.android.gms.internal.ads.zzfyt r2 = zzb
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L_0x0019
            goto L_0x00ad
        L_0x0019:
            r2 = 7
            r3 = 8
            r4 = 6
            r5 = 18
            if (r1 != r5) goto L_0x002c
            android.util.SparseArray r1 = r9.zzd
            boolean r1 = com.google.android.gms.internal.ads.zzex.zzH(r1, r5)
            if (r1 != 0) goto L_0x002b
            r1 = r4
            goto L_0x0047
        L_0x002b:
            r1 = r5
        L_0x002c:
            if (r1 != r3) goto L_0x003a
            android.util.SparseArray r1 = r9.zzd
            boolean r1 = com.google.android.gms.internal.ads.zzex.zzH(r1, r3)
            if (r1 == 0) goto L_0x0038
            r1 = r3
            goto L_0x003a
        L_0x0038:
            r1 = r2
            goto L_0x0047
        L_0x003a:
            r6 = 30
            if (r1 != r6) goto L_0x0047
            android.util.SparseArray r7 = r9.zzd
            boolean r6 = com.google.android.gms.internal.ads.zzex.zzH(r7, r6)
            if (r6 != 0) goto L_0x0047
            goto L_0x0038
        L_0x0047:
            android.util.SparseArray r6 = r9.zzd
            boolean r7 = com.google.android.gms.internal.ads.zzex.zzH(r6, r1)
            if (r7 == 0) goto L_0x00ad
            java.lang.Object r6 = r6.get(r1)
            com.google.android.gms.internal.ads.zzpi r6 = (com.google.android.gms.internal.ads.zzpi) r6
            r6.getClass()
            int r7 = r10.zzG
            r8 = -1
            if (r7 == r8) goto L_0x007a
            if (r1 != r5) goto L_0x0060
            goto L_0x007a
        L_0x0060:
            java.lang.String r10 = "audio/vnd.dts.uhd;profile=p2"
            boolean r10 = r0.equals(r10)
            if (r10 == 0) goto L_0x0073
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 33
            if (r10 >= r11) goto L_0x0073
            r10 = 10
            if (r7 <= r10) goto L_0x0085
            goto L_0x00ad
        L_0x0073:
            boolean r10 = r6.zzb(r7)
            if (r10 != 0) goto L_0x0085
            goto L_0x00ad
        L_0x007a:
            int r10 = r10.zzH
            if (r10 != r8) goto L_0x0081
            r10 = 48000(0xbb80, float:6.7262E-41)
        L_0x0081:
            int r7 = r6.zza(r10, r11)
        L_0x0085:
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 28
            if (r10 > r11) goto L_0x0099
            if (r7 != r2) goto L_0x008e
            goto L_0x009a
        L_0x008e:
            r10 = 3
            if (r7 == r10) goto L_0x0097
            r10 = 4
            if (r7 == r10) goto L_0x0097
            r10 = 5
            if (r7 != r10) goto L_0x0099
        L_0x0097:
            r3 = r4
            goto L_0x009a
        L_0x0099:
            r3 = r7
        L_0x009a:
            int r10 = com.google.android.gms.internal.ads.zzex.zzi(r3)
            if (r10 == 0) goto L_0x00ad
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            android.util.Pair r10 = android.util.Pair.create(r11, r10)
            return r10
        L_0x00ad:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpj.zzb(com.google.android.gms.internal.ads.zzz, com.google.android.gms.internal.ads.zze):android.util.Pair");
    }
}
