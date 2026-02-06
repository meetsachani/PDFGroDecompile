package oOOO0O0O.o0Ooo0O;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import oOOO0O0O.o0OoooO0.C5475HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo0O.SJowARcXwM  reason: case insensitive filesystem */
public final class C5345SJowARcXwM implements C5346Wja3o2vx62 {
    private final C5328OooO zza;
    private final C5344R7N8DF4OVS zzb;
    private final Context zzc;
    private final Handler zzd = new Handler(Looper.getMainLooper());

    public C5345SJowARcXwM(C5328OooO oooO, C5344R7N8DF4OVS r7n8df4ovs, Context context) {
        this.zza = oooO;
        this.zzb = r7n8df4ovs;
        this.zzc = context;
    }

    public final synchronized void BsUTWEAMAI(C5475HISPj7KHQ7 hISPj7KHQ7) {
        C5344R7N8DF4OVS r7n8df4ovs = this.zzb;
        synchronized (r7n8df4ovs) {
            r7n8df4ovs.HISPj7KHQ7.DxDJysLV5r("unregisterListener", new Object[0]);
            if (hISPj7KHQ7 != null) {
                r7n8df4ovs.Wja3o2vx62.remove(hISPj7KHQ7);
                r7n8df4ovs.HISPj7KHQ7();
            } else {
                throw new NullPointerException("Unregistered Play Core listener should not be null.");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0Ooo0O.OooOOO0] */
    public final boolean DxDJysLV5r(C5327HISPj7KHQ7 hISPj7KHQ7, int i, Activity activity, int i2) {
        ? obj = new Object();
        obj.eyd3OXAZgV(i);
        obj.Wja3o2vx62();
        C5340OooOOO HISPj7KHQ7 = obj.HISPj7KHQ7();
        if (activity == null || hISPj7KHQ7 == null || hISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7) == null || hISPj7KHQ7.R7N8DF4OVS()) {
            return false;
        }
        hISPj7KHQ7.BsUTWEAMAI();
        activity.startIntentSenderForResult(hISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7).getIntentSender(), i2, (Intent) null, 0, 0, 0, (Bundle) null);
        return true;
    }

    public final Task HISPj7KHQ7() {
        return this.zza.Wja3o2vx62(this.zzc.getPackageName());
    }

    public final Task Wja3o2vx62() {
        return this.zza.eyd3OXAZgV(this.zzc.getPackageName());
    }

    public final synchronized void eyd3OXAZgV(C5475HISPj7KHQ7 hISPj7KHQ7) {
        C5344R7N8DF4OVS r7n8df4ovs = this.zzb;
        synchronized (r7n8df4ovs) {
            r7n8df4ovs.HISPj7KHQ7.DxDJysLV5r("registerListener", new Object[0]);
            if (hISPj7KHQ7 != null) {
                r7n8df4ovs.Wja3o2vx62.add(hISPj7KHQ7);
                r7n8df4ovs.HISPj7KHQ7();
            } else {
                throw new NullPointerException("Registered Play Core listener should not be null.");
            }
        }
    }
}
