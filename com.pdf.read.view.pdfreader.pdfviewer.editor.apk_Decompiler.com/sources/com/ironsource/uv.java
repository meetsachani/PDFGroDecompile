package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class uv {
    @Nullable
    private String a;

    public uv() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ uv a(uv uvVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uvVar.a;
        }
        return uvVar.a(str);
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uv) && C8255OooO0o0.OooO0o(this.a, ((uv) obj).a);
    }

    public int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("TestSuiteSettings(controllerUrl="), this.a, ')');
    }

    public uv(@Nullable String str) {
        this.a = str;
    }

    @NotNull
    public final uv a(@Nullable String str) {
        return new uv(str);
    }

    public final void b(@Nullable String str) {
        this.a = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }

    @Nullable
    public final String a() {
        return this.a;
    }
}
