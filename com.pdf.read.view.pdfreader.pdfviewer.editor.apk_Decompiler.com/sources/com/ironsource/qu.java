package com.ironsource;

import com.ironsource.nf;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class qu implements nf, nf.a {
    @NotNull
    private final s9 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final mi f5091b;
    @NotNull
    private final Map<String, nu> c = new LinkedHashMap();

    public static final class a {
        private int a;

        /* renamed from: b  reason: collision with root package name */
        private long f5092b;
        @Nullable
        private Long c;

        public a(int i, long j, @Nullable Long l) {
            this.a = i;
            this.f5092b = j;
            this.c = l;
        }

        public final int a() {
            return this.a;
        }

        public final long b() {
            return this.f5092b;
        }

        @Nullable
        public final Long c() {
            return this.c;
        }

        public final int d() {
            return this.a;
        }

        public final long e() {
            return this.f5092b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f5092b == aVar.f5092b && C8255OooO0o0.OooO0o(this.c, aVar.c);
        }

        @Nullable
        public final Long f() {
            return this.c;
        }

        public int hashCode() {
            int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(Integer.hashCode(this.a) * 31, 31, this.f5092b);
            Long l = this.c;
            return DxDJysLV5r + (l == null ? 0 : l.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.a + ", currentTime=" + this.f5092b + ", currentTimeThreshold=" + this.c + ')';
        }

        @NotNull
        public final a a(int i, long j, @Nullable Long l) {
            return new a(i, j, l);
        }

        public static /* synthetic */ a a(a aVar, int i, long j, Long l, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.a;
            }
            if ((i2 & 2) != 0) {
                j = aVar.f5092b;
            }
            if ((i2 & 4) != 0) {
                l = aVar.c;
            }
            return aVar.a(i, j, l);
        }

        public final void a(int i) {
            this.a = i;
        }

        public final void a(long j) {
            this.f5092b = j;
        }

        public final void a(@Nullable Long l) {
            this.c = l;
        }
    }

    public qu(@NotNull s9 s9Var, @NotNull mi miVar) {
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        C8255OooO0o0.OooOOO0(miVar, "serviceDataRepository");
        this.a = s9Var;
        this.f5091b = miVar;
    }

    private final a c(String str) {
        return new a(this.f5091b.a(str), this.a.a(), this.f5091b.b(str));
    }

    @NotNull
    public n8 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        nu nuVar = this.c.get(str);
        if (nuVar == null) {
            return new n8(false, (p8) null, 2, (C8263OyIbF7L6XB) null);
        }
        return a(nuVar, str) ? new n8(true, p8.ShowCount) : new n8(false, (p8) null, 2, (C8263OyIbF7L6XB) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        if (r4 >= (r2 != null ? r2.longValue() : 0)) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "identifier"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.util.Map<java.lang.String, com.ironsource.nu> r0 = r8.c
            java.lang.Object r0 = r0.get(r9)
            com.ironsource.nu r0 = (com.ironsource.nu) r0
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            com.ironsource.qu$a r1 = r8.c(r9)
            int r2 = r1.d()
            r3 = 1
            if (r2 == 0) goto L_0x0030
            long r4 = r1.e()
            java.lang.Long r2 = r1.f()
            if (r2 == 0) goto L_0x002a
            long r6 = r2.longValue()
            goto L_0x002c
        L_0x002a:
            r6 = 0
        L_0x002c:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x0047
        L_0x0030:
            long r4 = r1.e()
            com.ironsource.o8 r0 = r0.b()
            r2 = 0
            long r6 = com.ironsource.o8.a(r0, r2, r3, r2)
            long r6 = r6 + r4
            com.ironsource.mi r0 = r8.f5091b
            r0.a((long) r6, (java.lang.String) r9)
            r0 = 0
            r1.a((int) r0)
        L_0x0047:
            int r0 = r1.d()
            int r0 = r0 + r3
            r1.a((int) r0)
            com.ironsource.mi r0 = r8.f5091b
            int r1 = r1.d()
            r0.a((int) r1, (java.lang.String) r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qu.b(java.lang.String):void");
    }

    @NotNull
    public Object a(@NotNull String str, @NotNull p8 p8Var, @NotNull lf lfVar) {
        Object HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "identifier");
        C8255OooO0o0.OooOOO0(p8Var, "cappingType");
        C8255OooO0o0.OooOOO0(lfVar, "cappingConfig");
        Object c2 = lfVar.c();
        if (Result.m4398isSuccessimpl(c2)) {
            nu nuVar = (nu) c2;
            if (nuVar != null) {
                this.c.put(str, nuVar);
            }
        } else {
            Throwable r2 = Result.m4394exceptionOrNullimpl(c2);
            if (r2 != null) {
                HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(r2);
                return Result.m4391constructorimpl(HISPj7KHQ7);
            }
        }
        HISPj7KHQ7 = Unit.INSTANCE;
        return Result.m4391constructorimpl(HISPj7KHQ7);
    }

    @NotNull
    public final Map<String, nu> a() {
        return this.c;
    }

    private final boolean a(nu nuVar, String str) {
        a c2 = c(str);
        Long f = c2.f();
        if (f == null) {
            return false;
        }
        return c2.d() >= nuVar.a() && this.a.a() < f.longValue();
    }
}
