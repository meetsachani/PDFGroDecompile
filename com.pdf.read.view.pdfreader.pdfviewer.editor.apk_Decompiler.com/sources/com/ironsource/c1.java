package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class c1 implements d1 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f4657b = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String c = "ext_";
    @NotNull
    private final Map<String, String> a = new HashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.a.put(str, str2);
    }

    public void b(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.a.put("ext_".concat(str), str2);
    }

    @NotNull
    public Map<String, String> get() {
        return this.a;
    }

    public void a(@NotNull HashMap<String, String> hashMap) {
        C8255OooO0o0.OooOOO0(hashMap, "params");
        this.a.putAll(hashMap);
    }
}
