package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class f0 {
    @NotNull
    public static final a c = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final u1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final jx f4746b;

    public static final class a {

        /* renamed from: com.ironsource.f0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0127a {
            public static final /* synthetic */ int[] a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.ironsource.nx[] r0 = com.ironsource.nx.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ironsource.nx r1 = com.ironsource.nx.BIDDER_SENSITIVE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ironsource.nx r1 = com.ironsource.nx.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.f0.a.C0127a.<clinit>():void");
            }
        }

        private a() {
        }

        @NotNull
        public final f0 a(@NotNull u1 u1Var, @NotNull jx jxVar) {
            C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
            C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
            int i = C0127a.a[(u1Var.d() ? nx.BIDDER_SENSITIVE : nx.DEFAULT).ordinal()];
            if (i == 1) {
                return new w7(u1Var, jxVar);
            }
            if (i == 2) {
                return u1Var.q() ? new ru(u1Var, jxVar) : new ja(u1Var, jxVar);
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b {
        @NotNull
        private final List<z> a = new ArrayList();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<z> f4747b = new ArrayList();
        @NotNull
        private final List<z> c = new ArrayList();
        private boolean d;

        @NotNull
        public final List<z> a() {
            return this.a;
        }

        @NotNull
        public final List<z> b() {
            return this.f4747b;
        }

        @NotNull
        public final List<z> c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return g() == 0;
        }

        public final boolean f() {
            return this.a.isEmpty() && this.c.isEmpty();
        }

        public final int g() {
            return this.c.size() + this.f4747b.size() + this.a.size();
        }

        public final void a(boolean z) {
            this.d = z;
        }
    }

    public static final class c {
        @Nullable
        private final z a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<z> f4748b;

        public c(@Nullable z zVar, @NotNull List<? extends z> list) {
            C8255OooO0o0.OooOOO0(list, "orderedInstances");
            this.a = zVar;
            this.f4748b = list;
        }

        public static /* synthetic */ c a(c cVar, z zVar, List<z> list, int i, Object obj) {
            if ((i & 1) != 0) {
                zVar = cVar.a;
            }
            if ((i & 2) != 0) {
                list = cVar.f4748b;
            }
            return cVar.a(zVar, list);
        }

        @NotNull
        public final List<z> b() {
            return this.f4748b;
        }

        @Nullable
        public final z c() {
            return this.a;
        }

        @NotNull
        public final List<z> d() {
            return this.f4748b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C8255OooO0o0.OooO0o(this.a, cVar.a) && C8255OooO0o0.OooO0o(this.f4748b, cVar.f4748b);
        }

        public int hashCode() {
            z zVar = this.a;
            return this.f4748b.hashCode() + ((zVar == null ? 0 : zVar.hashCode()) * 31);
        }

        @NotNull
        public String toString() {
            return "ShowSelection(instanceToShow=" + this.a + ", orderedInstances=" + this.f4748b + ')';
        }

        @NotNull
        public final c a(@Nullable z zVar, @NotNull List<? extends z> list) {
            C8255OooO0o0.OooOOO0(list, "orderedInstances");
            return new c(zVar, list);
        }

        @Nullable
        public final z a() {
            return this.a;
        }
    }

    public static final class d<T> implements Comparator {
        public final int compare(T t, T t2) {
            return eyd3OXAZgV.OooO0o0(Integer.valueOf(((z) t).h().l()), Integer.valueOf(((z) t2).h().l()));
        }
    }

    public f0(@NotNull u1 u1Var, @NotNull jx jxVar) {
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        this.a = u1Var;
        this.f4746b = jxVar;
    }

    private final List<z> b() {
        return OooOO0.o0000o0o(this.f4746b.b(), new d());
    }

    public abstract void a(@NotNull z zVar, @NotNull b bVar);

    public final boolean a() {
        int i;
        List<z> b2 = this.f4746b.b();
        if (!(b2 instanceof Collection) || !b2.isEmpty()) {
            i = 0;
            for (z v : b2) {
                if (v.v() && (i = i + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        return i >= this.a.k();
    }

    @NotNull
    public final c c() {
        T t;
        List<z> b2 = b();
        Iterator<T> it2 = b2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (((z) t).v()) {
                break;
            }
        }
        return new c((z) t, b2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0040 A[LOOP:0: B:1:0x0040->B:4:0x0050, LOOP_START] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.ironsource.f0.b d() {
        /*
            r3 = this;
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.ironsource.u1 r2 = r3.a
            com.ironsource.e1 r2 = r2.b()
            com.ironsource.mediationsdk.IronSource$AD_UNIT r2 = r2.a()
            java.lang.String r2 = r2.name()
            r1.append(r2)
            java.lang.String r2 = " waterfall size: "
            r1.append(r2)
            com.ironsource.jx r2 = r3.f4746b
            java.util.List r2 = r2.b()
            int r2 = r2.size()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.verbose(r1)
            com.ironsource.f0$b r0 = new com.ironsource.f0$b
            r0.<init>()
            com.ironsource.jx r1 = r3.f4746b
            java.util.List r1 = r1.b()
            java.util.Iterator r1 = r1.iterator()
        L_0x0040:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r1.next()
            com.ironsource.z r2 = (com.ironsource.z) r2
            boolean r2 = r3.b(r2, r0)
            if (r2 == 0) goto L_0x0040
        L_0x0052:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.f0.d():com.ironsource.f0$b");
    }

    private final boolean b(z zVar, b bVar) {
        IronLog ironLog;
        StringBuilder sb;
        String str;
        List<z> c2;
        if (zVar.u()) {
            ironLog = IronLog.INTERNAL;
            sb = new StringBuilder();
            sb.append(zVar.d().name());
            sb.append(" - Instance ");
            sb.append(zVar.p());
            str = " is failed to load";
        } else {
            if (zVar.v()) {
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.verbose(zVar.d().name() + " - Instance " + zVar.p() + " is already loaded");
                c2 = bVar.b();
            } else if (zVar.w()) {
                IronLog ironLog3 = IronLog.INTERNAL;
                ironLog3.verbose(zVar.d().name() + " - Instance " + zVar.p() + " still loading");
                c2 = bVar.c();
            } else if (a(zVar, this.f4746b)) {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(zVar.d().name());
                sb.append(" - Instance ");
                sb.append(zVar.p());
                str = " is not better than already loaded instances";
            } else {
                a(zVar, bVar);
                return a(bVar);
            }
            c2.add(zVar);
            return a(bVar);
        }
        sb.append(str);
        ironLog.verbose(sb.toString());
        return a(bVar);
    }

    public boolean a(@NotNull b bVar) {
        C8255OooO0o0.OooOOO0(bVar, "loadSelection");
        return bVar.g() >= this.a.k();
    }

    public final boolean a(@NotNull z zVar) {
        T t;
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        Iterator<T> it2 = b().iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (!((z) t).u()) {
                break;
            }
        }
        return C8255OooO0o0.OooO0o(t, zVar);
    }

    public boolean a(@NotNull z zVar, @NotNull jx jxVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        return false;
    }
}
