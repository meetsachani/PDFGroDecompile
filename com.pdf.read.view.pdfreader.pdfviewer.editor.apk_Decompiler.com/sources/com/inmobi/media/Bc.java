package com.inmobi.media;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class Bc extends Lambda implements Function2 {
    public static final Bc a = new Bc();

    public Bc() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        JSONObject jSONObject = (JSONObject) obj;
        int intValue = ((Number) obj2).intValue();
        C8255OooO0o0.OooOOO0(jSONObject, "param");
        Iterator<String> keys = jSONObject.keys();
        C8255OooO0o0.OooOO0o(keys, "keys(...)");
        boolean z = true;
        while (keys.hasNext()) {
            if (jSONObject.getInt(keys.next()) < intValue) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
