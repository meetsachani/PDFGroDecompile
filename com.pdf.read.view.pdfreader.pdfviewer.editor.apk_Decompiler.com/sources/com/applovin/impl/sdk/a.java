package com.applovin.impl.sdk;

import android.content.Intent;
import com.applovin.impl.o1;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class a implements AppLovinBroadcastManager.Receiver {
    private static final long e = TimeUnit.SECONDS.toMillis(2);
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3489b;
    private final HashSet c = new HashSet();
    private final Object d = new Object();

    /* renamed from: com.applovin.impl.sdk.a$a  reason: collision with other inner class name */
    public interface C0016a {
        void onAdExpired(o1 o1Var);
    }

    public a(k kVar) {
        this.a = kVar;
        this.f3489b = kVar.O();
    }

    private b b(o1 o1Var) {
        synchronized (this.d) {
            if (o1Var == null) {
                try {
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) it2.next();
                    if (o1Var == bVar.b()) {
                        return bVar;
                    }
                }
                return null;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(com.applovin.impl.o1 r11, com.applovin.impl.sdk.a.C0016a r12) {
        /*
            r10 = this;
            java.lang.String r0 = "Scheduling ad expiration "
            java.lang.String r1 = "Ad has already expired: "
            java.lang.String r2 = "Ad expiration already scheduled for ad: "
            java.lang.Object r3 = r10.d
            monitor-enter(r3)
            com.applovin.impl.sdk.b r4 = r10.b(r11)     // Catch:{ all -> 0x002a }
            r5 = 1
            if (r4 == 0) goto L_0x002f
            boolean r12 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x002d
            com.applovin.impl.sdk.o r12 = r10.f3489b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = "AdExpirationManager"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r1.<init>(r2)     // Catch:{ all -> 0x002a }
            r1.append(r11)     // Catch:{ all -> 0x002a }
            java.lang.String r11 = r1.toString()     // Catch:{ all -> 0x002a }
            r12.a((java.lang.String) r0, (java.lang.String) r11)     // Catch:{ all -> 0x002a }
            goto L_0x002d
        L_0x002a:
            r11 = move-exception
            goto L_0x00b1
        L_0x002d:
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r5
        L_0x002f:
            long r6 = r11.getTimeToLiveMillis()     // Catch:{ all -> 0x002a }
            long r8 = e     // Catch:{ all -> 0x002a }
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 > 0) goto L_0x0058
            boolean r12 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x0052
            com.applovin.impl.sdk.o r12 = r10.f3489b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = "AdExpirationManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r2.<init>(r1)     // Catch:{ all -> 0x002a }
            r2.append(r11)     // Catch:{ all -> 0x002a }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x002a }
            r12.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ all -> 0x002a }
        L_0x0052:
            r11.setExpired()     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            r11 = 0
            return r11
        L_0x0058:
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x0088
            com.applovin.impl.sdk.o r1 = r10.f3489b     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "AdExpirationManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r4.<init>(r0)     // Catch:{ all -> 0x002a }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x002a }
            long r6 = r11.getTimeToLiveMillis()     // Catch:{ all -> 0x002a }
            long r6 = r0.toSeconds(r6)     // Catch:{ all -> 0x002a }
            r4.append(r6)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = " seconds from now for "
            r4.append(r0)     // Catch:{ all -> 0x002a }
            r4.append(r11)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = "..."
            r4.append(r0)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x002a }
            r1.a((java.lang.String) r2, (java.lang.String) r0)     // Catch:{ all -> 0x002a }
        L_0x0088:
            java.util.HashSet r0 = r10.c     // Catch:{ all -> 0x002a }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x00a4
            android.content.IntentFilter r0 = new android.content.IntentFilter     // Catch:{ all -> 0x002a }
            java.lang.String r1 = "com.applovin.application_paused"
            r0.<init>(r1)     // Catch:{ all -> 0x002a }
            com.applovin.impl.sdk.AppLovinBroadcastManager.registerReceiver(r10, r0)     // Catch:{ all -> 0x002a }
            android.content.IntentFilter r0 = new android.content.IntentFilter     // Catch:{ all -> 0x002a }
            java.lang.String r1 = "com.applovin.application_resumed"
            r0.<init>(r1)     // Catch:{ all -> 0x002a }
            com.applovin.impl.sdk.AppLovinBroadcastManager.registerReceiver(r10, r0)     // Catch:{ all -> 0x002a }
        L_0x00a4:
            com.applovin.impl.sdk.k r0 = r10.a     // Catch:{ all -> 0x002a }
            com.applovin.impl.sdk.b r11 = com.applovin.impl.sdk.b.a(r11, r12, r0)     // Catch:{ all -> 0x002a }
            java.util.HashSet r12 = r10.c     // Catch:{ all -> 0x002a }
            r12.add(r11)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r5
        L_0x00b1:
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.a.a(com.applovin.impl.o1, com.applovin.impl.sdk.a$a):boolean");
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            a();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            b();
        }
    }

    private void b() {
        HashSet hashSet = new HashSet();
        synchronized (this.d) {
            try {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) it2.next();
                    o1 b2 = bVar.b();
                    if (b2 == null) {
                        hashSet.add(bVar);
                    } else {
                        long timeToLiveMillis = b2.getTimeToLiveMillis();
                        if (timeToLiveMillis <= 0) {
                            if (o.a()) {
                                o oVar = this.f3489b;
                                oVar.a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + b2);
                            }
                            hashSet.add(bVar);
                        } else {
                            if (o.a()) {
                                o oVar2 = this.f3489b;
                                oVar2.a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + b2);
                            }
                            bVar.a(timeToLiveMillis);
                        }
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            b bVar2 = (b) it3.next();
            a(bVar2);
            bVar2.d();
        }
    }

    public void a(o1 o1Var) {
        synchronized (this.d) {
            try {
                b b2 = b(o1Var);
                if (b2 != null) {
                    if (o.a()) {
                        o oVar = this.f3489b;
                        oVar.a("AdExpirationManager", "Cancelling expiration timer for ad: " + o1Var);
                    }
                    b2.a();
                    a(b2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(b bVar) {
        synchronized (this.d) {
            try {
                this.c.remove(bVar);
                if (this.c.isEmpty()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a() {
        synchronized (this.d) {
            try {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    ((b) it2.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
