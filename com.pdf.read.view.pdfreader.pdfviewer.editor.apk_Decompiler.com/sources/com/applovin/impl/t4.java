package com.applovin.impl;

import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Set;

public class t4 {
    private final Set a = new HashSet(32);

    /* renamed from: b  reason: collision with root package name */
    private final Object f3531b = new Object();

    public boolean a(String str) {
        synchronized (this.f3531b) {
            try {
                for (u4 b2 : this.a) {
                    if (str.equals(b2.b())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        u4 a2;
        if (StringUtils.isValidString(str)) {
            synchronized (this.f3531b) {
                a2 = a(str, appLovinCommunicatorSubscriber);
            }
            if (a2 != null) {
                a2.a(false);
                AppLovinBroadcastManager.unregisterReceiver(a2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(com.applovin.communicator.AppLovinCommunicatorSubscriber r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "Attempting to re-subscribe subscriber ("
            if (r7 == 0) goto L_0x005f
            boolean r1 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r8)
            if (r1 != 0) goto L_0x000b
            goto L_0x005f
        L_0x000b:
            java.lang.Object r1 = r6.f3531b
            monitor-enter(r1)
            com.applovin.impl.u4 r2 = r6.a((java.lang.String) r8, (com.applovin.communicator.AppLovinCommunicatorSubscriber) r7)     // Catch:{ all -> 0x0045 }
            r3 = 1
            if (r2 == 0) goto L_0x0049
            java.lang.String r4 = "AppLovinCommunicator"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0045 }
            r5.<init>(r0)     // Catch:{ all -> 0x0045 }
            r5.append(r7)     // Catch:{ all -> 0x0045 }
            java.lang.String r7 = ") to topic ("
            r5.append(r7)     // Catch:{ all -> 0x0045 }
            r5.append(r8)     // Catch:{ all -> 0x0045 }
            java.lang.String r7 = ")"
            r5.append(r7)     // Catch:{ all -> 0x0045 }
            java.lang.String r7 = r5.toString()     // Catch:{ all -> 0x0045 }
            com.applovin.impl.sdk.o.h(r4, r7)     // Catch:{ all -> 0x0045 }
            boolean r7 = r2.c()     // Catch:{ all -> 0x0045 }
            if (r7 != 0) goto L_0x0047
            r2.a(r3)     // Catch:{ all -> 0x0045 }
            android.content.IntentFilter r7 = new android.content.IntentFilter     // Catch:{ all -> 0x0045 }
            r7.<init>(r8)     // Catch:{ all -> 0x0045 }
            com.applovin.impl.sdk.AppLovinBroadcastManager.registerReceiver(r2, r7)     // Catch:{ all -> 0x0045 }
            goto L_0x0047
        L_0x0045:
            r7 = move-exception
            goto L_0x005d
        L_0x0047:
            monitor-exit(r1)     // Catch:{ all -> 0x0045 }
            return r3
        L_0x0049:
            com.applovin.impl.u4 r0 = new com.applovin.impl.u4     // Catch:{ all -> 0x0045 }
            r0.<init>(r8, r7)     // Catch:{ all -> 0x0045 }
            java.util.Set r7 = r6.a     // Catch:{ all -> 0x0045 }
            r7.add(r0)     // Catch:{ all -> 0x0045 }
            monitor-exit(r1)     // Catch:{ all -> 0x0045 }
            android.content.IntentFilter r7 = new android.content.IntentFilter
            r7.<init>(r8)
            com.applovin.impl.sdk.AppLovinBroadcastManager.registerReceiver(r0, r7)
            return r3
        L_0x005d:
            monitor-exit(r1)     // Catch:{ all -> 0x0045 }
            throw r7
        L_0x005f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to subscribe - invalid subscriber ("
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = ") or topic ("
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = ")"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r8 = "AppLovinCommunicator"
            com.applovin.impl.sdk.o.h(r8, r7)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.t4.a(com.applovin.communicator.AppLovinCommunicatorSubscriber, java.lang.String):boolean");
    }

    private u4 a(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        for (u4 u4Var : this.a) {
            if (str.equals(u4Var.b()) && appLovinCommunicatorSubscriber.equals(u4Var.a())) {
                return u4Var;
            }
        }
        return null;
    }
}
