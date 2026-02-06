package com.ironsource;

import com.ironsource.nf;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ra implements nf, nf.a {
    @NotNull
    private final ConcurrentHashMap<String, oa> a = new ConcurrentHashMap<>();

    @NotNull
    public n8 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        oa oaVar = this.a.get(str);
        return (oaVar == null || oaVar.a()) ? new n8(false, (p8) null, 2, (C8263OyIbF7L6XB) null) : new n8(true, p8.Delivery);
    }

    public void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
    }

    @NotNull
    public Object a(@NotNull String str, @NotNull p8 p8Var, @NotNull lf lfVar) {
        Object HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "identifier");
        C8255OooO0o0.OooOOO0(p8Var, "cappingType");
        C8255OooO0o0.OooOOO0(lfVar, "cappingConfig");
        Object a2 = lfVar.a();
        if (Result.m4398isSuccessimpl(a2)) {
            oa oaVar = (oa) a2;
            if (oaVar != null) {
                this.a.put(str, oaVar);
            }
        } else {
            Throwable r2 = Result.m4394exceptionOrNullimpl(a2);
            if (r2 != null) {
                HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(r2);
                return Result.m4391constructorimpl(HISPj7KHQ7);
            }
        }
        HISPj7KHQ7 = Unit.INSTANCE;
        return Result.m4391constructorimpl(HISPj7KHQ7);
    }
}
