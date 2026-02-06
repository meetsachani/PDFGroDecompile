package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.h5;
import com.ironsource.mediationsdk.e;
import com.ironsource.o5;
import com.ironsource.r4;
import java.net.URL;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

public final class f implements g {
    @NotNull
    private final o5 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4951b;

    public f(@NotNull o5 o5Var, @NotNull String str) {
        C8255OooO0o0.OooOOO0(o5Var, "settings");
        C8255OooO0o0.OooOOO0(str, "sessionId");
        this.a = o5Var;
        this.f4951b = str;
    }

    @NotNull
    public e.a a(@NotNull Context context, @NotNull i iVar, @NotNull r4 r4Var) throws JSONException {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(iVar, "auctionRequestParams");
        C8255OooO0o0.OooOOO0(r4Var, "auctionListener");
        JSONObject a2 = a(context, iVar);
        String a3 = this.a.a(iVar.s());
        if (iVar.s()) {
            return new h5(r4Var, new URL(a3), a2, iVar.t(), this.a);
        }
        return new e.a(r4Var, new URL(a3), a2, iVar.t(), this.a);
    }

    public boolean b() {
        return this.a.n();
    }

    private final JSONObject a(Context context, i iVar) throws JSONException {
        JSONObject a2 = d.b().a(iVar);
        C8255OooO0o0.OooOO0o(a2, "getInstance().enrichToke…low(auctionRequestParams)");
        return a2;
    }

    public boolean a() {
        return this.a.g() > 0;
    }
}
