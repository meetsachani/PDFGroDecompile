package com.inmobi.media;

import java.util.Calendar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONObject;

public final class G5 extends Lambda implements Function0 {
    public final /* synthetic */ H5 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G5(H5 h5) {
        super(0);
        this.a = h5;
    }

    public final Object invoke() {
        D5 d5 = this.a.a;
        JSONObject jSONObject = d5.a;
        JSONArray jSONArray = d5.f4340b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String jSONObject3 = jSONObject2.toString();
        C8255OooO0o0.OooOO0o(jSONObject3, "toString(...)");
        N6.a("IncompleteLogFinalizer", jSONObject3, this.a.a.c.a);
        String str = this.a.a.c.a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        C6101z6 z6Var = this.a.a.c;
        Db.d().b(new C6101z6(str, timeInMillis, 0, z6Var.d, true, z6Var.f));
        return Unit.INSTANCE;
    }
}
