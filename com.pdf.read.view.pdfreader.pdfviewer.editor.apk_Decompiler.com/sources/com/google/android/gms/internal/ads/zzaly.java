package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class zzaly implements zzakt {
    private final zzen zza = new zzen();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzaly(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        boolean z = false;
        if (size == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.zzc = bArr[24];
            this.zzd = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.zze = true == "Serif".equals(zzex.zzC(bArr, 43, bArr.length + -43)) ? C.SERIF_NAME : str;
            int i = bArr[25] * 20;
            this.zzg = i;
            z = (bArr[0] & 32) != 0 ? true : z;
            this.zzb = z;
            if (z) {
                this.zzf = Math.max(0.0f, Math.min(((float) ((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) / ((float) i), 0.95f));
            } else {
                this.zzf = 0.85f;
            }
        } else {
            this.zzc = 0;
            this.zzd = -1;
            this.zze = str;
            this.zzb = false;
            this.zzf = 0.85f;
            this.zzg = -1;
        }
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void zzc(android.text.SpannableStringBuilder r3, int r4, int r5, int r6, int r7, int r8) {
        /*
            if (r4 == r5) goto L_0x002d
            r5 = r8 | 33
            r8 = r4 & 1
            r0 = r4 & 2
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L_0x0018
            if (r0 == 0) goto L_0x0013
            r0 = 3
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r0, r3, r6, r7, r5)
            goto L_0x001e
        L_0x0013:
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r2, r3, r6, r7, r5)
        L_0x0016:
            r2 = r1
            goto L_0x001e
        L_0x0018:
            if (r0 == 0) goto L_0x0016
            r0 = 2
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r0, r3, r6, r7, r5)
        L_0x001e:
            r4 = r4 & 4
            if (r4 != 0) goto L_0x002a
            if (r8 != 0) goto L_0x002d
            if (r2 != 0) goto L_0x002d
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r1, r3, r6, r7, r5)
            return
        L_0x002a:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO0(r3, r6, r7, r5)
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaly.zzc(android.text.SpannableStringBuilder, int, int, int, int, int):void");
    }

    public final void zza(byte[] bArr, int i, int i2, zzaks zzaks, zzdn zzdn) {
        String str;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6 = i;
        zzdn zzdn2 = zzdn;
        zzen zzen = this.zza;
        zzen.zzJ(bArr, i6 + i2);
        zzen.zzL(i6);
        boolean z2 = true;
        boolean z3 = false;
        int i7 = 2;
        zzdd.zzd(zzen.zza() >= 2);
        int zzq = zzen.zzq();
        if (zzq == 0) {
            str = "";
        } else {
            int zzc2 = zzen.zzc();
            Charset zzC = zzen.zzC();
            int zzc3 = zzen.zzc() - zzc2;
            if (zzC == null) {
                zzC = StandardCharsets.UTF_8;
            }
            str = zzen.zzB(zzq - zzc3, zzC);
        }
        if (str.isEmpty()) {
            zzdn2.zza(new zzakl(zzfyq.zzn(), C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int i8 = this.zzc;
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        zzc(spannableStringBuilder2, i8, 0, 0, spannableStringBuilder.length(), 16711680);
        int i9 = this.zzd;
        zzb(spannableStringBuilder2, i9, -1, 0, spannableStringBuilder.length(), 16711680);
        String str2 = this.zze;
        int length = spannableStringBuilder.length();
        if (str2 != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str2), 0, length, 16711713);
        }
        float f = this.zzf;
        while (zzen.zza() >= 8) {
            int zzc4 = zzen.zzc();
            int zzg2 = zzen.zzg();
            int zzg3 = zzen.zzg();
            if (zzg3 == 1937013100) {
                zzdd.zzd(zzen.zza() >= i7 ? z2 : z3);
                int zzq2 = zzen.zzq();
                int i10 = z3;
                while (i10 < zzq2) {
                    zzdd.zzd(zzen.zza() >= 12 ? z2 : z3);
                    int zzq3 = zzen.zzq();
                    int zzq4 = zzen.zzq();
                    zzen.zzM(i7);
                    int zzm = zzen.zzm();
                    zzen.zzM(z2 ? 1 : 0);
                    int zzg4 = zzen.zzg();
                    if (zzq4 > spannableStringBuilder.length()) {
                        i4 = zzq2;
                        zzea.zzf("Tx3gParser", C5436HISPj7KHQ7.BsUTWEAMAI(zzq4, spannableStringBuilder.length(), "Truncating styl end (", ") to cueText.length() (", ")."));
                        i5 = spannableStringBuilder.length();
                    } else {
                        i4 = zzq2;
                        i5 = zzq4;
                    }
                    if (zzq3 >= i5) {
                        zzea.zzf("Tx3gParser", C5436HISPj7KHQ7.BsUTWEAMAI(zzq3, i5, "Ignoring styl with start (", ") >= end (", ")."));
                    } else {
                        SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                        int i11 = zzq3;
                        int i12 = i5;
                        zzc(spannableStringBuilder3, zzm, i8, i11, i12, 0);
                        zzb(spannableStringBuilder3, zzg4, i9, i11, i12, 0);
                    }
                    i10++;
                    zzq2 = i4;
                    z2 = true;
                    z3 = false;
                    i7 = 2;
                    zzdn zzdn3 = zzdn;
                }
                z = z2;
                i3 = i7;
            } else {
                z = z2;
                if (zzg3 != 1952608120 || !this.zzb) {
                    i3 = 2;
                } else {
                    i3 = 2;
                    zzdd.zzd(zzen.zza() >= 2 ? z : false);
                    int i13 = this.zzg;
                    String str3 = zzex.zza;
                    f = Math.max(0.0f, Math.min(((float) zzen.zzq()) / ((float) i13), 0.95f));
                }
            }
            zzen.zzL(zzc4 + zzg2);
            z2 = z;
            i7 = i3;
            z3 = false;
            zzdn zzdn4 = zzdn;
        }
        zzcs zzcs = new zzcs();
        zzcs.zzl(spannableStringBuilder);
        zzcs.zze(f, 0);
        zzcs.zzf(0);
        zzdn.zza(new zzakl(zzfyq.zzo(zzcs.zzq()), C.TIME_UNSET, C.TIME_UNSET));
    }
}
