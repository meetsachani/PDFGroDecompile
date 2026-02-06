package com.ironsource;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class l0 {
    @NotNull
    public static final l0 a = new l0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<String, Long> f4883b = new HashMap<>();

    private l0() {
    }

    @NotNull
    public final HashMap<String, Long> a() {
        return f4883b;
    }

    public final long b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.p);
        Long l = f4883b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue();
        }
        return -1;
    }

    public final long c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.p);
        Long l = f4883b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return -1;
    }

    public final boolean a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.p);
        HashMap<String, Long> hashMap = f4883b;
        if (hashMap.get(str) == null) {
            return false;
        }
        hashMap.remove(str);
        return true;
    }

    public final boolean a(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, m5.p);
        if (str.length() == 0) {
            return false;
        }
        HashMap<String, Long> hashMap = f4883b;
        if (hashMap.containsKey(str)) {
            return false;
        }
        hashMap.put(str, Long.valueOf(j));
        return true;
    }
}
