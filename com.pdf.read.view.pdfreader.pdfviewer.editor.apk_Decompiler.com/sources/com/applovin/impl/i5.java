package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.a0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.ironsource.ko;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class i5 extends w4 {
    /* access modifiers changed from: private */
    public final b g;

    public interface b {
        void a(a0.b bVar);

        void a(String str);
    }

    public i5(k kVar, b bVar) {
        super("TaskFetchDeveloperUri", kVar);
        this.g = bVar;
    }

    public void run() {
        String valueOf = String.valueOf(this.a.B().D().get("package_name"));
        if (o.a()) {
            this.c.a(this.f3570b, "Looking up developer URI for package name: ".concat(valueOf));
        }
        this.a.q0().a((w4) new a(com.applovin.impl.sdk.network.a.a(this.a).c(ko.a).b("https://play.google.com/store/apps/details?id=".concat(valueOf)).a((Object) "").a(false).a(), this.a));
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
        }

        public void a(String str, String str2, int i) {
            if (TextUtils.isEmpty(str2)) {
                if (o.a()) {
                    this.c.b(this.f3570b, "No developer URI found - response from the Play Store is empty");
                }
                i5.this.g.a(a0.b.APP_DETAILS_NOT_FOUND);
                return;
            }
            Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").*?(?=\">)").matcher(str2);
            if (!matcher.find()) {
                if (o.a()) {
                    this.c.b(this.f3570b, "No developer URI found - unable to find the developer_url meta tag from the Play Store listing");
                }
                i5.this.g.a(a0.b.INVALID_DEVELOPER_URI);
                return;
            }
            String group = matcher.group();
            if (!URLUtil.isValidUrl(group)) {
                if (o.a()) {
                    o oVar = this.c;
                    String str3 = this.f3570b;
                    oVar.b(str3, "Developer URI (" + group + ") is not valid");
                }
                i5.this.g.a(a0.b.INVALID_DEVELOPER_URI);
                return;
            }
            if (o.a()) {
                C3038OoooO.OooOOO0("Found developer URI: ", group, this.c, this.f3570b);
            }
            i5.this.g.a(group);
        }

        public void a(String str, int i, String str2, String str3) {
            if (o.a()) {
                o oVar = this.c;
                String str4 = this.f3570b;
                oVar.b(str4, "Unable to fetch app details due to: " + str2 + ", and received error code: " + i);
            }
            i5.this.g.a(a0.b.APP_DETAILS_NOT_FOUND);
        }
    }
}
