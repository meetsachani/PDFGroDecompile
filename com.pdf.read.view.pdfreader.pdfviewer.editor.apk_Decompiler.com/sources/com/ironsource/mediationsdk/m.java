package com.ironsource.mediationsdk;

import com.ironsource.cn;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.r;
import java.util.HashSet;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public abstract class m {
    private HashSet<ImpressionDataListener> a;

    /* renamed from: b  reason: collision with root package name */
    protected r f4964b = new r();
    protected IronSourceSegment c;
    protected AdInfo d;

    public m(HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        new HashSet();
        this.a = hashSet;
        this.c = ironSourceSegment;
    }

    public void a(m5 m5Var, String str) {
        HashSet hashSet;
        if (m5Var != null) {
            ImpressionData a2 = m5Var.a(str);
            if (a2 != null) {
                synchronized (this) {
                    hashSet = (HashSet) this.a.clone();
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ImpressionDataListener impressionDataListener = (ImpressionDataListener) it2.next();
                    IronLog ironLog = IronLog.CALLBACK;
                    ironLog.info("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + a2);
                    impressionDataListener.onImpressionSuccess(a2);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
    }

    public void b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.a.add(impressionDataListener);
        }
    }

    public void c() {
        synchronized (this) {
            this.a.clear();
        }
    }

    public String e() {
        return "fallback_" + System.currentTimeMillis();
    }

    public void f() {
        this.d = null;
    }

    public void a(IronSource.AD_UNIT ad_unit) {
        this.f4964b.a(ad_unit, false);
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.c = ironSourceSegment;
    }

    public void a(ImpressionData impressionData, cn cnVar) {
        if (impressionData != null) {
            this.d = new AdInfo(impressionData, cnVar);
        }
    }

    public void a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.a.remove(impressionDataListener);
        }
    }

    public void a(JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        boolean z = false;
        if (jSONObject != null) {
            z = jSONObject.optBoolean(d.f, false);
        }
        this.f4964b.a(ad_unit, z);
    }
}
