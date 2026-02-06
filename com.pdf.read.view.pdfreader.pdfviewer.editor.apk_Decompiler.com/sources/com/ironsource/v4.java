package com.ironsource;

import com.ironsource.mediationsdk.d;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class v4 implements w4 {
    @NotNull
    private final dj a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f5284b;
    @Nullable
    private final c5 c;

    public v4(@NotNull dj djVar, @NotNull d dVar, @Nullable c5 c5Var) {
        C8255OooO0o0.OooOOO0(djVar, "instanceInfo");
        C8255OooO0o0.OooOOO0(dVar, "auctionDataUtils");
        this.a = djVar;
        this.f5284b = dVar;
        this.c = c5Var;
    }

    private final void a(List<String> list, String str) {
        for (String a2 : list) {
            this.f5284b.a(str, this.a.e(), d.b().a(a2, this.a.e(), this.a.f(), this.a.d(), "", "", "", ""));
        }
    }

    public void b(@NotNull String str) {
        List list;
        C8255OooO0o0.OooOOO0(str, "methodName");
        c5 c5Var = this.c;
        if (c5Var == null || (list = c5Var.c()) == null) {
            list = EmptyList.INSTANCE;
        }
        a(list, str);
    }

    public void c(@NotNull String str) {
        List list;
        C8255OooO0o0.OooOOO0(str, "methodName");
        c5 c5Var = this.c;
        if (c5Var == null || (list = c5Var.a()) == null) {
            list = EmptyList.INSTANCE;
        }
        a(list, str);
    }

    public void a(@NotNull String str) {
        List list;
        C8255OooO0o0.OooOOO0(str, "methodName");
        c5 c5Var = this.c;
        if (c5Var == null || (list = c5Var.b()) == null) {
            list = EmptyList.INSTANCE;
        }
        a(list, str);
    }
}
