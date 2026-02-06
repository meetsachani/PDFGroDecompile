package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.json.JSONException;
import org.json.JSONObject;

public final class Ta implements C5998s1 {
    public final /* synthetic */ Ya a;

    public Ta(Ya ya) {
        this.a = ya;
    }

    public final void a(C5879k kVar, byte b2) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        if (kVar.c != null && kVar.g.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", ((C5864j) kVar.g.get(0)).f4515b);
                jSONObject.put("reason", ((C5864j) kVar.g.get(0)).l);
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            String OooO0Oo = OooOOO0.OooO0Oo(new StringBuilder("sendSaveContentResult(\"saveContent_"), kVar.f, "\", 'failed', \"", C8337OooOOo0.o00oO0o(jSONObject2, "\"", "\\\"", false), "\");");
            C5810f5 f5Var = this.a.i;
            if (f5Var != null) {
                String str = Ya.P0;
                ((C5825g5) f5Var).b(str, C5886k6.a(str, "access$getTAG$cp(...)", "Failure injection ", OooO0Oo));
            }
            this.a.a(kVar.c, OooO0Oo);
        }
    }

    public final void a(C5879k kVar) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        if (kVar.c != null && kVar.g.size() > 0) {
            StringBuilder sb = new StringBuilder("sendSaveContentResult(\"saveContent_");
            sb.append(kVar.f);
            sb.append("\", 'success', \"");
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, ((C5864j) kVar.g.get(0)).j, "\");");
            C5810f5 f5Var = this.a.i;
            if (f5Var != null) {
                String str = Ya.P0;
                ((C5825g5) f5Var).a(str, C5886k6.a(str, "access$getTAG$cp(...)", "Success injection ", OooO0oO));
            }
            this.a.a(kVar.c, OooO0oO);
        }
    }
}
