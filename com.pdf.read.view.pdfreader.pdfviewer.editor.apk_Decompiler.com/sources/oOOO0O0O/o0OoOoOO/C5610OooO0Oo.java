package oOOO0O0O.o0oOOOoo;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C5610OooO0Oo {
    public final C5612OooO0o0 HISPj7KHQ7;
    public final HashSet Wja3o2vx62 = new HashSet();
    private final IntentFilter zzc;
    private final Context zzd;
    @Nullable
    private C5609OooO0OO zze = null;
    private volatile boolean zzf = false;

    public C5610OooO0Oo(C5612OooO0o0 oooO0o0, IntentFilter intentFilter, Context context) {
        this.HISPj7KHQ7 = oooO0o0;
        this.zzc = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.zzd = applicationContext != null ? applicationContext : context;
    }

    public final void HISPj7KHQ7() {
        C5609OooO0OO oooO0OO;
        HashSet hashSet = this.Wja3o2vx62;
        if (!hashSet.isEmpty() && this.zze == null) {
            C5609OooO0OO oooO0OO2 = new C5609OooO0OO(this);
            this.zze = oooO0OO2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.zzd.registerReceiver(oooO0OO2, this.zzc, 2);
            } else {
                this.zzd.registerReceiver(oooO0OO2, this.zzc);
            }
        }
        if (hashSet.isEmpty() && (oooO0OO = this.zze) != null) {
            this.zzd.unregisterReceiver(oooO0OO);
            this.zze = null;
        }
    }
}
