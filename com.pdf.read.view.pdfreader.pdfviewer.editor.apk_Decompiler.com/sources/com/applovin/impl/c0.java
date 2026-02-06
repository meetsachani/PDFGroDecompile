package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.k;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00o0Oo.C2815SJowARcXwM;

public class c0 implements AppLovinBroadcastManager.Receiver {
    private static final Set c = new HashSet();
    private final t6 a;

    /* renamed from: b  reason: collision with root package name */
    private final k f3284b;

    private c0(long j, boolean z, k kVar, Runnable runnable) {
        this.a = t6.a(j, z, kVar, (Runnable) new C2815SJowARcXwM((Object) this, z, (Object) runnable, 1));
        this.f3284b = kVar;
        c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    public static c0 a(long j, k kVar, Runnable runnable) {
        return a(j, false, kVar, runnable);
    }

    public long b() {
        return this.a.c();
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.a.d();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.a.e();
        }
    }

    public static c0 a(long j, boolean z, k kVar, Runnable runnable) {
        return new c0(j, z, kVar, runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Runnable runnable) {
        if (!z) {
            a();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a() {
        this.a.a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        c.remove(this);
    }
}
