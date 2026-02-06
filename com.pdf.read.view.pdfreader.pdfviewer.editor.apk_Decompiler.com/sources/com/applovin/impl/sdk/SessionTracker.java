package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.ironsource.d9;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";
    final k a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3487b = UUID.randomUUID().toString();
    private final AtomicBoolean c = new AtomicBoolean();
    private final AtomicBoolean d = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final AtomicInteger e = new AtomicInteger();
    private final AtomicLong f = new AtomicLong();
    private final AtomicLong g = new AtomicLong();
    private Date h;
    private Date i;

    public class a extends com.applovin.impl.b {
        public a() {
        }

        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            SessionTracker.this.b();
        }
    }

    public class b implements ComponentCallbacks2 {
        public b() {
        }

        public void onConfigurationChanged(Configuration configuration) {
        }

        public void onLowMemory() {
        }

        public void onTrimMemory(int i) {
            SessionTracker.this.e.set(i);
            if (i == 20) {
                SessionTracker.this.a();
            }
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (a7.g()) {
                    SessionTracker.this.b();
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                SessionTracker.this.a();
            }
        }
    }

    public static /* synthetic */ class d {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.applovin.impl.sdk.SessionTracker$e[] r0 = com.applovin.impl.sdk.SessionTracker.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.impl.sdk.SessionTracker$e r1 = com.applovin.impl.sdk.SessionTracker.e.STARTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.impl.sdk.SessionTracker$e r1 = com.applovin.impl.sdk.SessionTracker.e.PAUSED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.impl.sdk.SessionTracker$e r1 = com.applovin.impl.sdk.SessionTracker.e.RESUMED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.SessionTracker.d.<clinit>():void");
        }
    }

    public enum e {
        STARTED(d9.h.d0),
        PAUSED(d9.h.e0),
        RESUMED("resumed");
        
        private final String a;

        private e(String str) {
            this.a = str;
        }

        public String b() {
            return this.a;
        }
    }

    public SessionTracker(k kVar) {
        this.a = kVar;
        Application application = (Application) k.o();
        application.registerActivityLifecycleCallbacks(new a());
        application.registerComponentCallbacks(new b());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new c(), intentFilter);
    }

    private void d() {
        this.a.O();
        if (o.a()) {
            this.a.O().a("SessionTracker", "Application Resumed");
        }
        this.g.set(System.currentTimeMillis());
        boolean booleanValue = ((Boolean) this.a.a(l4.k3)).booleanValue();
        long longValue = ((Long) this.a.a(l4.l3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), (Map<String, Object>) null);
        if (!this.c.getAndSet(false)) {
            long millis = TimeUnit.MINUTES.toMillis(longValue);
            if (this.i == null || System.currentTimeMillis() - this.i.getTime() >= millis) {
                this.a.G().trackEvent("resumed");
                if (booleanValue) {
                    this.i = new Date();
                }
            }
            if (!booleanValue) {
                this.i = new Date();
            }
        }
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.f.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.g.get();
    }

    public e getCurrentApplicationState() {
        return this.d.get() ? e.PAUSED : this.f.get() != 0 ? e.RESUMED : e.STARTED;
    }

    public long getCurrentApplicationStateDurationMillis() {
        long n;
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = d.a[getCurrentApplicationState().ordinal()];
        if (i2 == 1) {
            n = k.n();
        } else if (i2 == 2) {
            n = this.f.get();
        } else if (i2 != 3) {
            return -1;
        } else {
            n = this.g.get();
        }
        return currentTimeMillis - n;
    }

    public int getLastTrimMemoryLevel() {
        return this.e.get();
    }

    public String getSessionId() {
        return this.f3487b;
    }

    public boolean isApplicationPaused() {
        return this.d.get();
    }

    public void pauseForClick() {
        this.c.set(true);
    }

    public void resumeForClick() {
        this.c.set(false);
    }

    /* access modifiers changed from: private */
    public void a() {
        if (this.d.compareAndSet(false, true)) {
            c();
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        if (this.d.compareAndSet(true, false)) {
            d();
        }
    }

    private void c() {
        this.a.O();
        if (o.a()) {
            this.a.O().a("SessionTracker", "Application Paused");
        }
        this.f.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), (Map<String, Object>) null);
        if (!this.c.get()) {
            boolean booleanValue = ((Boolean) this.a.a(l4.k3)).booleanValue();
            long millis = TimeUnit.MINUTES.toMillis(((Long) this.a.a(l4.m3)).longValue());
            if (this.h == null || System.currentTimeMillis() - this.h.getTime() >= millis) {
                this.a.G().trackEvent(d9.h.e0);
                if (booleanValue) {
                    this.h = new Date();
                }
            }
            if (!booleanValue) {
                this.h = new Date();
            }
        }
    }
}
