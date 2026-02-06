package com.applovin.impl.sdk.network;

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;

public class b implements AppLovinBroadcastManager.Receiver {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3521b;
    private final int c;
    private final c d;
    private final Object e = new Object();
    private final List f;
    private final Set g;
    private final List h;

    public class a implements AppLovinPostbackListener {
        final /* synthetic */ d a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AppLovinPostbackListener f3522b;

        public a(d dVar, AppLovinPostbackListener appLovinPostbackListener) {
            this.a = dVar;
            this.f3522b = appLovinPostbackListener;
        }

        public void onPostbackFailure(String str, int i) {
            o unused = b.this.f3521b;
            if (o.a()) {
                o a2 = b.this.f3521b;
                a2.d("PersistentPostbackManager", "Failed to submit postback: " + this.a + " with error code: " + i + "; will retry later...");
            }
            b.this.d(this.a);
            l2.a(this.f3522b, str, i);
            if (this.a.c() == 1) {
                b.this.a.E().a("dispatchPostback", str, i, (String) null);
            }
        }

        public void onPostbackSuccess(String str) {
            b.this.a(this.a);
            o unused = b.this.f3521b;
            if (o.a()) {
                o a2 = b.this.f3521b;
                a2.a("PersistentPostbackManager", "Successfully submit postback: " + this.a);
            }
            b.this.c();
            l2.a(this.f3522b, str);
        }
    }

    public b(k kVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = new HashSet();
        this.h = new ArrayList();
        if (kVar != null) {
            this.a = kVar;
            this.f3521b = kVar.O();
            int intValue = ((Integer) kVar.a(l4.D2)).intValue();
            this.c = intValue;
            if (((Boolean) kVar.a(l4.G2)).booleanValue()) {
                c cVar = new c(this, kVar);
                this.d = cVar;
                arrayList.addAll(cVar.a(intValue));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                return;
            }
            this.d = null;
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.e) {
            try {
                if (((Boolean) this.a.a(l4.F2)).booleanValue()) {
                    arrayList.ensureCapacity(this.h.size());
                    arrayList.addAll(this.h);
                } else {
                    arrayList.ensureCapacity(this.f.size());
                    arrayList.addAll(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public void e(d dVar) {
        a(dVar, true);
    }

    public void onReceive(Intent intent, Map map) {
        this.a.q0().a((w4) this.d, r5.b.OTHER);
    }

    private void c(d dVar) {
        synchronized (this.e) {
            while (this.f.size() > this.c) {
                try {
                    this.f.remove(0);
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.f.add(dVar);
        }
        if (o.a()) {
            o oVar = this.f3521b;
            oVar.a("PersistentPostbackManager", "Enqueued postback: " + dVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        synchronized (this.e) {
            try {
                Iterator it2 = new ArrayList(this.f).iterator();
                while (it2.hasNext()) {
                    b((d) it2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(d dVar, AppLovinPostbackListener appLovinPostbackListener) {
        synchronized (this.e) {
            c(dVar);
            a(dVar, appLovinPostbackListener);
        }
    }

    public void a(d dVar, boolean z) {
        a(dVar, z, (AppLovinPostbackListener) null);
    }

    public void a(d dVar, boolean z, AppLovinPostbackListener appLovinPostbackListener) {
        if (!TextUtils.isEmpty(dVar.k())) {
            if (z) {
                dVar.a();
            }
            a((Runnable) new C3429HISPj7KHQ7(this, 5, dVar, appLovinPostbackListener), a7.h(), dVar.m());
        } else if (o.a()) {
            this.f3521b.b("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
        }
    }

    public void b() {
        a((Runnable) new C3381OooO0Oo(this, 18), true, false);
    }

    private void b(d dVar) {
        a(dVar, (AppLovinPostbackListener) null);
    }

    /* access modifiers changed from: private */
    public void c() {
        synchronized (this.e) {
            try {
                for (d b2 : this.h) {
                    b(b2);
                }
                this.h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public void d(d dVar) {
        synchronized (this.e) {
            this.g.remove(dVar);
            this.h.add(dVar);
        }
    }

    public void a() {
        synchronized (this.e) {
            this.f.clear();
            this.h.clear();
        }
        this.a.q0().a((w4) this.d, r5.b.OTHER);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0082, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0087, code lost:
        r0 = (java.lang.Integer) r4.a.a(com.applovin.impl.l4.C2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0099, code lost:
        if (r5.c() <= r0.intValue()) goto L_0x00c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009f, code lost:
        if (com.applovin.impl.sdk.o.a() == false) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a1, code lost:
        r6 = r4.f3521b;
        r6.k("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + r0 + ". Dequeuing postback: " + r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00be, code lost:
        a(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c1, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c2, code lost:
        r0 = r4.e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c4, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r4.g.add(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ca, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00cf, code lost:
        if (r5.j() == null) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00d1, code lost:
        r0 = new org.json.JSONObject(r5.j());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00db, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dc, code lost:
        r0 = com.applovin.impl.sdk.network.e.b(r4.a).b(r5.k()).a(r5.d()).b(r5.i()).c(r5.h()).a(r5.g()).a(r0).b(r5.o()).a(r5.n()).a(r5.f()).h(r5.p()).e(r5.e()).a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x013e, code lost:
        if (com.applovin.impl.sdk.o.a() == false) goto L_0x0155;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0140, code lost:
        r1 = r4.f3521b;
        r1.a("PersistentPostbackManager", "Submitting postback: " + r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0155, code lost:
        r4.a.f0().dispatchPostbackRequest(r0, new com.applovin.impl.sdk.network.b.a(r4, r5, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0163, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.applovin.impl.sdk.network.d r5, com.applovin.sdk.AppLovinPostbackListener r6) {
        /*
            r4 = this;
            java.lang.String r0 = "Skipping in progress postback: "
            boolean r1 = com.applovin.impl.sdk.o.a()
            if (r1 == 0) goto L_0x001d
            com.applovin.impl.sdk.o r1 = r4.f3521b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Preparing to submit postback: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "PersistentPostbackManager"
            r1.a((java.lang.String) r3, (java.lang.String) r2)
        L_0x001d:
            com.applovin.impl.sdk.k r1 = r4.a
            boolean r1 = r1.E0()
            if (r1 == 0) goto L_0x003b
            boolean r1 = r5.m()
            if (r1 != 0) goto L_0x003b
            boolean r5 = com.applovin.impl.sdk.o.a()
            if (r5 == 0) goto L_0x003a
            com.applovin.impl.sdk.o r5 = r4.f3521b
            java.lang.String r6 = "PersistentPostbackManager"
            java.lang.String r0 = "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards"
            r5.a((java.lang.String) r6, (java.lang.String) r0)
        L_0x003a:
            return
        L_0x003b:
            java.lang.String r1 = r5.k()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0055
            boolean r5 = com.applovin.impl.sdk.o.a()
            if (r5 == 0) goto L_0x0054
            com.applovin.impl.sdk.o r5 = r4.f3521b
            java.lang.String r6 = "PersistentPostbackManager"
            java.lang.String r0 = "Skipping empty postback dispatch..."
            r5.b(r6, r0)
        L_0x0054:
            return
        L_0x0055:
            java.lang.Object r1 = r4.e
            monitor-enter(r1)
            java.util.Set r2 = r4.g     // Catch:{ all -> 0x007e }
            boolean r2 = r2.contains(r5)     // Catch:{ all -> 0x007e }
            if (r2 == 0) goto L_0x0083
            boolean r6 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x007e }
            if (r6 == 0) goto L_0x0081
            com.applovin.impl.sdk.o r6 = r4.f3521b     // Catch:{ all -> 0x007e }
            java.lang.String r2 = "PersistentPostbackManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r3.<init>(r0)     // Catch:{ all -> 0x007e }
            java.lang.String r5 = r5.k()     // Catch:{ all -> 0x007e }
            r3.append(r5)     // Catch:{ all -> 0x007e }
            java.lang.String r5 = r3.toString()     // Catch:{ all -> 0x007e }
            r6.a((java.lang.String) r2, (java.lang.String) r5)     // Catch:{ all -> 0x007e }
            goto L_0x0081
        L_0x007e:
            r5 = move-exception
            goto L_0x0167
        L_0x0081:
            monitor-exit(r1)     // Catch:{ all -> 0x007e }
            return
        L_0x0083:
            r5.l()     // Catch:{ all -> 0x007e }
            monitor-exit(r1)     // Catch:{ all -> 0x007e }
            com.applovin.impl.sdk.k r0 = r4.a
            com.applovin.impl.l4 r1 = com.applovin.impl.l4.C2
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r5.c()
            int r2 = r0.intValue()
            if (r1 <= r2) goto L_0x00c2
            boolean r6 = com.applovin.impl.sdk.o.a()
            if (r6 == 0) goto L_0x00be
            com.applovin.impl.sdk.o r6 = r4.f3521b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Exceeded maximum persisted attempt count of "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ". Dequeuing postback: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "PersistentPostbackManager"
            r6.k(r1, r0)
        L_0x00be:
            r4.a((com.applovin.impl.sdk.network.d) r5)
            return
        L_0x00c2:
            java.lang.Object r0 = r4.e
            monitor-enter(r0)
            java.util.Set r1 = r4.g     // Catch:{ all -> 0x0164 }
            r1.add(r5)     // Catch:{ all -> 0x0164 }
            monitor-exit(r0)     // Catch:{ all -> 0x0164 }
            java.util.Map r0 = r5.j()
            if (r0 == 0) goto L_0x00db
            org.json.JSONObject r0 = new org.json.JSONObject
            java.util.Map r1 = r5.j()
            r0.<init>(r1)
            goto L_0x00dc
        L_0x00db:
            r0 = 0
        L_0x00dc:
            com.applovin.impl.sdk.k r1 = r4.a
            com.applovin.impl.sdk.network.e$a r1 = com.applovin.impl.sdk.network.e.b(r1)
            java.lang.String r2 = r5.k()
            com.applovin.impl.sdk.network.e$a r1 = r1.b((java.lang.String) r2)
            java.lang.String r2 = r5.d()
            com.applovin.impl.sdk.network.e$a r1 = r1.a((java.lang.String) r2)
            java.util.Map r2 = r5.i()
            com.applovin.impl.sdk.network.e$a r1 = r1.b((java.util.Map) r2)
            java.lang.String r2 = r5.h()
            com.applovin.impl.sdk.network.e$a r1 = r1.c((java.lang.String) r2)
            java.util.Map r2 = r5.g()
            com.applovin.impl.sdk.network.e$a r1 = r1.a((java.util.Map) r2)
            com.applovin.impl.sdk.network.e$a r0 = r1.a((org.json.JSONObject) r0)
            boolean r1 = r5.o()
            com.applovin.impl.sdk.network.e$a r0 = r0.b(r1)
            boolean r1 = r5.n()
            com.applovin.impl.sdk.network.e$a r0 = r0.a((boolean) r1)
            com.applovin.impl.i4$a r1 = r5.f()
            com.applovin.impl.sdk.network.e$a r0 = r0.a((com.applovin.impl.i4.a) r1)
            boolean r1 = r5.p()
            com.applovin.impl.sdk.network.e$a r0 = r0.h(r1)
            java.lang.String r1 = r5.e()
            com.applovin.impl.sdk.network.e$a r0 = r0.e((java.lang.String) r1)
            com.applovin.impl.sdk.network.e r0 = r0.a()
            boolean r1 = com.applovin.impl.sdk.o.a()
            if (r1 == 0) goto L_0x0155
            com.applovin.impl.sdk.o r1 = r4.f3521b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Submitting postback: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "PersistentPostbackManager"
            r1.a((java.lang.String) r3, (java.lang.String) r2)
        L_0x0155:
            com.applovin.impl.sdk.k r1 = r4.a
            com.applovin.impl.sdk.network.PostbackServiceImpl r1 = r1.f0()
            com.applovin.impl.sdk.network.b$a r2 = new com.applovin.impl.sdk.network.b$a
            r2.<init>(r5, r6)
            r1.dispatchPostbackRequest(r0, r2)
            return
        L_0x0164:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0164 }
            throw r5
        L_0x0167:
            monitor-exit(r1)     // Catch:{ all -> 0x007e }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.network.b.a(com.applovin.impl.sdk.network.d, com.applovin.sdk.AppLovinPostbackListener):void");
    }

    /* access modifiers changed from: private */
    public void a(d dVar) {
        synchronized (this.e) {
            this.g.remove(dVar);
            this.f.remove(dVar);
        }
        if (o.a()) {
            o oVar = this.f3521b;
            oVar.a("PersistentPostbackManager", "Dequeued postback: " + dVar);
        }
    }

    private void a(Runnable runnable, boolean z, boolean z2) {
        if (z) {
            this.a.q0().a((w4) new f6(this.a, z2, "runPostbackTask", runnable), r5.b.OTHER);
            return;
        }
        runnable.run();
    }
}
