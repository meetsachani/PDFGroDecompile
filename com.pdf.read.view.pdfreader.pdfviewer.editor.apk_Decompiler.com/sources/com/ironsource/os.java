package com.ironsource;

import com.ironsource.ei;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class os implements ei, ei.a {
    @Nullable
    private ns a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5047b;

    @Nullable
    public fm a() {
        ns nsVar = this.a;
        if (nsVar != null) {
            return new fm(nsVar);
        }
        return null;
    }

    @Nullable
    public bk b() {
        ns nsVar = this.a;
        if (nsVar != null) {
            return new bk(nsVar);
        }
        return null;
    }

    public boolean c() {
        return this.f5047b;
    }

    public void d() {
        this.f5047b = true;
    }

    public void a(@NotNull ns nsVar) {
        C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
        this.a = nsVar;
    }
}
