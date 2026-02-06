package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class b9 {
    @Nullable
    private Boolean a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final vf f4644b = on.s.d().f();

    @Nullable
    public final Boolean a() {
        return this.a;
    }

    @NotNull
    public final vf b() {
        return this.f4644b;
    }

    private final Boolean a(NetworkSettings networkSettings) {
        if (networkSettings == null || networkSettings.isCustomNetwork()) {
            return this.a;
        }
        return networkSettings.getApplicationSettings().has(c9.a) ? Boolean.valueOf(networkSettings.getApplicationSettings().optBoolean(c9.a)) : this.a;
    }

    public final void a(int i) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            String K = this.f4644b.K(ContextProvider.getInstance().getApplicationContext());
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, i + ';' + K);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(C6887OooO0oo.OoooOO0(e));
        }
        on.s.d().z().a(new zb(ac.CONSENT_TCF_CODE, mediationAdditionalData));
    }

    public final void a(int i, @NotNull ConcurrentHashMap<String, NetworkSettings> concurrentHashMap) {
        JSONObject applicationSettings;
        C8255OooO0o0.OooOOO0(concurrentHashMap, xs.f5349b);
        String K = this.f4644b.K(ContextProvider.getInstance().getApplicationContext());
        IronLog ironLog = IronLog.API;
        ironLog.general("TCF Additional Consent: " + K);
        ironLog.general("CMP ID: " + i);
        ironLog.general("Network Consent Reporting:");
        ironLog.general("----------------------------");
        Collection<NetworkSettings> values = concurrentHashMap.values();
        C8255OooO0o0.OooOO0o(values, "providerSettings.values");
        ArrayList arrayList = new ArrayList();
        for (T next : values) {
            NetworkSettings networkSettings = (NetworkSettings) next;
            if (networkSettings.getProviderDefaultInstance() != null && !C8255OooO0o0.OooO0o(networkSettings.getProviderDefaultInstance(), IronSourceConstants.SUPERSONIC_CONFIG_NAME) && (applicationSettings = networkSettings.getApplicationSettings()) != null && applicationSettings.has(c9.a)) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (hashSet.add(((NetworkSettings) next2).getProviderDefaultInstance())) {
                arrayList2.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NetworkSettings networkSettings2 = (NetworkSettings) it3.next();
            IronLog ironLog2 = IronLog.API;
            StringBuilder sb = new StringBuilder();
            sb.append(networkSettings2.getProviderDefaultInstance());
            sb.append(": ");
            JSONObject applicationSettings2 = networkSettings2.getApplicationSettings();
            sb.append(applicationSettings2 != null ? Boolean.valueOf(applicationSettings2.optBoolean(c9.a)) : null);
            ironLog2.general(sb.toString());
        }
    }

    public final void a(@NotNull AbstractAdapter abstractAdapter, @Nullable NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(abstractAdapter, ne.E1);
        try {
            Boolean a2 = a(networkSettings);
            if (a2 != null) {
                abstractAdapter.setNewConsent(a2.booleanValue());
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("error while setting consent of ", th);
            OyIbF7L6XB.append(abstractAdapter.getProviderName());
            OyIbF7L6XB.append(": ");
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            a(sb);
            IronLog.INTERNAL.error(sb);
        }
    }

    public final void a(@NotNull AdapterBaseInterface adapterBaseInterface, @Nullable NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(adapterBaseInterface, ne.E1);
        try {
            Boolean a2 = a(networkSettings);
            if (a2 != null && (adapterBaseInterface instanceof AdapterConsentInterface)) {
                ((AdapterConsentInterface) adapterBaseInterface).setConsent(a2.booleanValue());
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("error while setting consent of ", th);
            OyIbF7L6XB.append(networkSettings != null ? networkSettings.getProviderName() : null);
            OyIbF7L6XB.append(": ");
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            a(sb);
            IronLog.INTERNAL.error(sb);
        }
    }

    private final void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("reason", str);
            }
            wj.i().a(new zb(ac.TROUBLESHOOTING_CONSENT_INTERNAL_ERROR, jSONObject));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public final void a(@NotNull ConcurrentHashMap<String, AbstractAdapter> concurrentHashMap, @NotNull ConcurrentHashMap<String, AdapterBaseWrapper> concurrentHashMap2) {
        Unit unit;
        C8255OooO0o0.OooOOO0(concurrentHashMap, "adapters");
        C8255OooO0o0.OooOOO0(concurrentHashMap2, "networkAdapters");
        for (AbstractAdapter next : concurrentHashMap.values()) {
            C8255OooO0o0.OooOO0o(next, ne.E1);
            a(next, (NetworkSettings) null);
        }
        for (AdapterBaseWrapper next2 : concurrentHashMap2.values()) {
            AdapterBaseInterface adapterBaseInterface = next2.getAdapterBaseInterface();
            if (adapterBaseInterface != null) {
                a(adapterBaseInterface, next2.getSettings());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                IronLog.INTERNAL.error("adapter is null");
            }
        }
    }

    public final void a(boolean z) {
        this.a = Boolean.valueOf(z);
    }
}
