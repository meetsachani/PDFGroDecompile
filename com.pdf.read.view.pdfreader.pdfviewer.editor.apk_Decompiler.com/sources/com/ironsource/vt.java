package com.ironsource;

import com.ironsource.hi;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class vt implements hi, hi.a {
    @NotNull
    private final Map<String, Integer> a = new HashMap();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f5303b = new HashMap();

    public void a(@NotNull hi.b bVar) {
        C8255OooO0o0.OooOOO0(bVar, "smash");
        synchronized (this) {
            try {
                String c = bVar.c();
                if (this.a.containsKey(c)) {
                    Map<String, Integer> map = this.a;
                    Integer num = map.get(c);
                    C8255OooO0o0.OooOO0(num);
                    map.put(c, Integer.valueOf(num.intValue() + 1));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(@NotNull hi.b bVar) {
        boolean z;
        C8255OooO0o0.OooOOO0(bVar, "smash");
        synchronized (this) {
            String c = bVar.c();
            if (this.a.containsKey(c)) {
                Integer num = this.a.get(c);
                C8255OooO0o0.OooOO0(num);
                if (num.intValue() >= bVar.b()) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public void a(@NotNull List<? extends hi.b> list) {
        C8255OooO0o0.OooOOO0(list, "smashes");
        for (hi.b bVar : list) {
            this.a.put(bVar.c(), 0);
            this.f5303b.put(bVar.c(), Integer.valueOf(bVar.b()));
        }
    }

    public boolean a() {
        for (String next : this.f5303b.keySet()) {
            Integer num = this.a.get(next);
            C8255OooO0o0.OooOO0(num);
            int intValue = num.intValue();
            Integer num2 = this.f5303b.get(next);
            C8255OooO0o0.OooOO0(num2);
            if (intValue < num2.intValue()) {
                return false;
            }
        }
        return true;
    }
}
