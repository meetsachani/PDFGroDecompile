package com.ironsource;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class no {
    @NotNull
    private final ConcurrentHashMap<String, JSONObject> a;

    public no() {
        this((ConcurrentHashMap) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ no a(no noVar, ConcurrentHashMap<String, JSONObject> concurrentHashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            concurrentHashMap = noVar.a;
        }
        return noVar.a(concurrentHashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof no) && C8255OooO0o0.OooO0o(this.a, ((no) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkDataStore(networkDataMap=" + this.a + ')';
    }

    public no(@NotNull ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        C8255OooO0o0.OooOOO0(concurrentHashMap, "networkDataMap");
        this.a = concurrentHashMap;
    }

    @NotNull
    public final no a(@NotNull ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        C8255OooO0o0.OooOOO0(concurrentHashMap, "networkDataMap");
        return new no(concurrentHashMap);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ no(ConcurrentHashMap concurrentHashMap, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    private final ConcurrentHashMap<String, JSONObject> a() {
        return this.a;
    }

    public final void a(@NotNull AbstractAdapter abstractAdapter) {
        C8255OooO0o0.OooOOO0(abstractAdapter, ne.E1);
        Set<Map.Entry<String, JSONObject>> entrySet = this.a.entrySet();
        C8255OooO0o0.OooOO0o(entrySet, "networkDataMap.entries");
        ArrayList arrayList = new ArrayList();
        for (T next : entrySet) {
            if (c.a((String) ((Map.Entry) next).getKey(), abstractAdapter)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            C8255OooO0o0.OooOO0o(key, "it.key");
            Object value = entry.getValue();
            C8255OooO0o0.OooOO0o(value, "it.value");
            abstractAdapter.setNetworkData(new v((String) key, (JSONObject) value));
        }
    }

    public final void a(@Nullable AdapterBaseWrapper adapterBaseWrapper) {
        Set<Map.Entry<String, JSONObject>> entrySet = this.a.entrySet();
        C8255OooO0o0.OooOO0o(entrySet, "networkDataMap.entries");
        ArrayList arrayList = new ArrayList();
        for (T next : entrySet) {
            if (c.a((String) ((Map.Entry) next).getKey(), adapterBaseWrapper)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper != null ? adapterBaseWrapper.getAdapterBaseInterface() : null;
            C8255OooO0o0.OooOO0O(adapterBaseInterface, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface");
            Object key = entry.getKey();
            C8255OooO0o0.OooOO0o(key, "it.key");
            Object value = entry.getValue();
            C8255OooO0o0.OooOO0o(value, "it.value");
            ((AdapterNetworkDataInterface) adapterBaseInterface).setNetworkData(new v((String) key, (JSONObject) value));
        }
    }

    public final void a(@NotNull v vVar) {
        C8255OooO0o0.OooOOO0(vVar, "networkData");
        if (!this.a.containsKey(vVar.a())) {
            this.a.put(vVar.a(), vVar.allData());
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.a;
            String a2 = vVar.a();
            JSONObject jSONObject = this.a.get(vVar.a());
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject deepMergeJSONObjects = IronSourceUtils.deepMergeJSONObjects(jSONObject, vVar.allData());
            C8255OooO0o0.OooOO0o(deepMergeJSONObjects, "deepMergeJSONObjects(\n  …), networkData.allData())");
            concurrentHashMap.put(a2, deepMergeJSONObjects);
        } catch (Exception e) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("error while merging network data: " + e.getMessage());
        }
    }
}
