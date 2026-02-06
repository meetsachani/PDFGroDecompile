package com.ironsource;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class dr {
    @NotNull
    private final Map<String, bp> a;

    public static final class a extends Lambda implements Function1<String, Pair<? extends String, ? extends bp>> {
        final /* synthetic */ JSONObject a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(JSONObject jSONObject) {
            super(1);
            this.a = jSONObject;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<String, bp> invoke(String str) {
            C8255OooO0o0.OooOO0o(str, "networkName");
            JSONObject jSONObject = this.a.getJSONObject(str);
            C8255OooO0o0.OooOO0o(jSONObject, "providerSettings.getJSONObject(networkName)");
            return new Pair<>(str, new bp(str, jSONObject));
        }
    }

    public dr(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, xs.f5349b);
        Iterator<String> keys = jSONObject.keys();
        C8255OooO0o0.OooOO0o(keys, "providerSettings\n          .keys()");
        Map<String, bp> OooO0o0 = HISPj7KHQ7.OooO0o0(C8313OooO0Oo.cWbN6pumKk(C8313OooO0Oo.Wja3o2vx62(keys), new a(jSONObject)));
        this.a = OooO0o0;
        for (Map.Entry next : OooO0o0.entrySet()) {
            String str = (String) next.getKey();
            bp bpVar = (bp) next.getValue();
            if (b(bpVar)) {
                bpVar.b(a(bpVar));
            }
        }
    }

    private final bp a(bp bpVar) {
        return this.a.get(bpVar.h());
    }

    private final boolean b(bp bpVar) {
        return bpVar.o() && bpVar.l().length() > 0;
    }

    @NotNull
    public final Map<String, bp> a() {
        return this.a;
    }
}
