package com.ironsource;

import com.ironsource.mediationsdk.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class jx {
    @NotNull
    private final List<z> a;

    public jx(@NotNull List<? extends z> list) {
        C8255OooO0o0.OooOOO0(list, d.k);
        this.a = list;
    }

    public static /* synthetic */ jx a(jx jxVar, List<z> list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = jxVar.a;
        }
        return jxVar.a(list);
    }

    @NotNull
    public final List<z> b() {
        return this.a;
    }

    public final int c() {
        return this.a.size();
    }

    @NotNull
    public final String d() {
        ArrayList arrayList = new ArrayList();
        for (z next : this.a) {
            arrayList.add(a(next.h(), next.q()));
        }
        return OooOO0.o0000O0O(arrayList, ",", (String) null, (String) null, (Function1) null, 62);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jx) && C8255OooO0o0.OooO0o(this.a, ((jx) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "WaterfallInstances(instances=" + this.a + ')';
    }

    @NotNull
    public final jx a(@NotNull List<? extends z> list) {
        C8255OooO0o0.OooOOO0(list, d.k);
        return new jx(list);
    }

    private final String a(m5 m5Var, int i) {
        return String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i), m5Var.c()}, 2));
    }

    @NotNull
    public final List<z> a() {
        return this.a;
    }
}
