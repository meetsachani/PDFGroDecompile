package oOOO0O0O.o00ooO0O;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* renamed from: oOOO0O0O.o00ooO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3371eyd3OXAZgV {
    private volatile String zza;
    private volatile C3338OooO0oo zzb;
    private final Context zzc;
    private volatile C3340OooOOOo zzd;
    private volatile C3356Oooo00o zze;
    private volatile C3352OooOooO zzf;
    private volatile C3351OooOoo0 zzg;
    private volatile C3346OooOo0o zzh;
    private volatile ExecutorService zzi;
    private volatile boolean zzj;
    private volatile boolean zzk;
    private volatile boolean zzl;

    public /* synthetic */ C3371eyd3OXAZgV(Context context) {
        this.zzc = context;
    }

    public final void DxDJysLV5r(C3340OooOOOo oooOOOo) {
        this.zzd = oooOOOo;
    }

    public final C3327BsUTWEAMAI HISPj7KHQ7() {
        if (this.zzc == null) {
            throw new IllegalArgumentException("Please provide a valid Context.");
        } else if (this.zzd == null) {
            if (this.zzj || this.zzk) {
                return new C3327BsUTWEAMAI(this.zzc);
            }
            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
        } else if (this.zzb != null && this.zzb.HISPj7KHQ7()) {
            return this.zzd != null ? new C3327BsUTWEAMAI(this.zzb, this.zzc, this.zzd) : new C3327BsUTWEAMAI(this.zzb, this.zzc);
        } else {
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooO0oO] */
    public final void Wja3o2vx62() {
        ? obj = new Object();
        obj.Wja3o2vx62();
        this.zzb = obj.HISPj7KHQ7();
    }

    public final void eyd3OXAZgV(C3338OooO0oo oooO0oo) {
        this.zzb = oooO0oo;
    }
}
