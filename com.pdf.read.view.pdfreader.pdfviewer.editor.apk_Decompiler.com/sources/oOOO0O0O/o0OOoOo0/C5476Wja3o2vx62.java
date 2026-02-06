package oOOO0O0O.o0OoooO0;

import com.google.android.play.core.install.InstallState;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o0OoooO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5476Wja3o2vx62 extends InstallState {
    private final int zza;
    private final long zzb;
    private final long zzc;
    private final int zzd;
    private final String zze;

    public C5476Wja3o2vx62(int i, long j, long j2, int i2, String str) {
        this.zza = i;
        this.zzb = j;
        this.zzc = j2;
        this.zzd = i2;
        if (str != null) {
            this.zze = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final int HISPj7KHQ7() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.zza == ((C5476Wja3o2vx62) installState).zza) {
                C5476Wja3o2vx62 wja3o2vx62 = (C5476Wja3o2vx62) installState;
                return this.zzb == wja3o2vx62.zzb && this.zzc == wja3o2vx62.zzc && this.zzd == wja3o2vx62.zzd && this.zze.equals(wja3o2vx62.zze);
            }
        }
    }

    public final int hashCode() {
        long j = this.zzb;
        long j2 = this.zzc;
        return ((((((((this.zza ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.zzd) * 1000003) ^ this.zze.hashCode();
    }

    public final String toString() {
        int i = this.zza;
        long j = this.zzb;
        long j2 = this.zzc;
        int i2 = this.zzd;
        String str = this.zze;
        StringBuilder sb = new StringBuilder("InstallState{installStatus=");
        sb.append(i);
        sb.append(", bytesDownloaded=");
        sb.append(j);
        OooOOO0.OooOOo(sb, ", totalBytesToDownload=", j2, ", installErrorCode=");
        sb.append(i2);
        sb.append(", packageName=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
