package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentForm;

public final /* synthetic */ class zzbi implements Runnable {
    public final /* synthetic */ ConsentForm.OnConsentFormDismissedListener zza;

    public /* synthetic */ zzbi(ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        this.zza = onConsentFormDismissedListener;
    }

    public final void run() {
        this.zza.onConsentFormDismissed(new zzg(3, "No valid response received yet.").zza());
    }
}
