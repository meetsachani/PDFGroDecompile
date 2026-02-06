package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONObject;

public final class D5 {
    public final JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    public final JSONArray f4340b;
    public final C6101z6 c;

    public D5(JSONObject jSONObject, JSONArray jSONArray, C6101z6 z6Var) {
        C8255OooO0o0.OooOOO0(jSONObject, "vitals");
        C8255OooO0o0.OooOOO0(jSONArray, "logs");
        C8255OooO0o0.OooOOO0(z6Var, "data");
        this.a = jSONObject;
        this.f4340b = jSONArray;
        this.c = z6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D5)) {
            return false;
        }
        D5 d5 = (D5) obj;
        return C8255OooO0o0.OooO0o(this.a, d5.a) && C8255OooO0o0.OooO0o(this.f4340b, d5.f4340b) && C8255OooO0o0.OooO0o(this.c, d5.c);
    }

    public final int hashCode() {
        int hashCode = this.f4340b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IncompleteLogData(vitals=" + this.a + ", logs=" + this.f4340b + ", data=" + this.c + ')';
    }
}
