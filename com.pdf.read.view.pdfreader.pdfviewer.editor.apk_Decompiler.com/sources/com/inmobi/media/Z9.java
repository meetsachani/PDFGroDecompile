package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class Z9 extends Lambda implements Function0 {
    public static final Z9 a = new Z9();

    public Z9() {
        super(0);
    }

    public final Object invoke() {
        C5740aa.a.getClass();
        Context d = Kb.d();
        JSONObject jSONObject = null;
        if (d != null) {
            if (C5740aa.c == null) {
                C5740aa.c = new U9(d, "pub_signals_store");
            }
            U9 u9 = C5740aa.c;
            if (u9 != null) {
                String a2 = u9.a("saved_signals");
                if (a2 != null) {
                    jSONObject = new JSONObject(a2);
                }
            } else {
                C8255OooO0o0.Ooooo00("prefDao");
                throw null;
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
