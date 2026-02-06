package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AppLovinBroadcastManager {
    private static final Map a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final Map f3477b = new HashMap();
    private static final ArrayList c = new ArrayList();
    private static final Handler d = new a(Looper.getMainLooper());

    public interface Receiver {
        void onReceive(Intent intent, Map<String, Object> map);
    }

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            if (message.what == 1) {
                AppLovinBroadcastManager.b();
            } else {
                super.handleMessage(message);
            }
        }
    }

    public static class b {
        final Intent a;

        /* renamed from: b  reason: collision with root package name */
        final Map f3478b;
        final List c;

        public b(Intent intent, Map map, List list) {
            this.a = intent;
            this.f3478b = map;
            this.c = list;
        }
    }

    public static class c {
        final IntentFilter a;

        /* renamed from: b  reason: collision with root package name */
        final Receiver f3479b;
        boolean c;
        boolean d;

        public c(IntentFilter intentFilter, Receiver receiver) {
            this.a = intentFilter;
            this.f3479b = receiver;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
        if (r0 >= r2) goto L_0x0000;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        r1 = r3[r0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001d, code lost:
        if (r1 != null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0020, code lost:
        r4 = r1.c.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r4.hasNext() == false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002c, code lost:
        r5 = (com.applovin.impl.sdk.AppLovinBroadcastManager.c) r4.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0032, code lost:
        if (r5 == null) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0036, code lost:
        if (r5.d != false) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        r5.f3479b.onReceive(r1.a, r1.f3478b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
        r0 = r0 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b() {
        /*
        L_0x0000:
            java.util.Map r0 = a
            monitor-enter(r0)
            java.util.ArrayList r1 = c     // Catch:{ all -> 0x000d }
            int r2 = r1.size()     // Catch:{ all -> 0x000d }
            if (r2 > 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r1 = move-exception
            goto L_0x0045
        L_0x000f:
            com.applovin.impl.sdk.AppLovinBroadcastManager$b[] r3 = new com.applovin.impl.sdk.AppLovinBroadcastManager.b[r2]     // Catch:{ all -> 0x000d }
            r1.toArray(r3)     // Catch:{ all -> 0x000d }
            r1.clear()     // Catch:{ all -> 0x000d }
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            r0 = 0
        L_0x0019:
            if (r0 >= r2) goto L_0x0000
            r1 = r3[r0]
            if (r1 != 0) goto L_0x0020
            goto L_0x0042
        L_0x0020:
            java.util.List r4 = r1.c
            java.util.Iterator r4 = r4.iterator()
        L_0x0026:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0042
            java.lang.Object r5 = r4.next()
            com.applovin.impl.sdk.AppLovinBroadcastManager$c r5 = (com.applovin.impl.sdk.AppLovinBroadcastManager.c) r5
            if (r5 == 0) goto L_0x0026
            boolean r6 = r5.d
            if (r6 != 0) goto L_0x0026
            com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver r5 = r5.f3479b
            android.content.Intent r6 = r1.a
            java.util.Map r7 = r1.f3478b
            r5.onReceive(r6, r7)
            goto L_0x0026
        L_0x0042:
            int r0 = r0 + 1
            goto L_0x0019
        L_0x0045:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.AppLovinBroadcastManager.b():void");
    }

    public static void registerReceiver(Receiver receiver, IntentFilter intentFilter) {
        Map map = a;
        synchronized (map) {
            try {
                c cVar = new c(intentFilter, receiver);
                ArrayList arrayList = (ArrayList) map.get(receiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    map.put(receiver, arrayList);
                }
                arrayList.add(cVar);
                Iterator<String> actionsIterator = intentFilter.actionsIterator();
                while (actionsIterator.hasNext()) {
                    String next = actionsIterator.next();
                    Map map2 = f3477b;
                    ArrayList arrayList2 = (ArrayList) map2.get(next);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        map2.put(next, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean sendBroadcast(android.content.Intent r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            java.util.Map r0 = a
            monitor-enter(r0)
            java.util.List r1 = a(r4)     // Catch:{ all -> 0x000c }
            if (r1 != 0) goto L_0x000e
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            r4 = 0
            return r4
        L_0x000c:
            r4 = move-exception
            goto L_0x0026
        L_0x000e:
            java.util.ArrayList r2 = c     // Catch:{ all -> 0x000c }
            com.applovin.impl.sdk.AppLovinBroadcastManager$b r3 = new com.applovin.impl.sdk.AppLovinBroadcastManager$b     // Catch:{ all -> 0x000c }
            r3.<init>(r4, r5, r1)     // Catch:{ all -> 0x000c }
            r2.add(r3)     // Catch:{ all -> 0x000c }
            android.os.Handler r4 = d     // Catch:{ all -> 0x000c }
            r5 = 1
            boolean r1 = r4.hasMessages(r5)     // Catch:{ all -> 0x000c }
            if (r1 != 0) goto L_0x0024
            r4.sendEmptyMessage(r5)     // Catch:{ all -> 0x000c }
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r5
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcast(android.content.Intent, java.util.Map):boolean");
    }

    public static void sendBroadcastSync(Intent intent, Map<String, Object> map) {
        List<c> a2 = a(intent);
        if (a2 != null) {
            for (c cVar : a2) {
                if (!cVar.d) {
                    cVar.f3479b.onReceive(intent, map);
                }
            }
        }
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent intent, Map<String, Object> map) {
        if (sendBroadcast(intent, map)) {
            b();
        }
    }

    public static boolean sendBroadcastWithAdObject(String str, Object obj) {
        HashMap hashMap = new HashMap(1);
        hashMap.put("ad", obj);
        return sendBroadcast(new Intent(str), hashMap);
    }

    public static void unregisterReceiver(Receiver receiver) {
        Map map = a;
        synchronized (map) {
            try {
                List<c> list = (List) map.remove(receiver);
                if (list != null) {
                    for (c cVar : list) {
                        cVar.d = true;
                        Iterator<String> actionsIterator = cVar.a.actionsIterator();
                        while (actionsIterator.hasNext()) {
                            String next = actionsIterator.next();
                            List list2 = (List) f3477b.get(next);
                            if (list2 != null) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (((c) it2.next()).f3479b == receiver) {
                                        cVar.d = true;
                                        it2.remove();
                                    }
                                }
                                if (list2.size() <= 0) {
                                    f3477b.remove(next);
                                }
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    private static List a(Intent intent) {
        synchronized (a) {
            try {
                String action = intent.getAction();
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                List<c> list = (List) f3477b.get(action);
                if (list == null) {
                    return null;
                }
                ArrayList<c> arrayList = null;
                for (c cVar : list) {
                    if (!cVar.c) {
                        if (cVar.a.match(action, (String) null, scheme, data, categories, "AppLovinBroadcastManager") >= 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                            }
                            arrayList.add(cVar);
                            cVar.c = true;
                        }
                    }
                }
                if (arrayList == null) {
                    return null;
                }
                for (c cVar2 : arrayList) {
                    cVar2.c = false;
                }
                return arrayList;
            } finally {
            }
        }
    }
}
