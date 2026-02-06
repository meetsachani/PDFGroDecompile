package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class zzdjn extends zzbgy implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdkr {
    private final WeakReference zza;
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzdio zze;
    private zzaze zzf;

    public zzdjn(View view, HashMap hashMap, HashMap hashMap2) {
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        zzv.zzz();
        zzcas.zza(view, this);
        zzv.zzz();
        zzcas.zzb(view, this);
        this.zza = new WeakReference(view);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            View view2 = (View) entry.getValue();
            if (view2 != null) {
                this.zzb.put(str, new WeakReference(view2));
                if (!NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW.equals(str) && !"3011".equals(str)) {
                    view2.setOnTouchListener(this);
                    view2.setClickable(true);
                    view2.setOnClickListener(this);
                }
            }
        }
        this.zzd.putAll(this.zzb);
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            View view3 = (View) entry2.getValue();
            if (view3 != null) {
                this.zzc.put((String) entry2.getKey(), new WeakReference(view3));
                view3.setOnTouchListener(this);
                view3.setClickable(false);
            }
        }
        this.zzd.putAll(this.zzc);
        this.zzf = new zzaze(view.getContext(), view);
    }

    public final synchronized void onClick(View view) {
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzE(view, zzf(), zzl(), zzm(), true);
        }
    }

    public final synchronized void onGlobalLayout() {
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzC(zzf(), zzl(), zzm(), zzdio.zzZ(zzf()));
        }
    }

    public final synchronized void onScrollChanged() {
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzC(zzf(), zzl(), zzm(), zzdio.zzZ(zzf()));
        }
    }

    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzM(view, motionEvent, zzf());
        }
        return false;
    }

    public final synchronized void zzb(IObjectWrapper iObjectWrapper) {
        try {
            if (this.zze != null) {
                Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
                if (!(unwrap instanceof View)) {
                    int i = zze.zza;
                    zzo.zzj("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                }
                this.zze.zzO((View) unwrap);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzc(IObjectWrapper iObjectWrapper) {
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof zzdio)) {
            int i = zze.zza;
            zzo.zzj("Not an instance of InternalNativeAd. This is most likely a transient error");
            return;
        }
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzU(this);
        }
        zzdio zzdio2 = (zzdio) unwrap;
        if (zzdio2.zzV()) {
            this.zze = zzdio2;
            zzdio2.zzT(this);
            this.zze.zzL(zzf());
            return;
        }
        int i2 = zze.zza;
        zzo.zzg("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
    }

    public final synchronized void zzd() {
        zzdio zzdio = this.zze;
        if (zzdio != null) {
            zzdio.zzU(this);
            this.zze = null;
        }
    }

    @Nullable
    public final View zzf() {
        return (View) this.zza.get();
    }

    @Nullable
    public final synchronized View zzg(String str) {
        WeakReference weakReference = (WeakReference) this.zzd.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Nullable
    public final FrameLayout zzh() {
        return null;
    }

    public final zzaze zzi() {
        return this.zzf;
    }

    @Nullable
    public final synchronized IObjectWrapper zzj() {
        return null;
    }

    public final synchronized String zzk() {
        return "1007";
    }

    public final synchronized Map zzl() {
        return this.zzd;
    }

    public final synchronized Map zzm() {
        return this.zzb;
    }

    @Nullable
    public final synchronized Map zzn() {
        return this.zzc;
    }

    @Nullable
    public final synchronized JSONObject zzo() {
        return null;
    }

    @Nullable
    public final synchronized JSONObject zzp() {
        zzdio zzdio = this.zze;
        if (zzdio == null) {
            return null;
        }
        return zzdio.zzj(zzf(), zzl(), zzm());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzq(java.lang.String r2, android.view.View r3, boolean r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0032 }
            r4.<init>(r3)     // Catch:{ all -> 0x0032 }
            java.util.Map r0 = r1.zzd     // Catch:{ all -> 0x0032 }
            r0.put(r2, r4)     // Catch:{ all -> 0x0032 }
            java.lang.String r4 = "1098"
            boolean r4 = r4.equals(r2)     // Catch:{ all -> 0x0032 }
            if (r4 != 0) goto L_0x0034
            java.lang.String r4 = "3011"
            boolean r4 = r4.equals(r2)     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x001c
            goto L_0x0034
        L_0x001c:
            java.util.Map r4 = r1.zzb     // Catch:{ all -> 0x0032 }
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0032 }
            r0.<init>(r3)     // Catch:{ all -> 0x0032 }
            r4.put(r2, r0)     // Catch:{ all -> 0x0032 }
            r2 = 1
            r3.setClickable(r2)     // Catch:{ all -> 0x0032 }
            r3.setOnClickListener(r1)     // Catch:{ all -> 0x0032 }
            r3.setOnTouchListener(r1)     // Catch:{ all -> 0x0032 }
            monitor-exit(r1)
            return
        L_0x0032:
            r2 = move-exception
            goto L_0x0036
        L_0x0034:
            monitor-exit(r1)
            return
        L_0x0036:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdjn.zzq(java.lang.String, android.view.View, boolean):void");
    }
}
