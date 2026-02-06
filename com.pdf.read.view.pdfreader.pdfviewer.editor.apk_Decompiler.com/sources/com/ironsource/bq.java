package com.ironsource;

import com.ironsource.nf;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class bq implements nf, nf.a {
    @NotNull
    private final s9 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final gg f4651b;
    @NotNull
    private final Map<String, aq> c = new LinkedHashMap();

    public bq(@NotNull s9 s9Var, @NotNull gg ggVar) {
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        C8255OooO0o0.OooOOO0(ggVar, "repository");
        this.a = s9Var;
        this.f4651b = ggVar;
    }

    @NotNull
    public n8 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        aq aqVar = this.c.get(str);
        if (aqVar == null) {
            return new n8(false, (p8) null, 2, (C8263OyIbF7L6XB) null);
        }
        return a(aqVar, str) ? new n8(true, p8.Pacing) : new n8(false, (p8) null, 2, (C8263OyIbF7L6XB) null);
    }

    public void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        if (this.c.get(str) != null) {
            this.f4651b.a(this.a.a(), str);
        }
    }

    @NotNull
    public Object a(@NotNull String str, @NotNull p8 p8Var, @NotNull lf lfVar) {
        Object HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "identifier");
        C8255OooO0o0.OooOOO0(p8Var, "cappingType");
        C8255OooO0o0.OooOOO0(lfVar, "cappingConfig");
        Object b2 = lfVar.b();
        if (Result.m4398isSuccessimpl(b2)) {
            aq aqVar = (aq) b2;
            if (aqVar != null) {
                this.c.put(str, aqVar);
            }
        } else {
            Throwable r2 = Result.m4394exceptionOrNullimpl(b2);
            if (r2 != null) {
                HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(r2);
                return Result.m4391constructorimpl(HISPj7KHQ7);
            }
        }
        HISPj7KHQ7 = Unit.INSTANCE;
        return Result.m4391constructorimpl(HISPj7KHQ7);
    }

    @NotNull
    public final Map<String, aq> a() {
        return this.c;
    }

    private final boolean a(aq aqVar, String str) {
        Long a2 = this.f4651b.a(str);
        return a2 != null && this.a.a() - a2.longValue() < aqVar.a();
    }
}
