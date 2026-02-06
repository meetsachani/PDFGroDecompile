package com.applovin.impl.sdk;

import com.applovin.impl.q2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class p {
    private final o a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3526b = new HashMap(5);
    private final Object c = new Object();
    private final Map d = Collections.synchronizedMap(new HashMap(5));
    private final Map e = Collections.synchronizedMap(new HashMap(5));

    public static class a {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final String f3527b;
        private final String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.f3527b = str2;
            this.c = str3;
        }

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.a(this)) {
                return false;
            }
            String b2 = b();
            String b3 = aVar.b();
            if (b2 != null ? !b2.equals(b3) : b3 != null) {
                return false;
            }
            String a2 = a();
            String a3 = aVar.a();
            if (a2 != null ? !a2.equals(a3) : a3 != null) {
                return false;
            }
            String c2 = c();
            String c3 = aVar.c();
            return c2 != null ? c2.equals(c3) : c3 == null;
        }

        public int hashCode() {
            String b2 = b();
            int i = 43;
            int hashCode = b2 == null ? 43 : b2.hashCode();
            String a2 = a();
            int hashCode2 = ((hashCode + 59) * 59) + (a2 == null ? 43 : a2.hashCode());
            String c2 = c();
            int i2 = hashCode2 * 59;
            if (c2 != null) {
                i = c2.hashCode();
            }
            return i2 + i;
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + b() + ", adapterName=" + a() + ", networkName=" + c() + ")";
        }

        public String a() {
            return this.f3527b;
        }
    }

    public p(k kVar) {
        this.a = kVar.O();
    }

    public String a(String str) {
        return (String) this.e.get(str);
    }

    public void b(q2 q2Var) {
        this.d.put(q2Var.getAdUnitId(), q2Var.O());
    }

    public void c(q2 q2Var) {
        synchronized (this.c) {
            try {
                if (o.a()) {
                    o oVar = this.a;
                    oVar.a("MediationWaterfallWinnerTracker", "Tracking winning ad: " + q2Var);
                }
                this.f3526b.put(q2Var.getAdUnitId(), new a(q2Var.C(), q2Var.c(), q2Var.getNetworkName()));
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.e.put(q2Var.getAdUnitId(), q2Var.O());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0078, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.impl.q2 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "Previous winner not cleared for ad: "
            java.lang.String r1 = "Clearing previous winning ad: "
            java.lang.Object r2 = r7.c
            monitor-enter(r2)
            java.lang.String r3 = r8.getAdUnitId()     // Catch:{ all -> 0x0025 }
            java.util.Map r4 = r7.f3526b     // Catch:{ all -> 0x0025 }
            java.lang.Object r4 = r4.get(r3)     // Catch:{ all -> 0x0025 }
            com.applovin.impl.sdk.p$a r4 = (com.applovin.impl.sdk.p.a) r4     // Catch:{ all -> 0x0025 }
            if (r4 != 0) goto L_0x0029
            boolean r8 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0025 }
            if (r8 == 0) goto L_0x0027
            com.applovin.impl.sdk.o r8 = r7.a     // Catch:{ all -> 0x0025 }
            java.lang.String r0 = "MediationWaterfallWinnerTracker"
            java.lang.String r1 = "No previous winner to clear."
            r8.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ all -> 0x0025 }
            goto L_0x0027
        L_0x0025:
            r8 = move-exception
            goto L_0x0079
        L_0x0027:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            return
        L_0x0029:
            java.lang.String r5 = r8.C()     // Catch:{ all -> 0x0025 }
            java.lang.String r6 = r4.b()     // Catch:{ all -> 0x0025 }
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x0056
            boolean r8 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0025 }
            if (r8 == 0) goto L_0x0050
            com.applovin.impl.sdk.o r8 = r7.a     // Catch:{ all -> 0x0025 }
            java.lang.String r0 = "MediationWaterfallWinnerTracker"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0025 }
            r5.<init>(r1)     // Catch:{ all -> 0x0025 }
            r5.append(r4)     // Catch:{ all -> 0x0025 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x0025 }
            r8.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ all -> 0x0025 }
        L_0x0050:
            java.util.Map r8 = r7.f3526b     // Catch:{ all -> 0x0025 }
            r8.remove(r3)     // Catch:{ all -> 0x0025 }
            goto L_0x0077
        L_0x0056:
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0077
            com.applovin.impl.sdk.o r1 = r7.a     // Catch:{ all -> 0x0025 }
            java.lang.String r3 = "MediationWaterfallWinnerTracker"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0025 }
            r5.<init>(r0)     // Catch:{ all -> 0x0025 }
            r5.append(r8)     // Catch:{ all -> 0x0025 }
            java.lang.String r8 = " , since it could have already been updated with a new ad: "
            r5.append(r8)     // Catch:{ all -> 0x0025 }
            r5.append(r4)     // Catch:{ all -> 0x0025 }
            java.lang.String r8 = r5.toString()     // Catch:{ all -> 0x0025 }
            r1.a((java.lang.String) r3, (java.lang.String) r8)     // Catch:{ all -> 0x0025 }
        L_0x0077:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            return
        L_0x0079:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.p.a(com.applovin.impl.q2):void");
    }

    public String b(String str) {
        return (String) this.d.get(str);
    }

    public a c(String str) {
        a aVar;
        synchronized (this.c) {
            aVar = (a) this.f3526b.get(str);
        }
        return aVar;
    }
}
