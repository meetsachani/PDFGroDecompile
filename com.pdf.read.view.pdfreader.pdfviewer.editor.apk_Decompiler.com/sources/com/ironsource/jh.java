package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class jh implements z2 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4858b = "jh";
    private static jh c;
    /* access modifiers changed from: private */
    public final Map<String, di> a = C0810OooO0o.OooOOO0();

    public class a implements Runnable {
        final /* synthetic */ ih a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f4859b;
        final /* synthetic */ String c;

        public a(ih ihVar, Context context, String str) {
            this.a = ihVar;
            this.f4859b = context;
            this.c = str;
        }

        public void run() {
            jh.this.a.put(this.c, new dh(this.a, this.f4859b));
        }
    }

    private bh a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(d9.h.O));
            String obj = jSONObject2.get("height").toString();
            String obj2 = jSONObject2.get("width").toString();
            return new bh(Integer.parseInt(obj2), Integer.parseInt(obj), jSONObject2.get("label").toString());
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            return new bh();
        }
    }

    private bh b(JSONObject jSONObject) {
        bh bhVar = new bh();
        try {
            return a(jSONObject);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return bhVar;
        }
    }

    public String c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || !jSONObject.has("adViewId")) {
            return (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId");
        }
        return jSONObject.getString("adViewId");
    }

    public void d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f4858b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (this.a.containsKey(string)) {
            di diVar = this.a.get(string);
            if (diVar != null) {
                diVar.c(jSONObject, str, str2);
            }
        } else {
            Logger.i(f4858b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
    }

    private boolean d(JSONObject jSONObject) {
        return jSONObject.optBoolean(d9.h.s0);
    }

    @Nullable
    public di a(String str) {
        if (str.isEmpty() || !this.a.containsKey(str)) {
            return null;
        }
        return this.a.get(str);
    }

    public void b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f4858b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (this.a.containsKey(string)) {
            di diVar = this.a.get(string);
            String string2 = jSONObject.getString(d9.h.v0);
            if (diVar != null) {
                diVar.a(string2, str, str2);
            }
        } else {
            Logger.i(f4858b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
    }

    public void c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f4858b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (this.a.containsKey(string)) {
            di diVar = this.a.get(string);
            this.a.remove(string);
            if (diVar != null) {
                diVar.a(str, str2);
            }
        } else {
            Logger.i(f4858b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
    }

    public static synchronized jh a() {
        jh jhVar;
        synchronized (jh.class) {
            try {
                if (c == null) {
                    c = new jh();
                }
                jhVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jhVar;
    }

    public void a(eh ehVar, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            bh b2 = b(jSONObject);
            if (!this.a.containsKey(string)) {
                ih ihVar = new ih(ehVar, context, string, b2);
                ihVar.e(IronSourceStorageUtils.getNetworkStorageDir(context));
                ihVar.b(jSONObject, str, str2);
                if (d(jSONObject)) {
                    pg.a.d(new a(ihVar, context, string));
                } else {
                    this.a.put(string, ihVar);
                }
            } else {
                Logger.i(f4858b, "sendMessageToAd fail - collection already contain adViewId");
                throw new Exception("collection already contain adViewId");
            }
        } else {
            Logger.i(f4858b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f4858b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (this.a.containsKey(string)) {
            di diVar = this.a.get(string);
            if (diVar != null) {
                diVar.a(jSONObject, str, str2);
            }
        } else {
            Logger.i(f4858b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
    }
}
