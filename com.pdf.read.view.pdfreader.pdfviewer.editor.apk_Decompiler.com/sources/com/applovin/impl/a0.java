package com.applovin.impl;

import com.applovin.impl.g5;
import com.applovin.impl.i5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class a0 implements i5.b, g5.b {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3255b;
    private y c;
    private String d;

    public interface a {
        void a(b bVar, String str);

        void a(y yVar, String str);
    }

    public enum b {
        APP_DETAILS_NOT_FOUND,
        INVALID_DEVELOPER_URI,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public a0(k kVar, a aVar) {
        this.a = kVar;
        this.f3255b = aVar;
    }

    public void a() {
        y yVar = this.c;
        if (yVar != null) {
            this.f3255b.a(yVar, this.d);
            return;
        }
        this.a.q0().a((w4) new i5(this.a, this));
    }

    public void a(String str) {
        this.a.q0().a((w4) new g5(this.a, str, this));
    }

    public void a(b bVar) {
        this.f3255b.a(bVar, (String) null);
    }

    public void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (String split : str.split("\n")) {
            String trim = split.split("#", 2)[0].trim();
            if (StringUtils.isValidString(trim)) {
                z zVar = new z(trim, i);
                if (zVar.h()) {
                    String b2 = zVar.b();
                    List arrayList2 = hashMap.containsKey(b2) ? (List) hashMap.get(b2) : new ArrayList();
                    if (arrayList2 != null) {
                        arrayList2.add(zVar);
                        hashMap.put(b2, arrayList2);
                    }
                } else {
                    arrayList.add(zVar);
                }
            }
            i++;
        }
        this.c = new y(hashMap, arrayList);
        this.d = str2;
        this.a.O();
        if (o.a()) {
            this.a.O().a("AppAdsTxtService", "app-ads.txt fetched: " + this.c);
        }
        this.f3255b.a(this.c, str2);
    }

    public void a(b bVar, String str) {
        this.f3255b.a(bVar, str);
    }
}
