package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentForm;

public final /* synthetic */ class zzbh implements Runnable {
    public final /* synthetic */ ConsentForm.OnConsentFormDismissedListener zza;

    public /* synthetic */ zzbh(ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        this.zza = onConsentFormDismissedListener;
    }

    public final void run() {
        this.zza.onConsentFormDismissed(new zzg(1, "No consentInformation.").zza());
    }
}
