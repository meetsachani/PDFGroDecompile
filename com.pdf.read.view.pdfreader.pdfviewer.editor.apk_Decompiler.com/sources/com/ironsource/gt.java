package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.fi;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.s9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class gt implements fi, fi.a {
    @NotNull
    private final ht a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ys f4800b;
    @NotNull
    private final s9 c;
    private int d;
    private long e;

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f4801b = -1;
        public static final int c = 0;
        public static final long d = -1;

        private a() {
        }
    }

    public gt(@NotNull ht htVar, @NotNull ys ysVar, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(htVar, d9.a.k);
        C8255OooO0o0.OooOOO0(ysVar, "initResponseStorage");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = htVar;
        this.f4800b = ysVar;
        this.c = s9Var;
        this.d = -1;
        this.e = -1;
    }

    private final int b(Context context, ht htVar) {
        int b2 = htVar.b(context, 0) + 1;
        htVar.a(context, b2);
        return b2;
    }

    public long a() {
        return this.e;
    }

    public int c() {
        return this.d;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gt(ht htVar, ys ysVar, s9 s9Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(htVar, (i & 2) != 0 ? new zs() : ysVar, (i & 4) != 0 ? new s9.a() : s9Var);
    }

    private final long a(Context context, ht htVar) {
        long a2 = htVar.a(context, -1);
        if (this.f4800b.a(context) || a2 != -1) {
            return a2;
        }
        long a3 = this.c.a();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("set first session timestamp = " + a3);
        htVar.b(context, a3);
        return a3;
    }

    @NotNull
    public String b() {
        String sessionId = IronSourceUtils.getSessionId();
        C8255OooO0o0.OooOO0o(sessionId, "getSessionId()");
        return sessionId;
    }

    public void a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.d = b(context, this.a);
        this.e = a(context, this.a);
    }
}
