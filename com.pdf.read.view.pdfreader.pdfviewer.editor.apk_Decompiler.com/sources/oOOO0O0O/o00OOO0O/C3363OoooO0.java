package oOOO0O0O.o00ooO0O;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.internal.play_billing.zzai;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzcd;
import com.google.android.gms.internal.play_billing.zzga;
import java.util.List;
import java.util.Objects;

/* renamed from: oOOO0O0O.o00ooO0O.OoooO0  reason: case insensitive filesystem */
public final class C3363OoooO0 extends BroadcastReceiver {
    public final /* synthetic */ C3365OoooO0O HISPj7KHQ7;
    private boolean zzb;
    private final boolean zzc;

    public C3363OoooO0(C3365OoooO0O ooooO0O, boolean z) {
        this.HISPj7KHQ7 = ooooO0O;
        this.zzc = z;
    }

    public final void DxDJysLV5r(Bundle bundle, C3336OooO0o0 oooO0o0, int i) {
        byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
        C3365OoooO0O ooooO0O = this.HISPj7KHQ7;
        if (byteArray != null) {
            try {
                ((Oooo000) ooooO0O.zze).HISPj7KHQ7(zzga.zzA(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzcd.zza()));
            } catch (Throwable unused) {
                zzb.zzk("BillingBroadcastManager", "Failed parsing Api failure.");
            }
        } else {
            ((Oooo000) ooooO0O.zze).HISPj7KHQ7(C3350OooOoo.HISPj7KHQ7(23, i, oooO0o0));
        }
    }

    public final synchronized void HISPj7KHQ7(Context context, IntentFilter intentFilter) {
        try {
            if (!this.zzb) {
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(this, intentFilter, true != this.zzc ? 4 : 2);
                } else {
                    context.registerReceiver(this, intentFilter);
                }
                this.zzb = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void Wja3o2vx62(Context context, IntentFilter intentFilter) {
        try {
            if (!this.zzb) {
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", (Handler) null, true != this.zzc ? 4 : 2);
                } else {
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", (Handler) null);
                }
                this.zzb = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void eyd3OXAZgV(Context context) {
        if (this.zzb) {
            context.unregisterReceiver(this);
            this.zzb = false;
            return;
        }
        zzb.zzk("BillingBroadcastManager", "Receiver is not registered.");
    }

    public final void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        int i = 1;
        C3365OoooO0O ooooO0O = this.HISPj7KHQ7;
        if (extras == null) {
            zzb.zzk("BillingBroadcastManager", "Bundle is null.");
            C3352OooOooO HISPj7KHQ72 = ooooO0O.zze;
            C3336OooO0o0 oooO0o0 = C3353OooOooo.SJowARcXwM;
            ((Oooo000) HISPj7KHQ72).HISPj7KHQ7(C3350OooOoo.HISPj7KHQ7(11, 1, oooO0o0));
            if (ooooO0O.zzb != null) {
                ooooO0O.zzb.HISPj7KHQ7(oooO0o0, (List) null);
                return;
            }
            return;
        }
        C3336OooO0o0 zze = zzb.zze(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        if (true == Objects.equals(extras.getString("INTENT_SOURCE"), "LAUNCH_BILLING_FLOW")) {
            i = 2;
        }
        if (action.equals("com.android.vending.billing.PURCHASES_UPDATED") || action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
            List zzi = zzb.zzi(extras);
            if (zze.Wja3o2vx62() == 0) {
                ((Oooo000) ooooO0O.zze).eyd3OXAZgV(C3350OooOoo.eyd3OXAZgV(i));
            } else {
                DxDJysLV5r(extras, zze, i);
            }
            ooooO0O.zzb.HISPj7KHQ7(zze, zzi);
        } else if (!action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
        } else {
            if (zze.Wja3o2vx62() != 0) {
                DxDJysLV5r(extras, zze, i);
                ooooO0O.zzb.HISPj7KHQ7(zze, zzai.zzk());
                return;
            }
            ooooO0O.getClass();
            zzb.zzk("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
            C3352OooOooO HISPj7KHQ73 = ooooO0O.zze;
            C3336OooO0o0 oooO0o02 = C3353OooOooo.SJowARcXwM;
            ((Oooo000) HISPj7KHQ73).HISPj7KHQ7(C3350OooOoo.HISPj7KHQ7(77, i, oooO0o02));
            ooooO0O.zzb.HISPj7KHQ7(oooO0o02, zzai.zzk());
        }
    }
}
