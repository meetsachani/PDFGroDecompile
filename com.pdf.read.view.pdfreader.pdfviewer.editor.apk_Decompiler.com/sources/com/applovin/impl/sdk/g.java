package com.applovin.impl.sdk;

import com.applovin.impl.g1;
import com.applovin.impl.q2;
import com.ironsource.m5;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class g {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3501b = new HashMap();
    private final Object c = new Object();
    private final Map d = new HashMap();
    private final Object e = new Object();

    public static class b {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final String f3502b;
        private final String c;
        private final String d;
        private final String e;
        private final String f;
        private final String g;
        private long h;
        private final ArrayDeque i;

        public String b() {
            return this.d;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.e;
        }

        public String e() {
            return this.f;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.f3502b;
        }

        public String h() {
            return this.f;
        }

        public c i() {
            return (c) this.i.getLast();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AdInfo{state='");
            sb.append(i());
            sb.append("', adUnitId='");
            sb.append(this.a);
            sb.append("', format='");
            sb.append(this.f3502b);
            sb.append("', adapterName='");
            sb.append(this.c);
            sb.append("', adapterClass='");
            sb.append(this.d);
            sb.append("', adapterVersion='");
            sb.append(this.e);
            sb.append("', bCode='");
            sb.append(this.f);
            sb.append("', creativeId='");
            sb.append(this.g);
            sb.append("', updated=");
            return C0810OooO0o.OooO(sb, this.h, '}');
        }

        private b(q2 q2Var, c cVar) {
            this.i = new ArrayDeque();
            this.a = q2Var.getAdUnitId();
            this.f3502b = q2Var.getFormat().getLabel();
            this.c = q2Var.c();
            this.d = q2Var.b();
            this.e = q2Var.z();
            this.f = q2Var.C();
            this.g = q2Var.getCreativeId();
            a(cVar);
        }

        public String a() {
            return this.a;
        }

        /* access modifiers changed from: private */
        public void a(c cVar) {
            this.h = System.currentTimeMillis();
            this.i.add(cVar);
        }
    }

    public enum c {
        LOADING("loading"),
        LOAD("load"),
        SHOW(m5.v),
        HIDE("hide"),
        CLICK("click"),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");
        
        private final String a;

        private c(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public interface d {
        void a(b bVar);
    }

    public g(k kVar) {
        this.a = kVar;
        a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        a(r2, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.impl.q2 r5, com.applovin.impl.sdk.g.c r6) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.e
            monitor-enter(r0)
            java.lang.String r1 = r5.C()     // Catch:{ all -> 0x0017 }
            java.util.Map r2 = r4.d     // Catch:{ all -> 0x0017 }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x0017 }
            com.applovin.impl.sdk.g$b r2 = (com.applovin.impl.sdk.g.b) r2     // Catch:{ all -> 0x0017 }
            if (r2 != 0) goto L_0x0025
            com.applovin.impl.sdk.g$c r2 = com.applovin.impl.sdk.g.c.DESTROY     // Catch:{ all -> 0x0017 }
            if (r6 != r2) goto L_0x0019
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            return
        L_0x0017:
            r5 = move-exception
            goto L_0x003e
        L_0x0019:
            com.applovin.impl.sdk.g$b r2 = new com.applovin.impl.sdk.g$b     // Catch:{ all -> 0x0017 }
            r3 = 0
            r2.<init>(r5, r6)     // Catch:{ all -> 0x0017 }
            java.util.Map r5 = r4.d     // Catch:{ all -> 0x0017 }
            r5.put(r1, r2)     // Catch:{ all -> 0x0017 }
            goto L_0x0030
        L_0x0025:
            com.applovin.impl.sdk.g$c r5 = r2.i()     // Catch:{ all -> 0x0017 }
            if (r5 != r6) goto L_0x002d
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            return
        L_0x002d:
            r2.a(r6)     // Catch:{ all -> 0x0017 }
        L_0x0030:
            com.applovin.impl.sdk.g$c r5 = com.applovin.impl.sdk.g.c.DESTROY     // Catch:{ all -> 0x0017 }
            if (r6 != r5) goto L_0x0039
            java.util.Map r5 = r4.d     // Catch:{ all -> 0x0017 }
            r5.remove(r1)     // Catch:{ all -> 0x0017 }
        L_0x0039:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            r4.a((com.applovin.impl.sdk.g.b) r2, (com.applovin.impl.sdk.g.c) r6)
            return
        L_0x003e:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.g.a(com.applovin.impl.q2, com.applovin.impl.sdk.g$c):void");
    }

    public void a() {
        synchronized (this.c) {
            try {
                for (c put : c.values()) {
                    this.f3501b.put(put, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar, Set set) {
        synchronized (this.c) {
            try {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    a((c) it2.next()).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar) {
        synchronized (this.c) {
            try {
                for (c a2 : this.f3501b.keySet()) {
                    a(a2).remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Set a(c cVar) {
        synchronized (this.c) {
            try {
                Set set = (Set) this.f3501b.get(cVar);
                if (g1.a((Object) set)) {
                    return set;
                }
                HashSet hashSet = new HashSet();
                return hashSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(b bVar, c cVar) {
        synchronized (this.c) {
            try {
                for (d a2 : a(cVar)) {
                    a2.a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
