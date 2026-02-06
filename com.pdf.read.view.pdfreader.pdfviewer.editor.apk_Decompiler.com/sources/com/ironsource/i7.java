package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class i7 {
    @NotNull
    public static final a c = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final b a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j6 f4833b;

    public static final class a {

        /* renamed from: com.ironsource.i7$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0130a {
            public static final /* synthetic */ int[] a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.ironsource.i7$c[] r0 = com.ironsource.i7.c.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ironsource.i7$c r1 = com.ironsource.i7.c.TIMED_LOAD     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ironsource.i7$c r1 = com.ironsource.i7.c.TIMED_SHOW     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.i7.a.C0130a.<clinit>():void");
            }
        }

        private a() {
        }

        @NotNull
        public final i7 a(@NotNull m1 m1Var, @NotNull w6 w6Var, @NotNull b bVar, @NotNull j6 j6Var, @NotNull l7 l7Var, @NotNull n6 n6Var) {
            C8255OooO0o0.OooOOO0(m1Var, "adTools");
            C8255OooO0o0.OooOOO0(w6Var, "bannerContainer");
            C8255OooO0o0.OooOOO0(bVar, "config");
            C8255OooO0o0.OooOOO0(j6Var, "bannerAdProperties");
            C8255OooO0o0.OooOOO0(l7Var, "bannerStrategyListener");
            C8255OooO0o0.OooOOO0(n6Var, "createBannerAdUnitFactory");
            int i = C0130a.a[bVar.e().ordinal()];
            if (i == 1) {
                return new bw(m1Var, w6Var, bVar, j6Var, l7Var, n6Var);
            }
            if (i == 2) {
                return new cw(m1Var, w6Var, bVar, j6Var, l7Var, n6Var);
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b {
        @NotNull
        private final c a;

        /* renamed from: b  reason: collision with root package name */
        private final long f4834b;
        private final boolean c;

        public b(@NotNull c cVar, long j, boolean z) {
            C8255OooO0o0.OooOOO0(cVar, "strategyType");
            this.a = cVar;
            this.f4834b = j;
            this.c = z;
        }

        public static /* synthetic */ b a(b bVar, c cVar, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = bVar.a;
            }
            if ((i & 2) != 0) {
                j = bVar.f4834b;
            }
            if ((i & 4) != 0) {
                z = bVar.c;
            }
            return bVar.a(cVar, j, z);
        }

        public final long b() {
            return this.f4834b;
        }

        public final boolean c() {
            return this.c;
        }

        public final long d() {
            return this.f4834b;
        }

        @NotNull
        public final c e() {
            return this.a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.f4834b == bVar.f4834b && this.c == bVar.c;
        }

        public final boolean f() {
            return this.c;
        }

        public int hashCode() {
            int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(this.a.hashCode() * 31, 31, this.f4834b);
            boolean z = this.c;
            if (z) {
                z = true;
            }
            return DxDJysLV5r + (z ? 1 : 0);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Config(strategyType=");
            sb.append(this.a);
            sb.append(", refreshInterval=");
            sb.append(this.f4834b);
            sb.append(", isAutoRefreshEnabled=");
            return C2371HISPj7KHQ7.OooO0oo(sb, this.c, ')');
        }

        @NotNull
        public final b a(@NotNull c cVar, long j, boolean z) {
            C8255OooO0o0.OooOOO0(cVar, "strategyType");
            return new b(cVar, j, z);
        }

        @NotNull
        public final c a() {
            return this.a;
        }
    }

    public enum c {
        TIMED_LOAD,
        TIMED_SHOW
    }

    public i7(@NotNull b bVar, @NotNull j6 j6Var) {
        C8255OooO0o0.OooOOO0(bVar, "config");
        C8255OooO0o0.OooOOO0(j6Var, "bannerAdProperties");
        this.a = bVar;
        this.f4833b = j6Var;
    }

    public abstract void c();

    public final boolean d() {
        Boolean i = this.f4833b.i();
        return i != null ? i.booleanValue() : this.a.f();
    }

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public final long i() {
        Long j = this.f4833b.j();
        return j != null ? j.longValue() : this.a.d();
    }
}
