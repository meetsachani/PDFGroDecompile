package com.google.firebase.inappmessaging.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.oO0o0ooO.C8171eyd3OXAZgV;

public class ForegroundNotifier implements Application.ActivityLifecycleCallbacks {
    public static final long DELAY_MILLIS = 1000;
    private Runnable check;
    private boolean foreground = false;
    private final C8171eyd3OXAZgV foregroundSubject = new C8171eyd3OXAZgV();
    private final Handler handler = new Handler();
    private boolean paused = true;

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityPaused$0() {
        boolean z = this.foreground;
        this.foreground = (!z || !this.paused) && z;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [io.reactivex.internal.operators.flowable.OooO0OO] */
    /* JADX WARNING: type inference failed for: r0v6, types: [io.reactivex.internal.operators.flowable.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r0v7, types: [io.reactivex.internal.operators.flowable.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r1v9, types: [io.reactivex.internal.operators.flowable.OooO0O0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7 foregroundFlowable() {
        /*
            r3 = this;
            oOOO0O0O.oO0o0ooO.eyd3OXAZgV r0 = r3.foregroundSubject
            io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.BUFFER
            r0.getClass()
            oOOO0O0O.oO0Oo0o0.OooO r2 = new oOOO0O0O.oO0Oo0o0.OooO
            r2.<init>(r0)
            int[] r0 = oOOO0O0O.oO0OOO0.C7787OooO0o0.HISPj7KHQ7
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x003d
            r1 = 2
            if (r0 == r1) goto L_0x0036
            r1 = 3
            if (r0 == r1) goto L_0x0043
            r1 = 4
            if (r0 == r1) goto L_0x002e
            int r0 = oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI.o0000OO0
            java.lang.String r1 = "capacity"
            oOOO0O0O.oO0OOoO.C7880Wja3o2vx62.eyd3OXAZgV(r0, r1)
            io.reactivex.internal.operators.flowable.OooO0O0 r1 = new io.reactivex.internal.operators.flowable.OooO0O0
            r1.<init>(r2, r0)
            r2 = r1
            goto L_0x0043
        L_0x002e:
            io.reactivex.internal.operators.flowable.OooO0Oo r0 = new io.reactivex.internal.operators.flowable.OooO0Oo
            r1 = 0
            r0.<init>(r2, r1)
        L_0x0034:
            r2 = r0
            goto L_0x0043
        L_0x0036:
            io.reactivex.internal.operators.flowable.OooO0Oo r0 = new io.reactivex.internal.operators.flowable.OooO0Oo
            r1 = 1
            r0.<init>(r2, r1)
            goto L_0x0034
        L_0x003d:
            io.reactivex.internal.operators.flowable.OooO0OO r0 = new io.reactivex.internal.operators.flowable.OooO0OO
            r0.<init>(r2)
            goto L_0x0034
        L_0x0043:
            io.reactivex.internal.operators.flowable.OooO0o r0 = r2.Wja3o2vx62()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.inappmessaging.internal.ForegroundNotifier.foregroundFlowable():oOOO0O0O.oO0OOOo.HISPj7KHQ7");
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
        this.paused = true;
        Runnable runnable = this.check;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Handler handler2 = this.handler;
        C4299cWbN6pumKk cwbn6pumkk = new C4299cWbN6pumKk(this, 12);
        this.check = cwbn6pumkk;
        handler2.postDelayed(cwbn6pumkk, 1000);
    }

    public void onActivityResumed(Activity activity) {
        this.paused = false;
        boolean z = !this.foreground;
        this.foreground = true;
        Runnable runnable = this.check;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        if (z) {
            Logging.logi("went foreground");
            this.foregroundSubject.onNext(InAppMessageStreamManager.ON_FOREGROUND);
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
    }
}
