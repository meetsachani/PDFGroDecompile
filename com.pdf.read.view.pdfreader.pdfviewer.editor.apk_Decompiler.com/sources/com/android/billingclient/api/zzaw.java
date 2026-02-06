package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzb;

final class zzaw extends ResultReceiver {
    public final void onReceiveResult(int i, Bundle bundle) {
        zzb.zzf(bundle, "BillingClient");
        throw null;
    }
}
