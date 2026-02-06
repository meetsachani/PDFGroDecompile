package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class e5 extends w4 {
    /* access modifiers changed from: private */
    public final e g;
    /* access modifiers changed from: private */
    public final AppLovinPostbackListener h;
    private final r5.b i;

    public class a implements AppLovinPostbackListener {
        public a() {
        }

        public void onPostbackFailure(String str, int i) {
            e5.this.e();
        }

        public void onPostbackSuccess(String str) {
            if (e5.this.h != null) {
                e5.this.h.onPostbackSuccess(e5.this.g.f());
            }
        }
    }

    public e5(e eVar, r5.b bVar, k kVar, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", kVar);
        if (eVar != null) {
            this.g = eVar;
            this.h = appLovinPostbackListener;
            this.i = bVar;
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }

    /* access modifiers changed from: private */
    public void e() {
        b bVar = new b(this.g, b());
        bVar.a(this.i);
        b().q0().a((w4) bVar);
    }

    public void run() {
        if (!StringUtils.isValidString(this.g.f())) {
            if (o.a()) {
                this.c.d(this.f3570b, "Requested URL is not valid; nothing to do...");
            }
            AppLovinPostbackListener appLovinPostbackListener = this.h;
            if (appLovinPostbackListener != null) {
                appLovinPostbackListener.onPostbackFailure(this.g.f(), AppLovinErrorCodes.INVALID_URL);
            }
        } else if (this.g.u()) {
            b().x0().a(this.g, (AppLovinPostbackListener) new a());
        } else {
            e();
        }
    }

    public class b extends z5 {
        final String m;

        public b(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
            this.m = e5.this.g.f();
        }

        public void a(String str, Object obj, int i) {
            if (obj instanceof String) {
                for (String str2 : this.a.c(l4.m0)) {
                    if (str2.startsWith(str2)) {
                        String str3 = (String) obj;
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                JSONObject jSONObject = new JSONObject(str3);
                                n0.c(jSONObject, this.a);
                                n0.b(jSONObject, this.a);
                                n0.a(jSONObject, this.a);
                                break;
                            } catch (JSONException unused) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (e5.this.h != null) {
                e5.this.h.onPostbackSuccess(this.m);
            }
            if (e5.this.g.t()) {
                this.a.u().a(e5.this.g.s(), this.m, i, obj, (String) null, true);
            }
        }

        public void a(String str, int i, String str2, Object obj) {
            if (o.a()) {
                o oVar = this.c;
                String str3 = this.f3570b;
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Failed to dispatch postback. Error code: ", " URL: ");
                OooOO0.append(this.m);
                oVar.b(str3, OooOO0.toString());
            }
            if (e5.this.h != null) {
                e5.this.h.onPostbackFailure(this.m, i);
            }
            if (e5.this.g.t()) {
                this.a.u().a(e5.this.g.s(), this.m, i, obj, str2, false);
            }
        }
    }
}
