package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;

public final class zzbc implements ConsentForm {
    boolean zza = false;
    /* access modifiers changed from: private */
    public final Application zzb;
    /* access modifiers changed from: private */
    public final zzbx zzc;
    private final zzaq zzd;
    private final zzbq zze;
    private final zzdt zzf;
    /* access modifiers changed from: private */
    public Dialog zzg;
    private zzbv zzh;
    private final AtomicBoolean zzi = new AtomicBoolean();
    private final AtomicReference zzj = new AtomicReference();
    private final AtomicReference zzk = new AtomicReference();
    /* access modifiers changed from: private */
    public final AtomicReference zzl = new AtomicReference();

    public zzbc(Application application, zzad zzad, zzbx zzbx, zzaq zzaq, zzbq zzbq, zzdt zzdt) {
        this.zzb = application;
        this.zzc = zzbx;
        this.zzd = zzaq;
        this.zze = zzbq;
        this.zzf = zzdt;
    }

    private final void zzk() {
        Dialog dialog = this.zzg;
        if (dialog != null) {
            dialog.dismiss();
            this.zzg = null;
        }
        this.zzc.zza((Activity) null);
        zzaz zzaz = (zzaz) this.zzl.getAndSet((Object) null);
        if (zzaz != null) {
            zzaz.zzb();
        }
    }

    public final void show(Activity activity, ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        zzcs.zza();
        if (!this.zzi.compareAndSet(false, true)) {
            onConsentFormDismissedListener.onConsentFormDismissed(new zzg(3, true != this.zza ? "ConsentForm#show can only be invoked once." : "Privacy options form is being loading. Please try again later.").zza());
            return;
        }
        this.zzh.zzc();
        zzaz zzaz = new zzaz(this, activity);
        this.zzb.registerActivityLifecycleCallbacks(zzaz);
        this.zzl.set(zzaz);
        this.zzc.zza(activity);
        Dialog dialog = new Dialog(activity, 16973840);
        dialog.setContentView(this.zzh);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            onConsentFormDismissedListener.onConsentFormDismissed(new zzg(3, "Activity with null windows is passed in.").zza());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        DxDJysLV5r.OooOoOO(window, false);
        this.zzk.set(onConsentFormDismissedListener);
        dialog.show();
        this.zzg = dialog;
        this.zzh.zzd("UMP_messagePresented", "");
    }

    public final zzbv zzc() {
        return this.zzh;
    }

    public final void zzf(UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener) {
        zzbv zzb2 = ((zzbw) this.zzf).zza();
        this.zzh = zzb2;
        zzb2.setBackgroundColor(0);
        zzb2.getSettings().setJavaScriptEnabled(true);
        zzb2.getSettings().setAllowFileAccess(false);
        zzb2.getSettings().setAllowContentAccess(false);
        zzb2.setWebViewClient(new zzbt(zzb2, (zzbu) null));
        this.zzj.set(new zzba(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener, (zzbb) null));
        zzbv zzbv = this.zzh;
        zzbq zzbq = this.zze;
        zzbv.loadDataWithBaseURL(zzbq.zza(), zzbq.zzb(), "text/html", C.UTF8_NAME, (String) null);
        zzcs.zza.postDelayed(new zzay(this), 10000);
    }

    public final void zzg(int i) {
        zzk();
        ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener = (ConsentForm.OnConsentFormDismissedListener) this.zzk.getAndSet((Object) null);
        if (onConsentFormDismissedListener != null) {
            this.zzd.zzg(i);
            onConsentFormDismissedListener.onConsentFormDismissed((FormError) null);
        }
    }

    public final void zzh(zzg zzg2) {
        zzk();
        ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener = (ConsentForm.OnConsentFormDismissedListener) this.zzk.getAndSet((Object) null);
        if (onConsentFormDismissedListener != null) {
            onConsentFormDismissedListener.onConsentFormDismissed(zzg2.zza());
        }
    }

    public final void zzi() {
        zzba zzba = (zzba) this.zzj.getAndSet((Object) null);
        if (zzba != null) {
            zzba.onConsentFormLoadSuccess(this);
        }
    }

    public final void zzj(zzg zzg2) {
        zzba zzba = (zzba) this.zzj.getAndSet((Object) null);
        if (zzba != null) {
            zzba.onConsentFormLoadFailure(zzg2.zza());
        }
    }
}
