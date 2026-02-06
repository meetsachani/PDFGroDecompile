package oOOO0O0O.o0Ooo0O;

/* renamed from: oOOO0O0O.o0Ooo0O.OooOOO0  reason: case insensitive filesystem */
public final class C5341OooOOO0 {
    private int zza;
    private boolean zzb;
    private byte zzc;

    public final C5340OooOOO HISPj7KHQ7() {
        if (this.zzc == 3) {
            return new C5340OooOOO(this.zza, this.zzb);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.zzc & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void Wja3o2vx62() {
        this.zzb = false;
        this.zzc = (byte) (this.zzc | 2);
    }

    public final void eyd3OXAZgV(int i) {
        this.zza = i;
        this.zzc = (byte) (this.zzc | 1);
    }
}
