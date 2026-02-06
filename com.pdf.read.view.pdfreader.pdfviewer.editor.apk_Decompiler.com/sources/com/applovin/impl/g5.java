package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.a0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.ko;
import java.util.ArrayList;
import java.util.Arrays;

public class g5 extends w4 {
    /* access modifiers changed from: private */
    public final b g;
    private final String h;
    /* access modifiers changed from: private */
    public String i;

    public interface b {
        void a(a0.b bVar, String str);

        void a(String str, String str2);
    }

    public g5(k kVar, String str, b bVar) {
        super("TaskFetchAppAdsContent", kVar);
        this.h = str;
        this.g = bVar;
    }

    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.h).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || "m".equals(str)) {
                arrayList.remove(0);
            }
        }
        String join = TextUtils.join(".", arrayList);
        Uri build = new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority(join).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.a a2 = com.applovin.impl.sdk.network.a.a(this.a).c(ko.a).b(build.toString()).a(new Uri.Builder().scheme("http").authority(join).appendPath("app-ads.txt").build().toString()).a((Object) "").a(false).a();
        this.i = build.toString();
        if (o.a()) {
            o oVar = this.c;
            String str2 = this.f3570b;
            oVar.a(str2, "Looking up app-ads.txt at " + this.i);
        }
        this.a.q0().a((w4) new a(a2, this.a));
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
        }

        public void a(String str, String str2, int i) {
            if (TextUtils.isEmpty(str2)) {
                if (o.a()) {
                    this.c.b(this.f3570b, "No app-ads.txt found");
                }
                g5.this.g.a(a0.b.APPADSTXT_NOT_FOUND, g5.this.i);
                return;
            }
            if (o.a()) {
                this.c.a(this.f3570b, "Found app-ads.txt");
            }
            g5.this.g.a(str2, g5.this.i);
        }

        public void a(String str, int i, String str2, String str3) {
            if (o.a()) {
                o oVar = this.c;
                String str4 = this.f3570b;
                oVar.b(str4, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i);
            }
            g5.this.g.a(a0.b.APPADSTXT_NOT_FOUND, g5.this.i);
        }
    }
}
