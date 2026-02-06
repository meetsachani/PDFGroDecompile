package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

public final class zzaxe implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    private static final Handler zza = new Handler(Looper.getMainLooper());
    private final Context zzb;
    private Application zzc;
    @Nullable
    private final PowerManager zzd;
    @Nullable
    private final KeyguardManager zze;
    private BroadcastReceiver zzf;
    private final zzawq zzg;
    private WeakReference zzh;
    @Nullable
    private WeakReference zzi;
    private zzawm zzj;
    private byte zzk = -1;
    private int zzl = -1;
    private long zzm = -3;

    public zzaxe(Context context, zzawq zzawq) {
        Context applicationContext = context.getApplicationContext();
        this.zzb = applicationContext;
        this.zzg = zzawq;
        this.zzd = (PowerManager) applicationContext.getSystemService("power");
        this.zze = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.zzc = (Application) applicationContext;
            this.zzj = new zzawm((Application) applicationContext, this);
        }
        zzd((View) null);
    }

    private final void zze(Activity activity, int i) {
        Window window;
        if (this.zzi != null && (window = activity.getWindow()) != null) {
            View peekDecorView = window.peekDecorView();
            View zzb2 = zzb();
            if (zzb2 != null && peekDecorView != null && zzb2.getRootView() == peekDecorView.getRootView()) {
                this.zzl = i;
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0080, code lost:
        if ((r9.flags & com.artifex.mupdf.fitz.PDFWidget.PDF_CH_FIELD_IS_SORT) != 0) goto L_0x0084;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzf() {
        /*
            r10 = this;
            r0 = 1
            java.lang.ref.WeakReference r1 = r10.zzi
            if (r1 != 0) goto L_0x0007
            goto L_0x00be
        L_0x0007:
            android.view.View r1 = r10.zzb()
            r2 = -1
            r3 = -3
            if (r1 != 0) goto L_0x0015
            r10.zzm = r3
            r10.zzk = r2
            return
        L_0x0015:
            int r5 = r1.getVisibility()
            r6 = 0
            if (r5 == 0) goto L_0x001e
            r5 = r0
            goto L_0x001f
        L_0x001e:
            r5 = r6
        L_0x001f:
            boolean r7 = r1.isShown()
            if (r7 != 0) goto L_0x0027
            r5 = r5 | 2
        L_0x0027:
            android.os.PowerManager r7 = r10.zzd
            if (r7 == 0) goto L_0x0033
            boolean r7 = r7.isScreenOn()
            if (r7 != 0) goto L_0x0033
            r5 = r5 | 4
        L_0x0033:
            com.google.android.gms.internal.ads.zzawq r7 = r10.zzg
            boolean r7 = r7.zza()
            if (r7 != 0) goto L_0x0084
            android.app.KeyguardManager r7 = r10.zze
            if (r7 == 0) goto L_0x0082
            boolean r7 = r7.inKeyguardRestrictedInputMode()
            if (r7 == 0) goto L_0x0082
            int r7 = com.google.android.gms.internal.ads.zzaxa.zza
            android.view.View r7 = r1.getRootView()
            if (r7 != 0) goto L_0x004e
            r7 = r1
        L_0x004e:
            android.content.Context r7 = r7.getContext()
        L_0x0052:
            boolean r8 = r7 instanceof android.content.ContextWrapper
            r9 = 0
            if (r8 == 0) goto L_0x006a
            r8 = 10
            if (r6 >= r8) goto L_0x006a
            boolean r8 = r7 instanceof android.app.Activity
            if (r8 == 0) goto L_0x0062
            android.app.Activity r7 = (android.app.Activity) r7
            goto L_0x006b
        L_0x0062:
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            int r6 = r6 + r0
            goto L_0x0052
        L_0x006a:
            r7 = r9
        L_0x006b:
            if (r7 != 0) goto L_0x006e
            goto L_0x0082
        L_0x006e:
            android.view.Window r0 = r7.getWindow()
            if (r0 != 0) goto L_0x0075
            goto L_0x0079
        L_0x0075:
            android.view.WindowManager$LayoutParams r9 = r0.getAttributes()
        L_0x0079:
            if (r9 == 0) goto L_0x0082
            int r0 = r9.flags
            r6 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r6
            if (r0 != 0) goto L_0x0084
        L_0x0082:
            r5 = r5 | 8
        L_0x0084:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r1.getGlobalVisibleRect(r0)
            if (r0 != 0) goto L_0x0091
            r5 = r5 | 16
        L_0x0091:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r1.getLocalVisibleRect(r0)
            if (r0 != 0) goto L_0x009e
            r5 = r5 | 32
        L_0x009e:
            int r0 = r1.getWindowVisibility()
            int r1 = r10.zzl
            if (r1 == r2) goto L_0x00a7
            r0 = r1
        L_0x00a7:
            if (r0 == 0) goto L_0x00ab
            r5 = r5 | 64
        L_0x00ab:
            byte r0 = r10.zzk
            if (r0 == r5) goto L_0x00be
            byte r0 = (byte) r5
            r10.zzk = r0
            if (r5 != 0) goto L_0x00b9
            long r0 = android.os.SystemClock.elapsedRealtime()
            goto L_0x00bc
        L_0x00b9:
            long r0 = (long) r5
            long r0 = r3 - r0
        L_0x00bc:
            r10.zzm = r0
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaxe.zzf():void");
    }

    private final void zzg() {
        zza.post(new zzaxc(this));
    }

    private final void zzh(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.zzh = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.zzf == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            zzaxd zzaxd = new zzaxd(this);
            this.zzf = zzaxd;
            this.zzb.registerReceiver(zzaxd, intentFilter);
        }
        Application application = this.zzc;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.zzj);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x001b */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002f A[SYNTHETIC, Splitter:B:17:0x002f] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003a A[SYNTHETIC, Splitter:B:23:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzi(android.view.View r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.ref.WeakReference r1 = r3.zzh     // Catch:{ Exception -> 0x001b }
            if (r1 == 0) goto L_0x001b
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x001b }
            android.view.ViewTreeObserver r1 = (android.view.ViewTreeObserver) r1     // Catch:{ Exception -> 0x001b }
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.isAlive()     // Catch:{ Exception -> 0x001b }
            if (r2 == 0) goto L_0x0019
            r1.removeOnScrollChangedListener(r3)     // Catch:{ Exception -> 0x001b }
            r1.removeGlobalOnLayoutListener(r3)     // Catch:{ Exception -> 0x001b }
        L_0x0019:
            r3.zzh = r0     // Catch:{ Exception -> 0x001b }
        L_0x001b:
            android.view.ViewTreeObserver r4 = r4.getViewTreeObserver()     // Catch:{ Exception -> 0x002b }
            boolean r1 = r4.isAlive()     // Catch:{ Exception -> 0x002b }
            if (r1 == 0) goto L_0x002b
            r4.removeOnScrollChangedListener(r3)     // Catch:{ Exception -> 0x002b }
            r4.removeGlobalOnLayoutListener(r3)     // Catch:{ Exception -> 0x002b }
        L_0x002b:
            android.content.BroadcastReceiver r4 = r3.zzf
            if (r4 == 0) goto L_0x0036
            android.content.Context r1 = r3.zzb     // Catch:{ Exception -> 0x0034 }
            r1.unregisterReceiver(r4)     // Catch:{ Exception -> 0x0034 }
        L_0x0034:
            r3.zzf = r0
        L_0x0036:
            android.app.Application r4 = r3.zzc
            if (r4 == 0) goto L_0x003f
            com.google.android.gms.internal.ads.zzawm r0 = r3.zzj     // Catch:{ Exception -> 0x003f }
            r4.unregisterActivityLifecycleCallbacks(r0)     // Catch:{ Exception -> 0x003f }
        L_0x003f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaxe.zzi(android.view.View):void");
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zze(activity, 0);
        zzf();
    }

    public final void onActivityDestroyed(Activity activity) {
        zzf();
    }

    public final void onActivityPaused(Activity activity) {
        zze(activity, 4);
        zzf();
    }

    public final void onActivityResumed(Activity activity) {
        zze(activity, 0);
        zzf();
        zzg();
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zzf();
    }

    public final void onActivityStarted(Activity activity) {
        zze(activity, 0);
        zzf();
    }

    public final void onActivityStopped(Activity activity) {
        zzf();
    }

    public final void onGlobalLayout() {
        zzf();
    }

    public final void onScrollChanged() {
        zzf();
    }

    public final void onViewAttachedToWindow(View view) {
        this.zzl = -1;
        zzh(view);
        zzf();
    }

    public final void onViewDetachedFromWindow(View view) {
        this.zzl = -1;
        zzf();
        zzg();
        zzi(view);
    }

    public final long zza() {
        if (this.zzm <= -2 && zzb() == null) {
            this.zzm = -3;
        }
        return this.zzm;
    }

    @Nullable
    public final View zzb() {
        WeakReference weakReference = this.zzi;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final void zzd(View view) {
        long j;
        View zzb2 = zzb();
        if (zzb2 != null) {
            zzb2.removeOnAttachStateChangeListener(this);
            zzi(zzb2);
        }
        this.zzi = new WeakReference(view);
        if (view != null) {
            if (!(view.getWindowToken() == null && view.getWindowVisibility() == 8)) {
                zzh(view);
            }
            view.addOnAttachStateChangeListener(this);
            j = -2;
        } else {
            j = -3;
        }
        this.zzm = j;
    }
}
