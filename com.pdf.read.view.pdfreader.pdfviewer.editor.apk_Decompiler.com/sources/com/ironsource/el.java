package com.ironsource;

import java.util.Collection;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class el {
    private static final int a = 100;

    private static final boolean a(Object obj, Object obj2, int i) {
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            return a((JSONObject) obj, (JSONObject) obj2, i + 1);
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
            return a((JSONArray) obj, (JSONArray) obj2, i + 1);
        }
        if (!(obj instanceof Number) || !(obj2 instanceof Number)) {
            return C8255OooO0o0.OooO0o(obj, obj2);
        }
        return ((Number) obj).doubleValue() == ((Number) obj2).doubleValue();
    }

    public static final boolean a(@NotNull JSONArray jSONArray, @NotNull JSONArray jSONArray2) {
        C8255OooO0o0.OooOOO0(jSONArray, "lhs");
        C8255OooO0o0.OooOOO0(jSONArray2, "rhs");
        return a(jSONArray, jSONArray2, 0);
    }

    public static final boolean a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        C8255OooO0o0.OooOOO0(jSONObject, "lhs");
        C8255OooO0o0.OooOOO0(jSONObject2, "rhs");
        return a(jSONObject, jSONObject2, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean a(org.json.JSONObject r5, org.json.JSONObject r6, int r7) {
        /*
            r0 = 1
            if (r5 != r6) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r5.length()
            int r2 = r6.length()
            r3 = 0
            if (r1 == r2) goto L_0x0010
            return r3
        L_0x0010:
            r1 = 100
            if (r7 <= r1) goto L_0x0015
            return r3
        L_0x0015:
            java.util.Iterator r1 = r5.keys()
            java.lang.String r2 = "lhs.keys()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            oOOO0O0O.oO0oOOoo.OooO00o r1 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.Wja3o2vx62(r1)
            java.util.Iterator r1 = r1.iterator()
        L_0x0026:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0048
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r4 = r6.has(r2)
            if (r4 == 0) goto L_0x0047
            java.lang.Object r4 = r5.get(r2)
            java.lang.Object r2 = r6.get(r2)
            boolean r2 = a((java.lang.Object) r4, (java.lang.Object) r2, (int) r7)
            if (r2 == 0) goto L_0x0047
            goto L_0x0026
        L_0x0047:
            r0 = r3
        L_0x0048:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.el.a(org.json.JSONObject, org.json.JSONObject, int):boolean");
    }

    private static final boolean a(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        if (jSONArray.length() != jSONArray2.length() || i > 100) {
            return false;
        }
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, jSONArray.length());
        if ((o0000oo instanceof Collection) && ((Collection) o0000oo).isEmpty()) {
            return true;
        }
        C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
        while (R7N8DF4OVS.hasNext()) {
            int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
            if (!a(jSONArray.get(HISPj7KHQ7), jSONArray2.get(HISPj7KHQ7), i)) {
                return false;
            }
        }
        return true;
    }
}
