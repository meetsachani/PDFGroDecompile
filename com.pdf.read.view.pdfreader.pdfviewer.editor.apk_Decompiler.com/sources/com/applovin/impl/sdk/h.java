package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.y1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class h implements AppLovinBroadcastManager.Receiver {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f3504b;
    /* access modifiers changed from: private */
    public final Handler c;
    /* access modifiers changed from: private */
    public final Handler d;
    /* access modifiers changed from: private */
    public final AtomicLong e = new AtomicLong(0);
    /* access modifiers changed from: private */
    public long f;
    /* access modifiers changed from: private */
    public long g;
    /* access modifiers changed from: private */
    public long h;

    public enum b {
        INELIGIBLE,
        IDLE,
        MONITORING
    }

    public class c implements Runnable {
        private c() {
        }

        public void run() {
            String str;
            if (h.this.f3504b.get() == b.MONITORING) {
                long currentTimeMillis = System.currentTimeMillis() - h.this.e.get();
                if (currentTimeMillis < 0 || currentTimeMillis > h.this.f) {
                    h.this.f3504b.set(b.INELIGIBLE);
                    AppLovinBroadcastManager.unregisterReceiver(h.this);
                    StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                    if (stackTrace.length > 0) {
                        StackTraceElement stackTraceElement = stackTrace[0];
                        str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                    } else {
                        str = "None";
                    }
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - k.n());
                    HashMap hashMap = new HashMap(3);
                    hashMap.put("top_main_method", str);
                    hashMap.put("source", h.this.a.z0() ? "non_first_session" : "first_session");
                    hashMap.put("details", "seconds_since_app_launch=" + seconds);
                    h.this.a.E().d(y1.m0, (Map) hashMap);
                    return;
                }
                h.this.d.postDelayed(this, h.this.h);
            }
        }
    }

    public class d implements Runnable {
        private d() {
        }

        public void run() {
            if (h.this.f3504b.get() == b.MONITORING) {
                h.this.e.set(System.currentTimeMillis());
                h.this.c.postDelayed(this, h.this.g);
            }
        }
    }

    public h(k kVar) {
        this.a = kVar;
        this.f3504b = new AtomicReference(a7.c(kVar) ^ true ? b.IDLE : b.INELIGIBLE);
        this.c = new Handler(k.o().getMainLooper());
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:anr_detector");
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            b();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            c();
        }
    }

    private void b() {
        AtomicReference atomicReference = this.f3504b;
        b bVar = b.MONITORING;
        b bVar2 = b.IDLE;
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                return;
            }
        }
        this.c.removeCallbacksAndMessages((Object) null);
        this.d.removeCallbacksAndMessages((Object) null);
    }

    private void c() {
        if (!((Boolean) this.a.a(l4.D5)).booleanValue() || this.a.m0().getCurrentApplicationState() != SessionTracker.e.PAUSED) {
            AtomicReference atomicReference = this.f3504b;
            b bVar = b.IDLE;
            b bVar2 = b.MONITORING;
            while (!atomicReference.compareAndSet(bVar, bVar2)) {
                if (atomicReference.get() != bVar) {
                    return;
                }
            }
            this.c.post(new d());
            this.d.postDelayed(new c(), this.h / 2);
        }
    }

    private void d() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f = ((Long) this.a.a(l4.A5)).longValue();
        this.g = ((Long) this.a.a(l4.B5)).longValue();
        this.h = ((Long) this.a.a(l4.C5)).longValue();
        if (((Boolean) this.a.a(l4.D5)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
        }
    }

    public void a() {
        if (this.f3504b.get() != b.INELIGIBLE) {
            if (((Boolean) this.a.a(l4.z5)).booleanValue()) {
                d();
                c();
                return;
            }
            b();
        }
    }
}
