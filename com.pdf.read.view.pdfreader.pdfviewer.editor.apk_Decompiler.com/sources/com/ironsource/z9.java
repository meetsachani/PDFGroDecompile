package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class z9 implements li, ki {
    @NotNull
    private final uf a;

    public z9() {
        this((uf) null, 1, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public String a(@NotNull Context context, @NotNull y9 y9Var, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y9Var, "source");
        C8255OooO0o0.OooOOO0(str, "key");
        ea a2 = this.a.a(context, y9Var);
        if (a2 != null) {
            return ea.a(a2, str, (String) null, 2, (Object) null);
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.error("Shared storage does not exist for source: " + y9Var);
        return null;
    }

    public z9(@NotNull uf ufVar) {
        C8255OooO0o0.OooOOO0(ufVar, "sharedSignalsStorageFactory");
        this.a = ufVar;
    }

    public void a(@NotNull Context context, @NotNull y9 y9Var, @NotNull String str, @NotNull String str2) {
        Unit unit;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y9Var, "source");
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        ea a2 = this.a.a(context, y9Var);
        if (a2 != null) {
            a2.a(str, str2);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Shared storage does not exist for source: " + y9Var);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(uf ufVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new ca() : ufVar);
    }
}
