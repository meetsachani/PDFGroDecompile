package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class W2 {
    public static final /* synthetic */ int e = 0;
    public final C5919m9 a;

    /* renamed from: b  reason: collision with root package name */
    public final TreeMap f4435b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final N2 d;

    public W2(Q2 q2, C5919m9 m9Var) {
        C8255OooO0o0.OooOOO0(q2, "networkRequest");
        C8255OooO0o0.OooOOO0(m9Var, "mNetworkResponse");
        this.a = m9Var;
        TreeMap treeMap = new TreeMap(q2.y);
        this.f4435b = treeMap;
        C5859i9 i9Var = m9Var.c;
        Unit unit = null;
        if (i9Var != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                Object value = entry.getValue();
                C8255OooO0o0.OooOO0o(value, "<get-value>(...)");
                S2 s2 = new S2((JSONObject) null, (Config) value);
                s2.c = new N2((byte) 0, "Network error in fetching config.");
                LinkedHashMap linkedHashMap = this.c;
                Object key = entry.getKey();
                C8255OooO0o0.OooOO0o(key, "<get-key>(...)");
                linkedHashMap.put(key, s2);
            }
            this.d = new N2((byte) 0, i9Var.f4512b);
            Pair a2 = R2.a(this.f4435b);
            LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i9Var.a.a)), new Pair("name", (List) a2.component1()), new Pair("lts", (List) a2.component2()), new Pair("networkType", E3.q()));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("InvalidConfig", OyIbF7L6XB, C5922mc.SDK);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            try {
                JSONObject jSONObject = new JSONObject(this.a.a());
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Config config = (Config) this.f4435b.get(next);
                    if (config != null) {
                        S2 s22 = new S2(jSONObject2, config);
                        LinkedHashMap linkedHashMap2 = this.c;
                        C8255OooO0o0.OooOO0(next);
                        linkedHashMap2.put(next, s22);
                    }
                }
                Pair a3 = R2.a(this.f4435b);
                LinkedHashMap OyIbF7L6XB2 = HISPj7KHQ7.OyIbF7L6XB(new Pair("name", (List) a3.component1()), new Pair("lts", (List) a3.component2()));
                C5862ic icVar2 = C5862ic.a;
                C5862ic.b("ConfigFetched", OyIbF7L6XB2, C5922mc.SDK);
            } catch (JSONException e2) {
                String localizedMessage = e2.getLocalizedMessage();
                this.d = new N2((byte) 2, localizedMessage == null ? "Exception while parsing config" : localizedMessage);
                Pair a4 = R2.a(this.f4435b);
                LinkedHashMap OyIbF7L6XB3 = HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, (short) 1), new Pair("name", (List) a4.component1()), new Pair("lts", (List) a4.component2()), new Pair("networkType", E3.q()));
                C5862ic icVar3 = C5862ic.a;
                C5862ic.b("InvalidConfig", OyIbF7L6XB3, C5922mc.SDK);
            }
        }
    }

    public final boolean a() {
        C5764c4 c4Var;
        C5859i9 i9Var = this.a.c;
        if ((i9Var != null ? i9Var.a : null) != C5764c4.i) {
            if (i9Var == null || (c4Var = i9Var.a) == null) {
                c4Var = C5764c4.e;
            }
            int i = c4Var.a;
            if (500 > i || i >= 600) {
                return false;
            }
        }
        return true;
    }
}
