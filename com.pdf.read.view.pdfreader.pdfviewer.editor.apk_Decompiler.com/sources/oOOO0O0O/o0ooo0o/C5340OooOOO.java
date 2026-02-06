package oOOO0O0O.o0Ooo0O;

/* renamed from: oOOO0O0O.o0Ooo0O.OooOOO  reason: case insensitive filesystem */
public final class C5340OooOOO {
    private final int zza;
    private final boolean zzb;

    public C5340OooOOO(int i, boolean z) {
        this.zza = i;
        this.zzb = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.zzb;
    }

    public final int Wja3o2vx62() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5340OooOOO) {
            C5340OooOOO oooOOO = (C5340OooOOO) obj;
            return this.zza == oooOOO.zza && this.zzb == oooOOO.zzb;
        }
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231);
    }

    public final String toString() {
        int i = this.zza;
        boolean z = this.zzb;
        return "AppUpdateOptions{appUpdateType=" + i + ", allowAssetPackDeletion=" + z + "}";
    }
}
