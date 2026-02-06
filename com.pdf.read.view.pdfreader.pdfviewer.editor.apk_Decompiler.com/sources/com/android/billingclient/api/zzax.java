package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzgj;
import oOOO0O0O.o00ooO0O.C3334OooO0Oo;
import oOOO0O0O.o00ooO0O.C3350OooOoo;
import oOOO0O0O.o00ooO0O.C3353OooOooo;

final class zzax extends ResultReceiver {
    public final void onReceiveResult(int i, Bundle bundle) {
        C3334OooO0Oo oooO0Oo = new C3334OooO0Oo();
        oooO0Oo.eyd3OXAZgV(i);
        if (i == 0) {
            oooO0Oo.HISPj7KHQ7();
            throw null;
        } else if (bundle != null) {
            oooO0Oo.Wja3o2vx62(zzb.zzg(bundle, "BillingClient"));
            int i2 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            C3350OooOoo.Wja3o2vx62(i2 != 0 ? zzgj.zza(i2) : 23, 16, oooO0Oo.HISPj7KHQ7(), bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"));
            throw null;
        } else {
            C3350OooOoo.HISPj7KHQ7(73, 16, C3353OooOooo.SJowARcXwM);
            throw null;
        }
    }
}
