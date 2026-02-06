package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.a3;
import com.ironsource.a8;
import com.ironsource.ac;
import com.ironsource.h7;
import com.ironsource.ib;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.q9;
import com.ironsource.tk;
import com.ironsource.uu;
import com.ironsource.wj;
import com.ironsource.xq;
import com.ironsource.zb;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class x extends y implements BannerSmashListener, uu.a, a8 {
    private k h;
    private uu i;
    private a j;
    private xq k;
    private IronSourceBannerLayout l;
    private String m;
    private JSONObject n;
    private int o;
    private String p;
    private h7 q;
    private final Object r;
    private ib s;
    private boolean t;
    private boolean u;
    private JSONObject v;

    public enum a {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        LOAD_FAILED,
        DESTROYED
    }

    public x(k kVar, xq xqVar, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i2, String str, JSONObject jSONObject, int i3, String str2, boolean z) {
        super(new a3(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.r = new Object();
        this.j = a.NONE;
        this.h = kVar;
        this.i = new uu(kVar.e());
        this.k = xqVar;
        this.f = i2;
        this.m = str;
        this.o = i3;
        this.p = str2;
        this.n = jSONObject;
        this.t = z;
        this.v = null;
        if (r()) {
            u();
        }
    }

    private void A() {
        IronLog.INTERNAL.verbose();
        a(a.INIT_IN_PROGRESS);
        F();
        try {
            if (this.a == null) {
                return;
            }
            if (p()) {
                this.a.initBannerForBidding(this.h.a(), this.h.i(), this.d, this);
            } else {
                this.a.initBanners(this.h.a(), this.h.i(), this.d, this);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception while trying to init banner from " + this.a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
            a(ac.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    private boolean B() {
        boolean z;
        synchronized (this.r) {
            z = this.j == a.DESTROYED;
        }
        return z;
    }

    private boolean C() {
        boolean z;
        synchronized (this.r) {
            z = this.j == a.LOADED;
        }
        return z;
    }

    private void F() {
        if (this.a != null) {
            try {
                String pluginType = ConfigFile.getConfigFile().getPluginType();
                if (!TextUtils.isEmpty(pluginType)) {
                    this.a.setPluginData(pluginType);
                }
            } catch (Throwable th) {
                q9.d().a(th);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("Exception while trying to set custom params from " + this.a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
                a(ac.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_internal)}, new Object[]{"reason", th.getLocalizedMessage()}});
            }
        }
    }

    private boolean b(ac acVar) {
        return acVar == ac.BN_INSTANCE_LOAD_SUCCESS || acVar == ac.BN_INSTANCE_LOAD || acVar == ac.BN_INSTANCE_RELOAD || acVar == ac.BN_INSTANCE_RELOAD_SUCCESS || acVar == ac.BN_INSTANCE_CLICK || acVar == ac.BN_INSTANCE_DESTROY || acVar == ac.BN_INSTANCE_LOAD_ERROR || acVar == ac.BN_INSTANCE_LOAD_NO_FILL || acVar == ac.BN_INSTANCE_RELOAD_NO_FILL || acVar == ac.BN_INSTANCE_PRESENT_SCREEN || acVar == ac.BN_INSTANCE_DISMISS_SCREEN || acVar == ac.BN_INSTANCE_LEAVE_APP || acVar == ac.BN_INSTANCE_SHOW;
    }

    private void u() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isBidder = " + p() + ", shouldEarlyInit = " + s());
        this.u = true;
        A();
    }

    public void D() {
        this.a.onBannerViewBound(this.f4994b.h().getBannerSettings());
    }

    public void E() {
        this.a.onBannerViewWillBind(this.f4994b.h().getBannerSettings());
    }

    public void a() {
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a aVar = a.INIT_IN_PROGRESS;
        a aVar2 = a.LOAD_FAILED;
        if (a(aVar, aVar2)) {
            ironLog.verbose("init timed out");
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, "Timed out");
        } else if (a(a.LOADING, aVar2)) {
            ironLog.verbose("load timed out");
            ironSourceError = new IronSourceError(608, "Timed out");
        } else {
            ironLog.error("unexpected state - " + this.j);
            return;
        }
        a(ironSourceError);
    }

    public void collectBiddingData(AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        a(ac.BN_INSTANCE_COLLECT_TOKEN);
        try {
            this.a.collectBannerBiddingData(this.d, adData != null ? tk.a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception while trying to collectBannerBiddingData from " + this.a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
        }
    }

    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.BANNER;
    }

    public String k() {
        return "ProgBannerSmash";
    }

    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(f());
        a(ac.BN_INSTANCE_CLICK);
        xq xqVar = this.k;
        if (xqVar != null) {
            xqVar.b(this);
        }
    }

    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(f());
        a(ac.BN_INSTANCE_LEAVE_APP);
        xq xqVar = this.k;
        if (xqVar != null) {
            xqVar.c(this);
        }
    }

    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "error = " + ironSourceError);
        this.i.e();
        if (a(a.LOADING, a.LOAD_FAILED)) {
            a(ironSourceError);
        }
    }

    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose(f());
        this.i.e();
        if (a(a.LOADING, a.LOADED)) {
            a(this.t ? ac.BN_INSTANCE_RELOAD_SUCCESS : ac.BN_INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.s))}});
            xq xqVar = this.k;
            if (xqVar != null) {
                xqVar.a(this, view, layoutParams);
                return;
            }
            return;
        }
        a(this.t ? ac.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS : ac.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS);
    }

    public void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(f());
        a(ac.BN_INSTANCE_DISMISS_SCREEN);
        xq xqVar = this.k;
        if (xqVar != null) {
            xqVar.e(this);
        }
    }

    public void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(f());
        a(ac.BN_INSTANCE_PRESENT_SCREEN);
        xq xqVar = this.k;
        if (xqVar != null) {
            xqVar.d(this);
        }
    }

    public void onBannerAdShown() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (C()) {
            a(ac.BN_INSTANCE_SHOW);
            xq xqVar = this.k;
            if (xqVar != null) {
                xqVar.a(this);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.j);
        ac acVar = ac.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE;
        Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 1};
        a(acVar, new Object[][]{objArr, new Object[]{"reason", "Wrong State - " + this.j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c()}});
    }

    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "error = " + ironSourceError);
        this.i.e();
        if (a(a.INIT_IN_PROGRESS, a.NONE)) {
            xq xqVar = this.k;
            if (xqVar != null) {
                xqVar.a(ironSourceError, this, false);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.j);
    }

    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose(f());
        if (!a(a.INIT_IN_PROGRESS, a.READY_TO_LOAD)) {
            return;
        }
        if (this.u) {
            this.u = false;
        } else if (p()) {
        } else {
            if (!l.c(this.l)) {
                this.k.a(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, this.l == null ? "banner is null" : "banner is destroyed"), this, false);
            } else {
                a((String) null, this.v);
            }
        }
    }

    public void q() {
        this.i.d();
        super.q();
    }

    public void t() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a(ac.BN_INSTANCE_DESTROY);
        a(a.DESTROYED);
        AbstractAdapter abstractAdapter = this.a;
        if (abstractAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            abstractAdapter.destroyBanner(this.f4994b.h().getBannerSettings());
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("Exception while trying to destroy banner from " + this.a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            a(ac.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_destroy)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    public String v() {
        return !TextUtils.isEmpty(this.f4994b.h().getAdSourceNameForEvents()) ? this.f4994b.h().getAdSourceNameForEvents() : i();
    }

    public AbstractAdapter w() {
        return this.a;
    }

    public String x() {
        return this.m;
    }

    public String y() {
        return C2371HISPj7KHQ7.OyIbF7L6XB(f(), " - ");
    }

    public String z() {
        return this.f4994b.i();
    }

    public x(k kVar, xq xqVar, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i2, boolean z) {
        this(kVar, xqVar, networkSettings, abstractAdapter, i2, "", (JSONObject) null, 0, "", z);
    }

    public void a(ac acVar) {
        a(acVar, (Object[][]) null);
    }

    public void a(ac acVar, Object[][] objArr) {
        Map<String, Object> m2 = m();
        if (B()) {
            m2.put("reason", "banner is destroyed");
        } else {
            IronSourceBannerLayout ironSourceBannerLayout = this.l;
            if (ironSourceBannerLayout != null) {
                l.a(m2, ironSourceBannerLayout.getSize());
            }
        }
        if (!TextUtils.isEmpty(this.m)) {
            m2.put("auctionId", this.m);
        }
        JSONObject jSONObject = this.n;
        if (jSONObject != null && jSONObject.length() > 0) {
            m2.put("genericParams", this.n);
        }
        h7 h7Var = this.q;
        if (h7Var != null) {
            m2.put("placement", h7Var.getPlacementName());
        }
        if (b(acVar)) {
            wj.i().a(m2, this.o, this.p);
        }
        m2.put("sessionDepth", Integer.valueOf(this.f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m2.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(c() + " smash: BN sendMediationEvent " + Log.getStackTraceString(e));
            }
        }
        wj.i().a(new zb(acVar, new JSONObject(m2)));
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var, String str, JSONObject jSONObject) {
        xq xqVar;
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        this.q = h7Var;
        this.v = jSONObject;
        if (!l.c(ironSourceBannerLayout)) {
            String str2 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            ironLog.verbose(str2);
            xqVar = this.k;
            ironSourceError = new IronSourceError(610, str2);
        } else if (this.a == null) {
            ironLog.verbose("mAdapter is null");
            xqVar = this.k;
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER, "mAdapter is null");
        } else {
            this.l = ironSourceBannerLayout;
            this.i.a(this);
            try {
                if (p()) {
                    a(str, this.v);
                    return;
                } else {
                    A();
                    return;
                }
            } catch (Throwable th) {
                q9.d().a(th);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("exception = " + th.getLocalizedMessage());
                onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                return;
            }
        }
        xqVar.a(ironSourceError, this, false);
    }

    private void a(IronSourceError ironSourceError) {
        boolean z = ironSourceError.getErrorCode() == 606;
        boolean z2 = this.t;
        if (z) {
            a(z2 ? ac.BN_INSTANCE_RELOAD_NO_FILL : ac.BN_INSTANCE_LOAD_NO_FILL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.s))}});
        } else {
            a(z2 ? ac.BN_INSTANCE_RELOAD_ERROR : ac.BN_INSTANCE_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.s))}});
        }
        xq xqVar = this.k;
        if (xqVar != null) {
            xqVar.a(ironSourceError, this, z);
        }
    }

    private void a(a aVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "state = " + aVar.name());
        synchronized (this.r) {
            this.j = aVar;
        }
    }

    private void a(String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (a(a.READY_TO_LOAD, a.LOADING)) {
            this.s = new ib();
            a(this.t ? ac.BN_INSTANCE_RELOAD : ac.BN_INSTANCE_LOAD);
            if (this.a != null) {
                try {
                    if (p()) {
                        this.a.loadBannerForBidding(this.d, this.v, str, this.l, this);
                    } else {
                        this.a.loadBanner(this.d, this.v, this.l, this);
                    }
                } catch (Throwable th) {
                    q9.d().a(th);
                    IronLog ironLog2 = IronLog.INTERNAL;
                    ironLog2.error("Exception while trying to load banner from " + this.a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
                    onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                    a(ac.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadException)}, new Object[]{"reason", th.getLocalizedMessage()}});
                }
            }
        } else {
            ironLog.error("wrong state - state = " + this.j);
        }
    }

    private boolean a(a aVar, a aVar2) {
        boolean z;
        synchronized (this.r) {
            try {
                if (this.j == aVar) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose(y() + "set state from '" + this.j + "' to '" + aVar2 + "'");
                    this.j = aVar2;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
