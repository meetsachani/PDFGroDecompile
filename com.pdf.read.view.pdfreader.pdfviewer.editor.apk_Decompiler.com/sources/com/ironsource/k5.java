package com.ironsource;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class k5 implements l5 {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ar f4872b;

    public k5(@NotNull String str, @NotNull ar arVar) {
        C8255OooO0o0.OooOOO0(str, "encryptedAuctionResponse");
        C8255OooO0o0.OooOOO0(arVar, "providerName");
        this.a = str;
        this.f4872b = arVar;
    }

    @NotNull
    public Object a() {
        Object obj;
        String c = mb.b().c();
        C8255OooO0o0.OooOO0o(c, "getInstance().mediationKey");
        try {
            obj = Result.m4391constructorimpl(new bl(new ia(this.a, c)).a());
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        Throwable r1 = Result.m4394exceptionOrNullimpl(obj);
        if (r1 == null) {
            return i5.h.a((JSONObject) obj, this.f4872b.value());
        }
        q9.d().a(r1);
        return r1 instanceof IllegalArgumentException ? Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new yg(wb.a.d()))) : Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new yg(wb.a.h())));
    }
}
