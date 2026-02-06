package com.ironsource;

import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class i4 {
    @NotNull
    private final Map<String, String> a;

    public i4() {
        this((Map) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ i4 a(i4 i4Var, Map<String, String> map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = i4Var.a;
        }
        return i4Var.a(map);
    }

    @NotNull
    public final Map<String, String> b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i4) && C8255OooO0o0.OooO0o(this.a, ((i4) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("ApplicationExternalSettings(mediationTypes="), this.a, ')');
    }

    public i4(@NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(map, "mediationTypes");
        this.a = map;
    }

    @NotNull
    public final i4 a(@NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(map, "mediationTypes");
        return new i4(map);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i4(Map map, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? HISPj7KHQ7.BsUTWEAMAI() : map);
    }

    @NotNull
    public final Map<String, String> a() {
        return this.a;
    }
}
