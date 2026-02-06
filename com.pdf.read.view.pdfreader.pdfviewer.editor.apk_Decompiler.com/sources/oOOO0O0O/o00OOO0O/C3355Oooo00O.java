package oOOO0O0O.o00ooO0O;

import android.content.Context;
import com.google.android.datatransport.Priority;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzhe;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4042HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4046SJowARcXwM;
import oOOO0O0O.o0OOOo.C4047Wja3o2vx62;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoO0.C4091HISPj7KHQ7;
import oOOO0O0O.o0OOOoOo.C4100OooOOo;
import oOOO0O0O.o0OOOoOo.OooOo00;

/* renamed from: oOOO0O0O.o00ooO0O.Oooo00O  reason: case insensitive filesystem */
public final class C3355Oooo00O {
    private boolean zza;
    private C4046SJowARcXwM zzb;

    public C3355Oooo00O(Context context) {
        try {
            OooOo00.eyd3OXAZgV(context);
            this.zzb = OooOo00.HISPj7KHQ7().DxDJysLV5r(C4091HISPj7KHQ7.Wja3o2vx62).HISPj7KHQ7("PLAY_BILLING_LIBRARY", new C4049eyd3OXAZgV("proto"), new C2264OooO0o0(20));
        } catch (Throwable unused) {
            this.zza = true;
        }
    }

    public final void HISPj7KHQ7(zzhe zzhe) {
        if (this.zza) {
            zzb.zzk("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((C4100OooOOo) this.zzb).Wja3o2vx62(new C4042HISPj7KHQ7(zzhe, Priority.DEFAULT, (C4047Wja3o2vx62) null), new C3962HISPj7KHQ7(4));
        } catch (Throwable unused) {
            zzb.zzk("BillingLogger", "logging failed.");
        }
    }
}
