package com.mbridge.msdk.video.signal.impl;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import com.ironsource.d9;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import org.json.JSONObject;

public class i extends b {
    private WebView a;

    /* renamed from: b  reason: collision with root package name */
    private int f6233b = 0;

    public i(WebView webView) {
        this.a = webView;
    }

    public void a(Configuration configuration) {
        super.a(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put(d9.h.n, d9.h.C);
            } else {
                jSONObject.put(d9.h.n, d9.h.D);
            }
            f.a().a(this.a, d9.h.n, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        super.b();
        f.a().a(this.a, "onSystemDestory", "");
    }

    public void d() {
        super.d();
        this.f6233b = 0;
        f.a().a(this.a, "onSystemResume", "");
    }

    public void e() {
        super.e();
        f.a().a(this.a, "onSystemBackPressed", "");
    }

    public void g() {
        super.g();
        this.f6233b = 1;
        f.a().a(this.a, "onSystemPause", "");
    }

    public void a(int i) {
        super.a(i);
        this.f6233b = i;
    }

    public int a() {
        return this.f6233b;
    }
}
