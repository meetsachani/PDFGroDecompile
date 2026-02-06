package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class iq {
    @Nullable
    private jq a;

    /* renamed from: b  reason: collision with root package name */
    private long f4844b;
    private boolean c;

    public iq() {
        this(false, 1, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public final jq a() {
        return this.a;
    }

    @NotNull
    public abstract String b();

    public final long c() {
        return this.f4844b;
    }

    public final boolean d() {
        return this.c;
    }

    public iq(boolean z) {
        this.c = z;
    }

    public final void a(@Nullable jq jqVar) {
        this.a = jqVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z);
    }

    public final void a(boolean z) {
        this.c = z;
        if (z) {
            this.f4844b = System.currentTimeMillis();
            jq jqVar = this.a;
            if (jqVar != null) {
                jqVar.a(this);
                return;
            }
            return;
        }
        jq jqVar2 = this.a;
        if (jqVar2 != null) {
            jqVar2.b(this);
        }
    }
}
