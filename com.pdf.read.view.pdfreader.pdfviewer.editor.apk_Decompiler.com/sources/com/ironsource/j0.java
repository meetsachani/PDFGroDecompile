package com.ironsource;

import com.ironsource.o1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class j0 {
    private final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<h0> f4847b = new CopyOnWriteArrayList();

    public j0(int i) {
        this.a = i;
    }

    private final boolean b() {
        return this.a == 0;
    }

    private final boolean c() {
        return this.a != -1;
    }

    public final void a(@Nullable h0 h0Var) {
        if (!b()) {
            if (a()) {
                List<h0> list = this.f4847b;
                C8255OooO0o0.OooOOO0(list, "<this>");
                if (!list.isEmpty()) {
                    list.remove(0);
                }
            }
            if (h0Var == null) {
                h0Var = new h0(o1.a.NotPartOfWaterfall);
            }
            this.f4847b.add(h0Var);
        }
    }

    @NotNull
    public final String d() {
        List<h0> list = this.f4847b;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(list, 10));
        for (h0 b2 : list) {
            arrayList.add(Integer.valueOf(b2.b().ordinal()));
        }
        return OooOO0.o0000O0O(arrayList, ",", (String) null, (String) null, (Function1) null, 62);
    }

    private final boolean a() {
        return c() && this.f4847b.size() >= this.a;
    }
}
