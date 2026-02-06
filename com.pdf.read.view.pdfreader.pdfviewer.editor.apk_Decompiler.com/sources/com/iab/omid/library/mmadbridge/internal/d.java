package com.iab.omid.library.mmadbridge.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

public class d implements Application.ActivityLifecycleCallbacks {
    private boolean a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f4268b;
    private a c;

    public interface a {
        void a(boolean z);
    }

    public void a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    public ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    public boolean c() {
        return this.f4268b;
    }

    public boolean d() {
        return false;
    }

    public void e() {
        this.a = true;
        boolean a2 = a();
        this.f4268b = a2;
        b(a2);
    }

    public void f() {
        this.a = false;
        this.c = null;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        a(true);
    }

    public void onActivityStopped(Activity activity) {
        a(a());
    }

    public void a(a aVar) {
        this.c = aVar;
    }

    public void b(boolean z) {
    }

    private void a(boolean z) {
        if (this.f4268b != z) {
            this.f4268b = z;
            if (this.a) {
                b(z);
                a aVar = this.c;
                if (aVar != null) {
                    aVar.a(z);
                }
            }
        }
    }

    private boolean a() {
        return b().importance == 100 || d();
    }
}
