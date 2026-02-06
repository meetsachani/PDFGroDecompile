package com.ironsource;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONException;
import org.json.JSONObject;

public class gh {
    private eh a;

    /* renamed from: b  reason: collision with root package name */
    private yw f4795b = new yw();
    /* access modifiers changed from: private */
    public WebView c;
    private String d;
    /* access modifiers changed from: private */
    public String e = "gh";
    private String[] f = {"handleGetViewVisibility"};
    private final String[] g = {ch.h, ch.i, ch.g, "handleGetViewVisibility", ch.j};

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4796b;
        final /* synthetic */ String c;
        final /* synthetic */ JSONObject d;

        public a(String str, String str2, String str3, JSONObject jSONObject) {
            this.a = str;
            this.f4796b = str2;
            this.c = str3;
            this.d = jSONObject;
        }

        public void run() {
            try {
                if (!gh.this.b(this.a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.a;
                    Log.e(gh.this.e, str);
                    gh.this.a(this.f4796b, str);
                } else if (this.a.equalsIgnoreCase("handleGetViewVisibility")) {
                    gh.this.e(this.c);
                } else if (this.a.equalsIgnoreCase(ch.j) || this.a.equalsIgnoreCase(ch.i)) {
                    gh.this.a(this.d.getString("params"), this.c, this.f4796b);
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.a;
                Log.e(gh.this.e, str2);
                gh.this.a(this.f4796b, str2);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4797b;

        public b(String str, String str2) {
            this.a = str;
            this.f4797b = str2;
        }

        public void run() {
            try {
                gh.this.c.evaluateJavascript(this.a, (ValueCallback) null);
            } catch (Throwable th) {
                q9.d().a(th);
                String a2 = gh.this.e;
                Log.e(a2, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f4797b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    private void d() {
        if (this.a != null && this.f4795b != null) {
            a(ch.a, a());
        }
    }

    private boolean h(String str) {
        for (String equalsIgnoreCase : this.f) {
            if (equalsIgnoreCase.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(String str) {
        return str.equalsIgnoreCase(ch.k);
    }

    public String c() {
        return this.d;
    }

    public void e() {
        if (this.a != null && this.f4795b != null) {
            a(ch.f4666b, a());
        }
    }

    public void f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.d);
            a(str, jSONObject);
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void g(String str) {
        this.d = str;
    }

    private String a(String str) {
        return String.format(ch.u, new Object[]{str});
    }

    private void d(String str) {
        pg.a.d(new b(OooOOO0.OooO00o("javascript:try{", str, "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}"), str));
    }

    public void b() {
        this.a = null;
        this.f4795b = null;
    }

    public void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("method");
            if (TextUtils.isEmpty(optString) || !h(optString)) {
                a(jSONObject.optString(ch.v, ch.c), jSONObject);
            } else if (optString.equalsIgnoreCase("handleGetViewVisibility")) {
                a(jSONObject, (String) null, (String) null);
            }
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            String str2 = this.e;
            Log.e(str2, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void e(String str) throws JSONException {
        JSONObject a2 = this.f4795b.a();
        a2.put("adViewId", this.d);
        a(str, a2);
    }

    /* access modifiers changed from: private */
    public boolean b(String str) {
        for (String equalsIgnoreCase : this.g) {
            if (equalsIgnoreCase.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ch.s, this.f4795b.a());
            jSONObject.put(ch.p, jSONObject2);
            jSONObject.put("adViewId", c());
            return jSONObject;
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return new JSONObject();
        }
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f4795b.a());
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            String str = this.e;
            Log.e(str, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jSONObject2;
    }

    public void a(WebView webView) {
        this.c = webView;
    }

    public void a(eh ehVar) {
        this.a = ehVar;
    }

    public void a(String str, int i, boolean z) {
        this.f4795b.a(str, i, z);
        if (i(str)) {
            d();
        }
    }

    public void a(String str, String str2) {
        eh ehVar = this.a;
        if (ehVar != null) {
            ehVar.a(str, str2, this.d);
        }
    }

    public void a(String str, String str2, String str3) throws JSONException {
        if (this.c == null) {
            String OooO0o = C0810OooO0o.OooO0o("No external adUnit attached to ISNAdView while trying to send message: ", str);
            Log.e(this.e, OooO0o);
            this.a.a(str3, OooO0o, this.d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            str = "\"" + str + "\"";
        }
        d(a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.d);
        a(str2, jSONObject);
    }

    public void a(String str, JSONObject jSONObject) {
        eh ehVar = this.a;
        if (ehVar != null) {
            ehVar.a(str, jSONObject);
        }
    }

    public void a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.a == null) {
            th.a(hs.t, (Map<String, Object>) new oh().a(dc.y, "mDelegate is null").a());
        } else {
            pg.a.d(new a(str, str3, str2, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        a(a(jSONObject).toString(), str, str2);
    }
}
