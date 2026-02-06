package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class Oc {
    public final Rc a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f4400b;

    public Oc(Rc rc, LinkedHashSet linkedHashSet) {
        C8255OooO0o0.OooOOO0(rc, "networkRequest");
        C8255OooO0o0.OooOOO0(linkedHashSet, "inMobiUnifiedIdInterfaceSet");
        this.a = rc;
        this.f4400b = linkedHashSet;
    }

    public final void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        synchronized (Nc.class) {
            try {
                if (!this.a.A.get()) {
                    Nc.a();
                    C6030u5.b(Pc.a(jSONObject, C6030u5.b()));
                    JSONObject a2 = Pc.a(C6030u5.b());
                    for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.f4400b) {
                        if (a2 == null) {
                            Pc.a(inMobiUnifiedIdInterface, (JSONObject) null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                        } else {
                            Pc.a(inMobiUnifiedIdInterface, a2, (Error) null);
                        }
                    }
                    this.f4400b.clear();
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
            }
        }
    }

    public final void a(C5859i9 i9Var) {
        C5764c4 c4Var;
        synchronized (Nc.class) {
            C5764c4 c4Var2 = null;
            if (i9Var != null) {
                try {
                    c4Var = i9Var.a;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                c4Var = null;
            }
            Objects.toString(c4Var);
            if (i9Var != null) {
                c4Var2 = i9Var.a;
            }
            Objects.toString(c4Var2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i9Var != null) {
                linkedHashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, i9Var.a);
            }
            C5862ic icVar = C5862ic.a;
            C5862ic.b("UnifiedIdNetworkResponseFailure", linkedHashMap, C5922mc.SDK);
            if (!this.a.A.get()) {
                Nc.a();
                a();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void a() {
        JSONObject a2 = Pc.a(C6030u5.b());
        if (a2 != null) {
            try {
                if (a2.has("ufids") && a2.getJSONArray("ufids").length() > 0) {
                    for (InMobiUnifiedIdInterface a3 : this.f4400b) {
                        Pc.a(a3, a2, (Error) null);
                    }
                    this.f4400b.clear();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            } catch (Throwable th) {
                this.f4400b.clear();
                throw th;
            }
        }
        for (InMobiUnifiedIdInterface a4 : this.f4400b) {
            Pc.a(a4, (JSONObject) null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
        }
        this.f4400b.clear();
    }
}
