package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.h1  reason: case insensitive filesystem */
public final class C5836h1 implements Application.ActivityLifecycleCallbacks {
    public final C5806f1 a;

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f4504b;
    public final /* synthetic */ Context c;

    public C5836h1(Context context) {
        this.c = context;
        Looper mainLooper = Looper.getMainLooper();
        C8255OooO0o0.OooOO0o(mainLooper, "getMainLooper(...)");
        this.a = new C5806f1(mainLooper);
    }

    public static final void a(Context context, C5836h1 h1Var) {
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(h1Var, "this$0");
        if (!C5851i1.a(C5851i1.a, context) && h1Var.f4504b == null) {
            h1Var.a.sendEmptyMessageDelayed(1001, 3000);
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        WeakReference weakReference = this.f4504b;
        if (!C8255OooO0o0.OooO0o(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.f4504b = new WeakReference(activity);
        }
        this.a.removeMessages(1001);
        this.a.sendEmptyMessage(1002);
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        WeakReference weakReference = this.f4504b;
        if (!C8255OooO0o0.OooO0o(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.f4504b = new WeakReference(activity);
        }
        this.a.removeMessages(1001);
        this.a.sendEmptyMessage(1002);
    }

    public final void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        WeakReference weakReference = this.f4504b;
        if (C8255OooO0o0.OooO0o(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.a.sendEmptyMessageDelayed(1001, 3000);
        } else if (this.f4504b == null) {
            Kb.a((Runnable) new C6530OooOO0o(12, this.c, (Object) this));
        }
    }
}
