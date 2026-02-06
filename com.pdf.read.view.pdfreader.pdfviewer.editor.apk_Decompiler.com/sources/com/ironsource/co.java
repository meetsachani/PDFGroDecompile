package com.ironsource;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.p7;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class co extends p7<go, AdapterAdListener> implements p2 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public co(@Nullable List<? extends NetworkSettings> list, @NotNull tn tnVar, @Nullable String str, @NotNull xk xkVar, @Nullable IronSourceSegment ironSourceSegment) {
        super(new Cdo(str, list, tnVar), xkVar, ironSourceSegment);
        C8255OooO0o0.OooOOO0(tnVar, ch.p);
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
    }

    public void G() {
    }

    public boolean H() {
        return false;
    }

    public final void M() {
        lw lwVar;
        bn bnVar;
        IronLog.INTERNAL.verbose();
        try {
            go goVar = (go) this.a.d();
            if (goVar != null) {
                Integer r = goVar.r();
                int a = r == null ? this.C.a(this.o.b()) : r.intValue();
                c2 c2Var = this.s;
                if (!(c2Var == null || (bnVar = c2Var.f) == null)) {
                    bnVar.a(a);
                }
                goVar.P();
                this.a.a((s7<?>) null);
                this.a.b((s7<?>) null);
            }
            this.i = null;
            a(p7.f.NONE);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyNativeAd - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(b(sb));
            c2 c2Var2 = this.s;
            if (c2Var2 != null && (lwVar = c2Var2.j) != null) {
                lwVar.g(sb);
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public go a(@NotNull NetworkSettings networkSettings, @NotNull BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, int i, @NotNull String str, @NotNull m5 m5Var) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = baseAdAdapter;
        C8255OooO0o0.OooOOO0(baseAdAdapter2, ne.E1);
        C8255OooO0o0.OooOOO0(str, "currentAuctionId");
        m5 m5Var2 = m5Var;
        C8255OooO0o0.OooOOO0(m5Var2, "item");
        return new go(this, new k1(IronSource.AD_UNIT.NATIVE_AD, this.o.o(), i, this.g, str, this.e, this.f, networkSettings, this.o.n()), baseAdAdapter2, this.i, m5Var2, this);
    }

    @NotNull
    public j2 g() {
        return new jb();
    }

    @NotNull
    public String l() {
        return "NA";
    }

    @NotNull
    public String o() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    public boolean v() {
        return false;
    }

    @NotNull
    public Map<String, Object> a(@NotNull z1 z1Var) {
        C8255OooO0o0.OooOOO0(z1Var, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> a = super.a(z1Var);
        Placement placement = this.i;
        if (placement != null) {
            C8255OooO0o0.OooOO0o(a, "data");
            a.put("placement", placement.getPlacementName());
        }
        UUID uuid = this.w;
        if (uuid != null) {
            C8255OooO0o0.OooOO0o(a, "data");
            a.put(IronSourceConstants.EVENTS_OBJECT_ID, uuid);
        }
        C8255OooO0o0.OooOO0o(a, "data");
        return a;
    }

    @NotNull
    public JSONObject b(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        C8255OooO0o0.OooOO0o(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    public final void a(@NotNull InternalNativeAdListener internalNativeAdListener) {
        C8255OooO0o0.OooOOO0(internalNativeAdListener, "nativeAdListener");
        a((j2) new bo(internalNativeAdListener));
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.t.a(ironSourceError);
    }

    public final void a(@Nullable Placement placement) {
        int i;
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + placement);
        if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{placement == null ? "placement is null" : "placement name is empty"}, 1));
            i = y1.b(this.o.b());
        } else if (this.E.b(ContextProvider.getInstance().getApplicationContext(), placement, this.o.b())) {
            str = String.format("placement %s is capped", Arrays.copyOf(new Object[]{placement.getPlacementName()}, 1));
            i = y1.f(this.o.b());
        } else {
            str = null;
            i = 510;
        }
        if (!TextUtils.isEmpty(str)) {
            IronLog.API.error(b(str));
            a(i, str, false);
            return;
        }
        this.i = placement;
        A();
    }

    public void a(@Nullable s7<?> s7Var, @Nullable AdInfo adInfo) {
        if (s7Var instanceof go) {
            go goVar = (go) s7Var;
            this.t.a(goVar.Q(), goVar.R(), adInfo);
        }
    }
}
