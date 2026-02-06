package com.bytedance.sdk.openadsdk.HO;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

public class eV implements EM {
    Handler Is = null;
    private EM vDE;

    public eV(EM em) {
        this.vDE = em;
    }

    private Context Da() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", (Class[]) null);
            method.setAccessible(true);
            Object invoke = method.invoke((Object) null, (Object[]) null);
            return (Application) invoke.getClass().getMethod("getApplication", (Class[]) null).invoke(invoke, (Object[]) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Handler EM() {
        EM em = this.vDE;
        if (em != null && em.bTR() != null) {
            return this.vDE.EM();
        }
        Handler handler = new Handler(Is("pag_strategy", -1).getLooper());
        this.Is = handler;
        return handler;
    }

    public String Eq() {
        EM em = this.vDE;
        return (em == null || TextUtils.isEmpty(em.Eq())) ? "null" : this.vDE.Eq();
    }

    public ExecutorService Is() {
        EM em = this.vDE;
        if (em == null || em.Is() == null) {
            return Executors.newCachedThreadPool();
        }
        return this.vDE.Is();
    }

    public Map<String, String> bTR() {
        EM em = this.vDE;
        return (em == null || em.bTR() == null) ? new HashMap() : this.vDE.bTR();
    }

    public String eV() {
        EM em = this.vDE;
        if (em != null) {
            return em.eV();
        }
        return null;
    }

    public JSONObject rJU() {
        EM em = this.vDE;
        if (em != null) {
            return em.rJU();
        }
        return null;
    }

    public Context vDE() {
        EM em = this.vDE;
        return (em == null || em.vDE() == null) ? Da() : this.vDE.vDE();
    }

    public JSONObject Is(JSONObject jSONObject) {
        EM em = this.vDE;
        return em != null ? em.Is(jSONObject) : jSONObject;
    }

    public HandlerThread Is(String str, int i) {
        HandlerThread Is2;
        EM em = this.vDE;
        if (em != null && (Is2 = em.Is(str, i)) != null) {
            return Is2;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }
}
