package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.r4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private Map f3370b;
    private Bundle c;
    private Bundle d;
    private Boolean e;
    private Boolean f;
    private String g;
    private boolean h;
    private String i;
    private String j;
    private long k;
    private MaxAdFormat l;

    private MaxAdapterParametersImpl() {
    }

    public static MaxAdapterParametersImpl a(q2 q2Var) {
        MaxAdapterParametersImpl a2 = a((a3) q2Var);
        a2.i = q2Var.P();
        a2.j = q2Var.E();
        a2.k = q2Var.D();
        return a2;
    }

    public MaxAdFormat getAdFormat() {
        return this.l;
    }

    public String getAdUnitId() {
        return this.a;
    }

    public long getBidExpirationMillis() {
        return this.k;
    }

    public String getBidResponse() {
        return this.j;
    }

    public String getConsentString() {
        return this.g;
    }

    public Bundle getCustomParameters() {
        return this.d;
    }

    public Map<String, Object> getLocalExtraParameters() {
        return this.f3370b;
    }

    public Bundle getServerParameters() {
        return this.c;
    }

    public String getThirdPartyAdPlacementId() {
        return this.i;
    }

    public Boolean hasUserConsent() {
        return this.e;
    }

    public Boolean isAgeRestrictedUser() {
        return null;
    }

    public Boolean isDoNotSell() {
        return this.f;
    }

    public boolean isTesting() {
        return this.h;
    }

    public static MaxAdapterParametersImpl a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl a2 = a((a3) r4Var);
        a2.a = str;
        a2.l = maxAdFormat;
        return a2;
    }

    public static MaxAdapterParametersImpl a(a3 a3Var) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.a = a3Var.getAdUnitId();
        maxAdapterParametersImpl.e = a3Var.n();
        maxAdapterParametersImpl.f = a3Var.o();
        maxAdapterParametersImpl.g = a3Var.d();
        maxAdapterParametersImpl.f3370b = a3Var.i();
        maxAdapterParametersImpl.c = a3Var.l();
        maxAdapterParametersImpl.d = a3Var.f();
        maxAdapterParametersImpl.h = a3Var.p();
        return maxAdapterParametersImpl;
    }
}
