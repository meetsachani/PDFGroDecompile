package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class sq implements b2 {
    @NotNull
    private final String a;

    public sq(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        this.a = str;
    }

    @NotNull
    public Map<String, Object> a(@Nullable z1 z1Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", this.a);
        return hashMap;
    }
}
