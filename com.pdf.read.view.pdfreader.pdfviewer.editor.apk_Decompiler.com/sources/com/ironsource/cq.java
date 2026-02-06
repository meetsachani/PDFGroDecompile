package com.ironsource;

import com.ironsource.d9;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class cq implements gg {
    @NotNull
    private final i8 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, Long> f4674b = new ConcurrentHashMap<>();

    public cq(@NotNull i8 i8Var) {
        C8255OooO0o0.OooOOO0(i8Var, d9.a.k);
        this.a = i8Var;
    }

    @Nullable
    public Long a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        Long l = this.f4674b.get(str);
        if (l != null) {
            return l;
        }
        Long b2 = this.a.b(str);
        if (b2 == null) {
            return null;
        }
        long longValue = b2.longValue();
        this.f4674b.put(str, Long.valueOf(longValue));
        return Long.valueOf(longValue);
    }

    public void a(long j, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.f4674b.put(str, Long.valueOf(j));
        this.a.b(str, j);
    }
}
