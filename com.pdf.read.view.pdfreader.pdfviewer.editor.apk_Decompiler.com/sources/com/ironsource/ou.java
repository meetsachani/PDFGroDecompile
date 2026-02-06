package com.ironsource;

import com.ironsource.d9;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ou implements mi {
    @NotNull
    private final i8 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, Integer> f5048b = new ConcurrentHashMap<>();
    @NotNull
    private ConcurrentHashMap<String, Long> c = new ConcurrentHashMap<>();

    public ou(@NotNull i8 i8Var) {
        C8255OooO0o0.OooOOO0(i8Var, d9.a.k);
        this.a = i8Var;
    }

    public int a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        Integer num = this.f5048b.get(str);
        if (num != null) {
            return num.intValue();
        }
        Integer c2 = this.a.c(str);
        if (c2 != null) {
            int intValue = c2.intValue();
            this.f5048b.put(str, Integer.valueOf(intValue));
            return intValue;
        }
        this.f5048b.put(str, 0);
        return 0;
    }

    @Nullable
    public Long b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        Long l = this.c.get(str);
        if (l != null) {
            return l;
        }
        Long a2 = this.a.a(str);
        if (a2 == null) {
            return null;
        }
        long longValue = a2.longValue();
        this.c.put(str, Long.valueOf(longValue));
        return Long.valueOf(longValue);
    }

    public void a(int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.f5048b.put(str, Integer.valueOf(i));
        this.a.a(str, i);
    }

    public void a(long j, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.c.put(str, Long.valueOf(j));
        this.a.a(str, j);
    }
}
