package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.ub  reason: case insensitive filesystem */
public final class C6036ub {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f4578b;

    public C6036ub(@NotNull String str, @NotNull Class<?> cls) {
        C8255OooO0o0.OooOOO0(str, "fieldName");
        C8255OooO0o0.OooOOO0(cls, "originClass");
        this.a = str;
        this.f4578b = cls;
    }

    @NotNull
    public final C6036ub a(@NotNull String str, @NotNull Class<?> cls) {
        C8255OooO0o0.OooOOO0(str, "fieldName");
        C8255OooO0o0.OooOOO0(cls, "originClass");
        return new C6036ub(str, cls);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6036ub)) {
            return false;
        }
        C6036ub ubVar = (C6036ub) obj;
        return C8255OooO0o0.OooO0o(this.a, ubVar.a) && C8255OooO0o0.OooO0o(this.f4578b, ubVar.f4578b);
    }

    public int hashCode() {
        return this.f4578b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "RuleKey(fieldName=" + this.a + ", originClass=" + this.f4578b + ')';
    }

    public static /* synthetic */ C6036ub a(C6036ub ubVar, String str, Class cls, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ubVar.a;
        }
        if ((i & 2) != 0) {
            cls = ubVar.f4578b;
        }
        return ubVar.a(str, cls);
    }
}
