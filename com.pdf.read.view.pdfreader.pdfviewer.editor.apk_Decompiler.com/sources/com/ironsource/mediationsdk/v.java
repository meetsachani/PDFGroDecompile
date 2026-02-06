package com.ironsource.mediationsdk;

import com.ironsource.ac;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.wj;
import com.ironsource.zb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class v implements AdapterNetworkData {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f4986b;

    public v(@NotNull String str, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "networkName");
        C8255OooO0o0.OooOOO0(jSONObject, "data");
        this.a = str;
        this.f4986b = new JSONObject(jSONObject.toString());
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public JSONObject allData() {
        return this.f4986b;
    }

    public final void b() {
        Iterator<String> keys = this.f4986b.keys();
        C8255OooO0o0.OooOO0o(keys, "networkData.keys()");
        wj.i().a(new zb(ac.SET_NETWORK_DATA, IronSourceUtils.getMediationAdditionalData(false).put(IronSourceConstants.EVENTS_EXT1, C0810OooO0o.OooOO0O(new StringBuilder(), this.a, " - ", OooOO0.o0000O0O(C8313OooO0Oo.OooO0O0(C8313OooO0Oo.Wja3o2vx62(keys)), ",", (String) null, (String) null, (Function1) null, 62)))));
    }

    @Nullable
    public <T> T dataByKeyIgnoreCase(@NotNull String str, @NotNull Class<T> cls) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "desiredKey");
        C8255OooO0o0.OooOOO0(cls, "valueType");
        Iterator<String> keys = allData().keys();
        C8255OooO0o0.OooOO0o(keys, "allData()\n          .keys()");
        Iterator it2 = C8313OooO0Oo.Wja3o2vx62(keys).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (C8337OooOOo0.o00Oo0((String) obj, str, true)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return null;
        }
        Object opt = allData().opt(str2);
        if (!cls.isInstance(opt)) {
            opt = null;
        }
        if (opt != null) {
            return cls.cast(opt);
        }
        return null;
    }

    @NotNull
    public JSONObject networkDataByAdUnit(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        JSONObject optJSONObject = this.f4986b.optJSONObject(ad_unit.toString());
        return optJSONObject == null ? new JSONObject() : optJSONObject;
    }

    @NotNull
    public String toString() {
        return "NetworkData(networkName=" + this.a + ", networkData=" + this.f4986b + ')';
    }

    private final void a(Collection<? extends AbstractAdapter> collection) {
        ArrayList o00000o0 = OooOO0.o00000o0(collection);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = o00000o0.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (c.a(this.a, (AbstractAdapter) next)) {
                arrayList.add(next);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((AbstractAdapter) it3.next()).setNetworkData(this);
        }
    }

    public final void a(@NotNull Collection<? extends AbstractAdapter> collection, @NotNull Collection<? extends AdapterBaseWrapper> collection2) {
        C8255OooO0o0.OooOOO0(collection, "adapters");
        C8255OooO0o0.OooOOO0(collection2, "networkAdapters");
        try {
            a(collection);
            b(collection2);
        } catch (Exception e) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("error while setting network data: " + e.getMessage());
        }
    }

    private final void b(Collection<? extends AdapterBaseWrapper> collection) {
        ArrayList o00000o0 = OooOO0.o00000o0(collection);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = o00000o0.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (c.a(this.a, (AdapterBaseWrapper) next)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((AdapterBaseWrapper) it3.next()).getAdapterBaseInterface());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (next2 instanceof AdapterNetworkDataInterface) {
                arrayList3.add(next2);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            ((AdapterNetworkDataInterface) it5.next()).setNetworkData(this);
        }
    }
}
