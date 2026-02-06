package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.b;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class b3 extends n0 {
    private static final String[] e = {b.JSON_KEY_ADS, "settings", "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};
    private static final String[] f = {b.JSON_KEY_ADS, "settings", "signal_providers", "ad_unit_signal_providers"};

    public static String a(k kVar) {
        return n0.a((String) kVar.a(g3.N6), "1.0/mediate", kVar);
    }

    public static String b(k kVar) {
        return n0.a((String) kVar.a(g3.M6), "1.0/mediate", kVar);
    }

    public static void d(JSONObject jSONObject, k kVar) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers")) {
            d5.a(jSONObject, kVar);
        }
    }

    public static void e(JSONObject jSONObject, k kVar) {
        if (jSONObject.length() != 0) {
            if (JsonUtils.valueExists(jSONObject, "auto_init_adapters") || JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
                JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
                JsonUtils.removeObjectsForKeys(shallowCopy, f);
                kVar.b(n4.E, (Object) shallowCopy.toString());
                return;
            }
            kVar.c(n4.E);
        }
    }

    public static void f(JSONObject jSONObject, k kVar) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(shallowCopy, e);
            kVar.b(n4.D, (Object) shallowCopy.toString());
            d5.a(shallowCopy);
        }
    }

    public static void g(JSONObject jSONObject, k kVar) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers") && JsonUtils.valueExists(jSONObject, "signal_providers")) {
            try {
                HashSet hashSet = new HashSet();
                JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", (JSONArray) null);
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add(JsonUtils.getString(jSONArray.getJSONObject(i), "name", (String) null));
                }
                HashSet hashSet2 = new HashSet();
                JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
                for (String list : JsonUtils.toList(jSONObject2.names())) {
                    hashSet2.addAll(JsonUtils.getList(jSONObject2, list, (List) null));
                }
                if (!hashSet.equals(hashSet2)) {
                    Set differenceSet = CollectionUtils.getDifferenceSet(hashSet, hashSet2);
                    o.h("MediationConnectionUtils", "\"signal_providers\" contains extra network(s): " + differenceSet);
                    Set differenceSet2 = CollectionUtils.getDifferenceSet(hashSet2, hashSet);
                    o.h("MediationConnectionUtils", "\"ad_unit_signal_providers\" contains extra network(s): " + differenceSet2);
                    kVar.E().a(y1.E0, "signalProvidersMismatch", (Map) CollectionUtils.hashMap("details", "extraSignalProviderNetworks=" + differenceSet + ",extraAdUnitSignalProviderNetworks=" + differenceSet2));
                    g1.a("Networks within \"signal_providers\" and \"ad_unit_signal_providers\" do not match.", new Object[0]);
                }
            } catch (JSONException e2) {
                o.c("MediationConnectionUtils", "Failed to parse JSON", e2);
                kVar.E().a("MediationConnectionUtils", "verifyBidderNetworksMatchFromJson", (Throwable) e2);
                g1.a((Throwable) e2, "Failed to parse JSON in verifyBidderNetworksMatchFromJson", new Object[0]);
            }
        }
    }

    public static String h(k kVar) {
        l4 l4Var = g3.V7;
        return n0.a((String) kVar.a(((Boolean) kVar.a(l4Var)).booleanValue() ? g3.U7 : g3.N6), ((Boolean) kVar.a(l4Var)).booleanValue() ? "2.0/mediate_debug" : "1.0/mediate_debug", kVar);
    }

    public static String i(k kVar) {
        l4 l4Var = g3.V7;
        return n0.a((String) kVar.a(((Boolean) kVar.a(l4Var)).booleanValue() ? g3.T7 : g3.M6), ((Boolean) kVar.a(l4Var)).booleanValue() ? "2.0/mediate_debug" : "1.0/mediate_debug", kVar);
    }
}
