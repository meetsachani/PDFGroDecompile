package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.a3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.hi;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.q9;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public abstract class y implements hi.b {
    protected AbstractAdapter a;

    /* renamed from: b  reason: collision with root package name */
    protected a3 f4994b;
    private boolean c;
    protected JSONObject d;
    protected String e;
    protected int f;
    protected Long g = null;

    public y(a3 a3Var, AbstractAdapter abstractAdapter) {
        this.f4994b = a3Var;
        this.a = abstractAdapter;
        this.d = a3Var.c();
    }

    public void a(String str) {
        a(str, 0);
    }

    public int b() {
        return this.f4994b.e();
    }

    public String c() {
        return this.f4994b.f();
    }

    public abstract IronSource.AD_UNIT d();

    public Long e() {
        return this.g;
    }

    public String f() {
        return OooOOO0.OyIbF7L6XB(i(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, hashCode());
    }

    public int g() {
        return this.f4994b.d();
    }

    public boolean h() {
        return this.c;
    }

    public String i() {
        return this.f4994b.h().isMultipleInstances() ? this.f4994b.h().getProviderTypeForReflection() : this.f4994b.h().getProviderName();
    }

    public String j() {
        return this.f4994b.g();
    }

    public abstract String k();

    public int l() {
        return 1;
    }

    public Map<String, Object> m() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.a;
            String str = "";
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : str);
            AbstractAdapter abstractAdapter2 = this.a;
            if (abstractAdapter2 != null) {
                str = abstractAdapter2.getCoreSDKVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str);
            hashMap.put("spId", this.f4994b.i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f4994b.a());
            hashMap.put("instanceType", Integer.valueOf(p() ? 2 : 1));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(l()));
            if (!TextUtils.isEmpty(this.e)) {
                hashMap.put("dynamicDemandSource", this.e);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, "getProviderEventData " + c() + ")", th);
        }
        return hashMap;
    }

    public int n() {
        return this.f;
    }

    public boolean o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.a.isUsingActivityBeforeImpression(d())) {
                return false;
            }
            ironLog.verbose(c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("Exception while calling adapter.isUsingActivityBeforeImpression() - ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            return true;
        }
    }

    public boolean p() {
        return this.f4994b.j();
    }

    public void q() {
        try {
            AbstractAdapter abstractAdapter = this.a;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.f4994b.b(), this.d);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception - " + th.getMessage());
        }
        this.a = null;
    }

    public boolean r() {
        if (o()) {
            return false;
        }
        return p() || s();
    }

    public boolean s() {
        return this.f4994b.k();
    }

    private void a(String str, int i) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, k() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c() + " : " + str, i);
    }

    public void b(String str) {
        a(str, 3);
    }

    public void c(String str) {
        this.e = d.b().c(str);
    }

    public void a(boolean z) {
        this.c = z;
    }
}
