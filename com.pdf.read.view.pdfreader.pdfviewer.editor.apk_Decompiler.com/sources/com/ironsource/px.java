package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s7;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class px<Smash extends s7<?>> {
    @NotNull
    private final t0 a;

    public static final class a<T> implements Comparator {
        public final int compare(T t, T t2) {
            return eyd3OXAZgV.OooO0o0(Integer.valueOf(((s7) t).i().l()), Integer.valueOf(((s7) t2).i().l()));
        }
    }

    public px(@NotNull t0 t0Var) {
        C8255OooO0o0.OooOOO0(t0Var, "managerData");
        this.a = t0Var;
    }

    public final boolean a(@NotNull s7<?> s7Var, @NotNull List<? extends Smash> list) {
        T t;
        C8255OooO0o0.OooOOO0(s7Var, "smash");
        C8255OooO0o0.OooOOO0(list, d.h);
        Iterator<T> it2 = b(list).iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (!((s7) t).x()) {
                break;
            }
        }
        return C8255OooO0o0.OooO0o(t, s7Var);
    }

    @NotNull
    public final List<Smash> b(@NotNull List<? extends Smash> list) {
        C8255OooO0o0.OooOOO0(list, d.h);
        return OooOO0.o0000o0o(list, new a());
    }

    @Nullable
    public final Smash c(@NotNull List<? extends Smash> list) {
        T t;
        C8255OooO0o0.OooOOO0(list, d.h);
        Iterator<T> it2 = b(list).iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (((s7) t).B()) {
                break;
            }
        }
        return (s7) t;
    }

    @NotNull
    public final qx<Smash> d(@NotNull List<? extends Smash> list) {
        C8255OooO0o0.OooOOO0(list, d.h);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(this.a.b().name() + " waterfall size: " + list.size());
        rx<Smash> a2 = rx.g.a(this.a.c() ? nx.BIDDER_SENSITIVE : nx.DEFAULT, this.a.i(), this.a.m(), list);
        Iterator<? extends Smash> it2 = list.iterator();
        while (it2.hasNext()) {
            a2.d((s7) it2.next());
            if (a2.e()) {
                return new qx<>(a2);
            }
        }
        return new qx<>(a2);
    }

    public final boolean a(@NotNull List<? extends Smash> list) {
        int i;
        C8255OooO0o0.OooOOO0(list, d.h);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            i = 0;
            while (it2.hasNext()) {
                if (((s7) it2.next()).y() && (i = i + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        return i >= this.a.i();
    }
}
