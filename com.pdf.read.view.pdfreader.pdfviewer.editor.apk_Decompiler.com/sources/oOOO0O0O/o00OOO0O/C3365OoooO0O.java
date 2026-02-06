package oOOO0O0O.o00ooO0O;

import android.content.Context;
import android.content.IntentFilter;

/* renamed from: oOOO0O0O.o00ooO0O.OoooO0O  reason: case insensitive filesystem */
public final class C3365OoooO0O {
    private final Context zza;
    /* access modifiers changed from: private */
    public final C3340OooOOOo zzb;
    private final C3351OooOoo0 zzc;
    private final C3346OooOo0o zzd;
    /* access modifiers changed from: private */
    public final C3352OooOooO zze;
    private final C3363OoooO0 zzf = new C3363OoooO0(this, true);
    private final C3363OoooO0 zzg = new C3363OoooO0(this, false);
    private boolean zzh;

    public C3365OoooO0O(Context context, C3340OooOOOo oooOOOo, C3352OooOooO oooOooO) {
        this.zza = context;
        this.zzb = oooOOOo;
        this.zze = oooOooO;
    }

    public final void BsUTWEAMAI(boolean z) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.zzh = z;
        this.zzg.HISPj7KHQ7(this.zza, intentFilter2);
        if (this.zzh) {
            this.zzf.Wja3o2vx62(this.zza, intentFilter);
        } else {
            this.zzf.HISPj7KHQ7(this.zza, intentFilter);
        }
    }

    public final void DxDJysLV5r() {
        this.zzf.eyd3OXAZgV(this.zza);
        this.zzg.eyd3OXAZgV(this.zza);
    }

    public final C3340OooOOOo eyd3OXAZgV() {
        return this.zzb;
    }
}
