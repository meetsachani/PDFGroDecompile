package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzk {
    public static final zzk zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    @Nullable
    public final byte[] zze;
    public final int zzf;
    public final int zzg;
    private int zzh;

    static {
        zzi zzi = new zzi();
        zzi.zzc(1);
        zzi.zzb(2);
        zzi.zzd(3);
        zza = zzi.zzg();
        zzi zzi2 = new zzi();
        zzi2.zzc(1);
        zzi2.zzb(1);
        zzi2.zzd(2);
        zzi2.zzg();
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ zzk(int i, int i2, int i3, byte[] bArr, int i4, int i5, zzj zzj) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = bArr;
        this.zzf = i4;
        this.zzg = i5;
    }

    public static int zza(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int zzb(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        r1 = r5.zzd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0023, code lost:
        r1 = r5.zzg;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002b, code lost:
        r5 = r5.zzf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0012, code lost:
        r1 = r5.zzc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean zzg(@androidx.annotation.Nullable com.google.android.gms.internal.ads.zzk r5) {
        /*
            r0 = 1
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r5.zzb
            r2 = 2
            r3 = -1
            r4 = 0
            if (r1 == r3) goto L_0x0012
            if (r1 == r0) goto L_0x0012
            if (r1 != r2) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r0 = r4
            goto L_0x0032
        L_0x0012:
            int r1 = r5.zzc
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
        L_0x0018:
            int r1 = r5.zzd
            if (r1 == r3) goto L_0x001f
            r2 = 3
            if (r1 != r2) goto L_0x0010
        L_0x001f:
            byte[] r1 = r5.zze
            if (r1 != 0) goto L_0x0010
            int r1 = r5.zzg
            r2 = 8
            if (r1 == r3) goto L_0x002b
            if (r1 != r2) goto L_0x0010
        L_0x002b:
            int r5 = r5.zzf
            if (r5 == r3) goto L_0x0032
            if (r5 == r2) goto L_0x0032
            goto L_0x0010
        L_0x0032:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzk.zzg(com.google.android.gms.internal.ads.zzk):boolean");
    }

    private static String zzh(int i) {
        return i != -1 ? i != 1 ? i != 2 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    private static String zzi(int i) {
        return i != -1 ? i != 6 ? i != 1 ? i != 2 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    private static String zzj(int i) {
        return i != -1 ? i != 10 ? i != 1 ? i != 2 ? i != 3 ? i != 6 ? i != 7 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzk.class == obj.getClass()) {
            zzk zzk = (zzk) obj;
            return this.zzb == zzk.zzb && this.zzc == zzk.zzc && this.zzd == zzk.zzd && Arrays.equals(this.zze, zzk.zze) && this.zzf == zzk.zzf && this.zzg == zzk.zzg;
        }
    }

    public final int hashCode() {
        int i = this.zzh;
        if (i != 0) {
            return i;
        }
        int i2 = this.zzd;
        int hashCode = ((((Arrays.hashCode(this.zze) + ((((((this.zzb + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.zzc) * 31) + i2) * 31)) * 31) + this.zzf) * 31) + this.zzg;
        this.zzh = hashCode;
        return hashCode;
    }

    public final String toString() {
        int i = this.zzf;
        int i2 = this.zzd;
        int i3 = this.zzc;
        String zzi = zzi(this.zzb);
        String zzh2 = zzh(i3);
        String zzj = zzj(i2);
        String str = "NA";
        String DxDJysLV5r = i != -1 ? OooOOO0.DxDJysLV5r(i, "bit Luma") : str;
        int i4 = this.zzg;
        if (i4 != -1) {
            str = OooOOO0.DxDJysLV5r(i4, "bit Chroma");
        }
        boolean z = this.zze != null;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("ColorInfo(", zzi, ", ", zzh2, ", ");
        OooO0oo.append(zzj);
        OooO0oo.append(", ");
        OooO0oo.append(z);
        OooO0oo.append(", ");
        return OooOOO0.OooO0Oo(OooO0oo, DxDJysLV5r, ", ", str, ")");
    }

    public final zzi zzc() {
        return new zzi(this, (zzj) null);
    }

    public final String zzd() {
        String str;
        String str2;
        if (zzf()) {
            String zzi = zzi(this.zzb);
            String zzh2 = zzh(this.zzc);
            String zzj = zzj(this.zzd);
            String str3 = zzex.zza;
            Locale locale = Locale.US;
            str = zzi + RemoteSettings.FORWARD_SLASH_STRING + zzh2 + RemoteSettings.FORWARD_SLASH_STRING + zzj;
        } else {
            str = "NA/NA/NA";
        }
        if (zze()) {
            str2 = this.zzf + RemoteSettings.FORWARD_SLASH_STRING + this.zzg;
        } else {
            str2 = "NA/NA";
        }
        return C0810OooO0o.OooO0oo(str, RemoteSettings.FORWARD_SLASH_STRING, str2);
    }

    public final boolean zze() {
        return (this.zzf == -1 || this.zzg == -1) ? false : true;
    }

    public final boolean zzf() {
        return (this.zzb == -1 || this.zzc == -1 || this.zzd == -1) ? false : true;
    }
}
