package com.ironsource;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class w2 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5308b = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String c = "adUnits";
    @Nullable
    private final JSONObject a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public w2(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "configurations");
        this.a = jSONObject.optJSONObject(c);
    }

    @NotNull
    public final <T> Map<String, T> a(@NotNull Function1<? super JSONObject, ? extends T> function1) {
        C8255OooO0o0.OooOOO0(function1, "valueExtractor");
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return HISPj7KHQ7.BsUTWEAMAI();
        }
        Iterator<String> keys = jSONObject.keys();
        C8255OooO0o0.OooOO0o(keys, "adUnits.keys()");
        C8310OooO00o Wja3o2vx62 = C8313OooO0Oo.Wja3o2vx62(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next : Wja3o2vx62) {
            JSONObject jSONObject2 = jSONObject.getJSONObject((String) next);
            C8255OooO0o0.OooOO0o(jSONObject2, "adUnits.getJSONObject(adUnitId)");
            linkedHashMap.put(next, function1.invoke(jSONObject2));
        }
        return linkedHashMap;
    }
}
