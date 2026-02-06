package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.k;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import oOOO0O0O.o000ooo0.OooOOO0;

public class u7 {
    private static final Set f = new HashSet();
    /* access modifiers changed from: private */
    public final boolean a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final k f3548b;
    private Runnable c;
    private final Object d = new Object();
    private final Timer e;

    public class a extends TimerTask {

        /* renamed from: com.applovin.impl.u7$a$a  reason: collision with other inner class name */
        public class C0022a implements AppLovinBroadcastManager.Receiver {
            public C0022a() {
            }

            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                u7.this.c();
            }
        }

        public a() {
        }

        public void run() {
            if (!u7.this.f3548b.m0().isApplicationPaused() || u7.this.a) {
                u7.this.c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C0022a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    private u7(long j, boolean z, k kVar, Runnable runnable) {
        Timer timer = new Timer();
        this.e = timer;
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "Cannot create wall clock timer. Invalid timer length: "));
        } else if (kVar == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        } else if (runnable != null) {
            this.a = z;
            this.f3548b = kVar;
            this.c = runnable;
            f.add(this);
            timer.schedule(b(), j);
        } else {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
    }

    public static u7 a(long j, boolean z, k kVar, Runnable runnable) {
        return new u7(j, z, kVar, runnable);
    }

    private TimerTask b() {
        return new a();
    }

    /* access modifiers changed from: private */
    public void c() {
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
            a();
        }
    }

    public void a() {
        synchronized (this.d) {
            this.e.cancel();
            this.c = null;
            f.remove(this);
        }
    }
}
