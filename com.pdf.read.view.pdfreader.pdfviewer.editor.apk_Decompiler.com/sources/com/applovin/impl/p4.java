package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class p4 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3426b = new HashMap();
    private final Object c = new Object();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.applovin.impl.p4$b[] r0 = com.applovin.impl.p4.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.impl.p4$b r1 = com.applovin.impl.p4.b.AD_FORMAT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.impl.p4$b r1 = com.applovin.impl.p4.b.AD_UNIT_ID     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.impl.p4$b r1 = com.applovin.impl.p4.b.ALL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.p4.a.<clinit>():void");
        }
    }

    public enum b {
        AD_FORMAT,
        AD_UNIT_ID,
        ALL
    }

    public static class c {
        /* access modifiers changed from: private */
        public final q4 a;

        /* renamed from: b  reason: collision with root package name */
        private final long f3428b;
        private final long c;

        public /* synthetic */ c(q4 q4Var, long j, a aVar) {
            this(q4Var, j);
        }

        /* access modifiers changed from: private */
        public boolean d() {
            return SystemClock.elapsedRealtime() - this.c > this.f3428b;
        }

        public boolean a(Object obj) {
            return obj instanceof c;
        }

        public q4 c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.a((Object) this) || b() != cVar.b() || a() != cVar.a()) {
                return false;
            }
            q4 c2 = c();
            q4 c3 = cVar.c();
            return c2 != null ? c2.equals(c3) : c3 == null;
        }

        public int hashCode() {
            long b2 = b();
            long a2 = a();
            q4 c2 = c();
            return ((((((int) (b2 ^ (b2 >>> 32))) + 59) * 59) + ((int) ((a2 >>> 32) ^ a2))) * 59) + (c2 == null ? 43 : c2.hashCode());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SignalCacheManager.SignalWrapper(signal=");
            sb.append(c());
            sb.append(", expirationTimeMillis=");
            sb.append(b());
            sb.append(", cacheTimestampMillis=");
            return C2371HISPj7KHQ7.OooO0o(sb, a(), ")");
        }

        private c(q4 q4Var, long j) {
            this.a = q4Var;
            this.f3428b = j;
            this.c = SystemClock.elapsedRealtime();
        }

        public long b() {
            return this.f3428b;
        }

        public long a() {
            return this.c;
        }
    }

    public p4(k kVar) {
        this.a = kVar;
    }

    public void a(q4 q4Var, r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        if (q4Var != null) {
            long u = r4Var.u();
            if (u > 0) {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("SignalCacheManager", "Caching signal for: " + r4Var);
                }
                String a2 = a(r4Var, str, maxAdFormat);
                c cVar = new c(q4Var, u, (a) null);
                synchronized (this.c) {
                    this.f3426b.put(a2, cVar);
                }
            }
        }
    }

    public q4 b(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String a2 = a(r4Var, str, maxAdFormat);
        synchronized (this.c) {
            try {
                c cVar = (c) this.f3426b.get(a2);
                if (cVar == null) {
                    return null;
                }
                if (cVar.d()) {
                    this.f3426b.remove(a2);
                    return null;
                }
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("SignalCacheManager", "Returning cached signal for: " + r4Var);
                }
                q4 b2 = cVar.a;
                return b2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String c2 = r4Var.c();
        int i = a.a[r4Var.t().ordinal()];
        if (i == 1) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(c2, "_");
            OooOO0o.append(maxAdFormat.getLabel());
            return OooOO0o.toString();
        } else if (i != 2) {
            return c2;
        } else {
            return C0810OooO0o.OooO0oo(c2, "_", str);
        }
    }
}
