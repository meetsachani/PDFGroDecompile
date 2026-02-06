package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.a;
import com.ironsource.uk;
import com.ironsource.vk;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0o0o.C6614HISPj7KHQ7;

public class b implements Application.ActivityLifecycleCallbacks {
    private static final b m = new b();
    private static AtomicBoolean n = new AtomicBoolean(false);
    static final long o = 700;
    private int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f4895b = 0;
    private boolean c = true;
    private boolean d = true;
    private vk e = vk.NONE;
    private final List<uk> f = new CopyOnWriteArrayList();
    private final Runnable g = new C6614HISPj7KHQ7(this, 0);
    private final Runnable h = new C6614HISPj7KHQ7(this, 1);
    private final Runnable i = new C6614HISPj7KHQ7(this, 2);
    private final Runnable j = new C6614HISPj7KHQ7(this, 3);
    private final Runnable k = new C6614HISPj7KHQ7(this, 4);
    private final a.C0134a l = new a();

    public class a implements a.C0134a {
        public a() {
        }

        public void a(Activity activity) {
            b.this.c(activity);
        }

        public void b(Activity activity) {
        }

        public void onResume(Activity activity) {
            b.this.b(activity);
        }
    }

    private void a() {
        if (this.f4895b == 0) {
            this.c = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.h);
            this.e = vk.PAUSED;
        }
    }

    private void b() {
        if (this.a == 0 && this.c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.i);
            this.d = true;
            this.e = vk.STOPPED;
        }
    }

    public static b d() {
        return m;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        a();
        b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        for (uk d2 : this.f) {
            d2.d();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        for (uk b2 : this.f) {
            b2.b();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        for (uk a2 : this.f) {
            a2.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        for (uk c2 : this.f) {
            c2.c();
        }
    }

    public vk c() {
        return this.e;
    }

    public boolean e() {
        return this.e == vk.STOPPED;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        a.b(activity);
        a a2 = a.a(activity);
        if (a2 != null) {
            a2.d(this.l);
        }
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
        a(activity);
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
        d(activity);
    }

    public void a(Activity activity) {
        int i2 = this.f4895b - 1;
        this.f4895b = i2;
        if (i2 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.g, 700);
        }
    }

    public void b(Activity activity) {
        int i2 = this.f4895b + 1;
        this.f4895b = i2;
        if (i2 != 1) {
            return;
        }
        if (this.c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.j);
            this.c = false;
            this.e = vk.RESUMED;
            return;
        }
        IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.g);
    }

    public void c(Activity activity) {
        int i2 = this.a + 1;
        this.a = i2;
        if (i2 == 1 && this.d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.k);
            this.d = false;
            this.e = vk.STARTED;
        }
    }

    public void d(Activity activity) {
        this.a--;
        b();
    }

    public void a(Context context) {
        Application application;
        if (n.compareAndSet(false, true) && (application = (Application) context.getApplicationContext()) != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    public void b(uk ukVar) {
        if (this.f.contains(ukVar)) {
            this.f.remove(ukVar);
        }
    }

    public void a(uk ukVar) {
        if (IronsourceLifecycleProvider.a() && ukVar != null && !this.f.contains(ukVar)) {
            this.f.add(ukVar);
        }
    }
}
