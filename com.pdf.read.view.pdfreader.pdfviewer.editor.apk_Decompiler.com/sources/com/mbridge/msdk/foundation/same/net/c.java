package com.mbridge.msdk.foundation.same.net;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.net.exception.a;
import com.mbridge.msdk.foundation.same.report.campaignreport.b;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONObject;

public class c<T> implements b<T> {
    public int adType = 0;
    private b mRequestTime = null;
    public String placementId = "";
    private long startTime;
    public String unitId = "";

    public void calcRequestTime(long j) {
        b bVar = new b(new h());
        this.mRequestTime = bVar;
        bVar.b(this.unitId);
        this.mRequestTime.b(1);
        b bVar2 = this.mRequestTime;
        bVar2.a((j - this.startTime) + "");
    }

    public void onCancel() {
    }

    public void onError(a aVar) {
    }

    public void onFinish() {
    }

    public void onNetworking() {
    }

    public void onPreExecute() {
        this.startTime = System.currentTimeMillis();
    }

    public void onProgressChange(long j, long j2) {
    }

    public void onRetry() {
    }

    public void onSuccess(e<T> eVar) {
        try {
            String str = com.mbridge.msdk.foundation.controller.c.m().b() + "_" + this.placementId + "_" + this.unitId + "_" + this.adType;
            com.mbridge.msdk.setting.h.b().a(this.unitId);
            o0.b("Listener", eVar.c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
            T t = eVar.c;
            if (t instanceof JSONObject) {
                com.mbridge.msdk.foundation.same.net.utils.c.b().a(str, ((JSONObject) t).optInt("status"), ((JSONObject) eVar.c).toString(), System.currentTimeMillis());
            }
            if (eVar.c instanceof String) {
                com.mbridge.msdk.foundation.same.net.utils.c.b().a(str, new JSONObject((String) eVar.c).optInt("status"), (String) eVar.c, System.currentTimeMillis());
            }
        } catch (Exception e) {
            o0.b("Listener", e.getMessage());
        }
    }

    public void saveHbState(int i) {
        b bVar = this.mRequestTime;
        if (bVar != null) {
            bVar.c(i);
        }
    }

    public void saveRequestTime(int i) {
        b bVar = this.mRequestTime;
        if (bVar != null) {
            bVar.a(i);
            this.mRequestTime.a();
        }
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setPlacementId(String str) {
        this.placementId = str;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }
}
