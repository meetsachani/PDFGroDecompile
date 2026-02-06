package com.ironsource;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class b0 implements b2 {
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a0 f4641b;
    @Nullable
    private final BaseAdAdapter<?, ?> c;

    public b0(@NotNull u2 u2Var, @NotNull a0 a0Var, @Nullable BaseAdAdapter<?, ?> baseAdAdapter) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        this.a = u2Var;
        this.f4641b = a0Var;
        this.c = baseAdAdapter;
    }

    @NotNull
    public Map<String, Object> a(@NotNull z1 z1Var) {
        String str;
        C8255OooO0o0.OooOOO0(z1Var, NotificationCompat.CATEGORY_EVENT);
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter baseAdAdapter = this.c;
            String str2 = "";
            if (baseAdAdapter != null) {
                AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
                C8255OooO0o0.OooOO0(networkAdapter);
                str = networkAdapter.getAdapterVersion();
            } else {
                str = str2;
            }
            C8255OooO0o0.OooOO0o(str, "if (adapter != null) ada…!!.adapterVersion else \"\"");
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, str);
            BaseAdAdapter baseAdAdapter2 = this.c;
            if (baseAdAdapter2 != null) {
                AdapterBaseInterface networkAdapter2 = baseAdAdapter2.getNetworkAdapter();
                C8255OooO0o0.OooOO0(networkAdapter2);
                str2 = networkAdapter2.getNetworkSDKVersion();
            }
            C8255OooO0o0.OooOO0(str2);
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str2);
        } catch (Exception e) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e, "could not get adapter version for event data ");
            SJowARcXwM.append(this.f4641b.w());
            IronLog.INTERNAL.error(m1.a(this.a, SJowARcXwM.toString(), (String) null, 2, (Object) null));
        }
        String i = this.f4641b.j().i();
        C8255OooO0o0.OooOO0o(i, "instanceData.adapterConfig.subProviderId");
        hashMap.put("spId", i);
        String a2 = this.f4641b.j().a();
        C8255OooO0o0.OooOO0o(a2, "instanceData.adapterConfig.adSourceNameForEvents");
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, a2);
        hashMap.put("instanceType", Integer.valueOf(this.f4641b.s()));
        String k = this.f4641b.n().k();
        u2 u2Var = this.a;
        C8255OooO0o0.OooOO0o(k, m5.s);
        String e2 = u2Var.e(k);
        if (!TextUtils.isEmpty(e2)) {
            hashMap.put("dynamicDemandSource", e2);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f4641b.v()));
        if (!TextUtils.isEmpty(this.f4641b.u().getCustomNetwork())) {
            String customNetwork = this.f4641b.u().getCustomNetwork();
            C8255OooO0o0.OooOO0o(customNetwork, "instanceData.providerSettings.customNetwork");
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, customNetwork);
        }
        return hashMap;
    }
}
