package com.ironsource;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class g8 implements lf {
    @Nullable
    private final Boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f4791b;
    @Nullable
    private final o8 c;

    public g8(@Nullable Boolean bool, @Nullable Integer num, @Nullable o8 o8Var) {
        this.a = bool;
        this.f4791b = num;
        this.c = o8Var;
    }

    @NotNull
    public Object a() {
        Throwable r0 = Result.m4394exceptionOrNullimpl(new pa(this.a).a());
        if (r0 != null) {
            return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r0));
        }
        Boolean bool = this.a;
        return Result.m4391constructorimpl(bool != null ? new oa(bool.booleanValue()) : null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
        r1 = r9.f4791b;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b() {
        /*
            r9 = this;
            com.ironsource.o8 r0 = com.ironsource.o8.Second
            java.lang.Object r1 = r9.a(r0)
            java.lang.Throwable r1 = kotlin.Result.m4394exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x0015
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            return r0
        L_0x0015:
            java.lang.Boolean r1 = r9.a
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x0031
            java.lang.Integer r1 = r9.f4791b
            if (r1 == 0) goto L_0x0031
            com.ironsource.aq r8 = new com.ironsource.aq
            long r3 = r0.a((java.lang.Integer) r1)
            r7 = 0
            r5 = 0
            r6 = 2
            r2 = r8
            r2.<init>(r3, r5, r6, r7)
            goto L_0x0032
        L_0x0031:
            r8 = 0
        L_0x0032:
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.g8.b():java.lang.Object");
    }

    @NotNull
    public Object c() {
        nu nuVar;
        Integer num;
        Throwable r0 = Result.m4394exceptionOrNullimpl(a(this.c));
        if (r0 != null) {
            return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r0));
        }
        if (C8255OooO0o0.OooO0o(this.a, Boolean.TRUE) && (num = this.f4791b) != null) {
            int intValue = num.intValue();
            o8 o8Var = this.c;
            if (o8Var != null) {
                nuVar = new nu(intValue, o8Var);
                return Result.m4391constructorimpl(nuVar);
            }
        }
        nuVar = null;
        return Result.m4391constructorimpl(nuVar);
    }

    @Nullable
    public final Boolean d() {
        return this.a;
    }

    @Nullable
    public final Integer e() {
        return this.f4791b;
    }

    @Nullable
    public final o8 f() {
        return this.c;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g8(Boolean bool, Integer num, o8 o8Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : o8Var);
    }

    private final Object a(o8 o8Var) {
        return new h8(this.a, this.f4791b, o8Var).a();
    }
}
