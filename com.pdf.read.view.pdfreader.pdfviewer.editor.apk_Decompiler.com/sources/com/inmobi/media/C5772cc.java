package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.cc  reason: case insensitive filesystem */
public final class C5772cc {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public static C5757bc f4476b;
    public static boolean c;

    public static void a() {
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        E3 e3 = E3.a;
        if (e3.H()) {
            b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        b("android.intent.action.USER_PRESENT");
        if (e3.x()) {
            b("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            b("android.net.conn.CONNECTIVITY_CHANGE");
        }
        a.clear();
    }

    public static void b() {
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        E3 e3 = E3.a;
        if (e3.H()) {
            a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        a("android.intent.action.USER_PRESENT");
        if (e3.x()) {
            a("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            a("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static void b(String str) {
        Context d = Kb.d();
        if (d == null) {
            return;
        }
        if (!E3.a.x() || !"SYSTEM_CONNECTIVITY_CHANGE".equals(str) || f4476b == null) {
            ConcurrentHashMap concurrentHashMap = a;
            if (concurrentHashMap.get(str) != null) {
                d.unregisterReceiver((BroadcastReceiver) concurrentHashMap.get(str));
                concurrentHashMap.remove(str);
                return;
            }
            return;
        }
        Object systemService = d.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager != null) {
            C5757bc bcVar = f4476b;
            C8255OooO0o0.OooOO0(bcVar);
            connectivityManager.unregisterNetworkCallback(bcVar);
            f4476b = null;
        }
    }

    public static void a(String str) {
        Context d = Kb.d();
        if (d == null) {
            return;
        }
        if (!E3.a.x() || !"SYSTEM_CONNECTIVITY_CHANGE".equals(str)) {
            ConcurrentHashMap concurrentHashMap = a;
            if (concurrentHashMap.get(str) == null) {
                C5742ac acVar = new C5742ac();
                concurrentHashMap.put(str, acVar);
                C6083y2.a(d, (BroadcastReceiver) acVar, new IntentFilter(str));
                return;
            }
            return;
        }
        Object systemService = d.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager != null) {
            C5757bc bcVar = new C5757bc();
            f4476b = bcVar;
            connectivityManager.registerDefaultNetworkCallback(bcVar);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: android.os.PowerManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: android.net.ConnectivityManager} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(android.content.Context r6, android.content.Intent r7) {
        /*
            java.lang.String r0 = r7.getAction()
            if (r0 != 0) goto L_0x0008
            goto L_0x0155
        L_0x0008:
            r7.getAction()     // Catch:{ Exception -> 0x0155 }
            java.lang.String r0 = "android.net.conn.CONNECTIVITY_CHANGE"
            java.lang.String r1 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0155 }
            r1 = 0
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x005e
            java.lang.String r7 = "connectivity"
            java.lang.Object r6 = r6.getSystemService(r7)     // Catch:{ Exception -> 0x0155 }
            boolean r7 = r6 instanceof android.net.ConnectivityManager     // Catch:{ Exception -> 0x0155 }
            if (r7 == 0) goto L_0x0028
            r4 = r6
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4     // Catch:{ Exception -> 0x0155 }
        L_0x0028:
            if (r4 == 0) goto L_0x0155
            android.net.NetworkInfo r6 = r4.getActiveNetworkInfo()     // Catch:{ Exception -> 0x0155 }
            if (r6 == 0) goto L_0x003a
            boolean r7 = r6.isConnected()     // Catch:{ Exception -> 0x0155 }
            boolean r0 = c     // Catch:{ Exception -> 0x0155 }
            if (r7 != r0) goto L_0x003a
            goto L_0x0155
        L_0x003a:
            if (r6 == 0) goto L_0x0043
            boolean r6 = r6.isConnected()     // Catch:{ Exception -> 0x0155 }
            if (r6 != r3) goto L_0x0043
            r1 = r3
        L_0x0043:
            c = r1     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r7 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            boolean r0 = c     // Catch:{ Exception -> 0x0155 }
            if (r0 == 0) goto L_0x0052
            java.lang.String r0 = "available"
            goto L_0x0054
        L_0x0052:
            java.lang.String r0 = "lost"
        L_0x0054:
            r1 = 10
            r7.<init>((int) r1, (int) r2, (java.lang.String) r0)     // Catch:{ Exception -> 0x0155 }
            r6.b(r7)     // Catch:{ Exception -> 0x0155 }
            goto L_0x0155
        L_0x005e:
            java.lang.String r0 = "android.os.action.DEVICE_IDLE_MODE_CHANGED"
            java.lang.String r5 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            boolean r0 = r0.equalsIgnoreCase(r5)     // Catch:{ Exception -> 0x0155 }
            if (r0 == 0) goto L_0x00a5
            java.lang.String r7 = "power"
            java.lang.Object r6 = r6.getSystemService(r7)     // Catch:{ Exception -> 0x0155 }
            boolean r7 = r6 instanceof android.os.PowerManager     // Catch:{ Exception -> 0x0155 }
            if (r7 == 0) goto L_0x0077
            r4 = r6
            android.os.PowerManager r4 = (android.os.PowerManager) r4     // Catch:{ Exception -> 0x0155 }
        L_0x0077:
            if (r4 == 0) goto L_0x0085
            com.inmobi.media.E3 r6 = com.inmobi.media.E3.a     // Catch:{ Exception -> 0x0155 }
            boolean r6 = r6.H()     // Catch:{ Exception -> 0x0155 }
            if (r6 == 0) goto L_0x0085
            boolean r1 = r4.isDeviceIdleMode()     // Catch:{ Exception -> 0x0155 }
        L_0x0085:
            boolean r6 = c     // Catch:{ Exception -> 0x0155 }
            if (r1 == r6) goto L_0x0155
            com.inmobi.media.E3 r6 = com.inmobi.media.E3.a     // Catch:{ Exception -> 0x0155 }
            boolean r6 = r6.H()     // Catch:{ Exception -> 0x0155 }
            if (r6 == 0) goto L_0x0155
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r7 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            java.lang.String r0 = java.lang.String.valueOf(r1)     // Catch:{ Exception -> 0x0155 }
            r1 = 11
            r7.<init>((int) r1, (int) r2, (java.lang.String) r0)     // Catch:{ Exception -> 0x0155 }
            r6.b(r7)     // Catch:{ Exception -> 0x0155 }
            goto L_0x0155
        L_0x00a5:
            java.lang.String r6 = "android.intent.action.USER_PRESENT"
            java.lang.String r0 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            boolean r6 = r6.equals(r0)     // Catch:{ Exception -> 0x0155 }
            r0 = 6
            if (r6 == 0) goto L_0x00c2
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r7 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            r1 = 100
            r7.<init>((int) r1, (int) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x0155 }
            r6.b(r7)     // Catch:{ Exception -> 0x0155 }
            goto L_0x0155
        L_0x00c2:
            java.lang.String r6 = "android.intent.action.ACTION_SHUTDOWN"
            java.lang.String r1 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            boolean r6 = r6.equals(r1)     // Catch:{ Exception -> 0x0155 }
            if (r6 == 0) goto L_0x0102
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r7 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            r7.<init>((int) r3, (int) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x0155 }
            r6.b(r7)     // Catch:{ Exception -> 0x0155 }
            java.util.concurrent.ConcurrentHashMap r6 = a     // Catch:{ Exception -> 0x0155 }
            java.util.Set r6 = r6.entrySet()     // Catch:{ Exception -> 0x0155 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x0155 }
        L_0x00e4:
            boolean r7 = r6.hasNext()     // Catch:{ Exception -> 0x0155 }
            if (r7 == 0) goto L_0x00fa
            java.lang.Object r7 = r6.next()     // Catch:{ Exception -> 0x0155 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x0155 }
            java.lang.Object r7 = r7.getKey()     // Catch:{ Exception -> 0x0155 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0155 }
            b(r7)     // Catch:{ Exception -> 0x0155 }
            goto L_0x00e4
        L_0x00fa:
            java.util.concurrent.ConcurrentHashMap r6 = a     // Catch:{ Exception -> 0x0155 }
            r6.clear()     // Catch:{ Exception -> 0x0155 }
            f4476b = r4     // Catch:{ Exception -> 0x0155 }
            goto L_0x0155
        L_0x0102:
            java.lang.String r6 = "android.intent.action.REBOOT"
            java.lang.String r1 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            boolean r6 = r6.equals(r1)     // Catch:{ Exception -> 0x0155 }
            if (r6 == 0) goto L_0x0143
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r7 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            r1 = 2
            r7.<init>((int) r1, (int) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x0155 }
            r6.b(r7)     // Catch:{ Exception -> 0x0155 }
            java.util.concurrent.ConcurrentHashMap r6 = a     // Catch:{ Exception -> 0x0155 }
            java.util.Set r6 = r6.entrySet()     // Catch:{ Exception -> 0x0155 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x0155 }
        L_0x0125:
            boolean r7 = r6.hasNext()     // Catch:{ Exception -> 0x0155 }
            if (r7 == 0) goto L_0x013b
            java.lang.Object r7 = r6.next()     // Catch:{ Exception -> 0x0155 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x0155 }
            java.lang.Object r7 = r7.getKey()     // Catch:{ Exception -> 0x0155 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0155 }
            b(r7)     // Catch:{ Exception -> 0x0155 }
            goto L_0x0125
        L_0x013b:
            java.util.concurrent.ConcurrentHashMap r6 = a     // Catch:{ Exception -> 0x0155 }
            r6.clear()     // Catch:{ Exception -> 0x0155 }
            f4476b = r4     // Catch:{ Exception -> 0x0155 }
            goto L_0x0155
        L_0x0143:
            com.inmobi.media.h7 r6 = com.inmobi.media.Kb.f()     // Catch:{ Exception -> 0x0155 }
            com.inmobi.media.b2 r0 = new com.inmobi.media.b2     // Catch:{ Exception -> 0x0155 }
            java.lang.String r7 = r7.getAction()     // Catch:{ Exception -> 0x0155 }
            r1 = 99
            r0.<init>((int) r1, (int) r2, (java.lang.String) r7)     // Catch:{ Exception -> 0x0155 }
            r6.b(r0)     // Catch:{ Exception -> 0x0155 }
        L_0x0155:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5772cc.a(android.content.Context, android.content.Intent):void");
    }
}
