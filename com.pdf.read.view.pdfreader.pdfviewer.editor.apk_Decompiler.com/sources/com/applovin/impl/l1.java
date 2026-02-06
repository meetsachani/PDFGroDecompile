package com.applovin.impl;

import com.applovin.impl.sdk.ad.b;

public class l1 {
    private final long a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3347b;
    private String c;
    private String d;

    public l1(Object obj, long j) {
        this.f3347b = obj;
        this.a = j;
        if (obj instanceof b) {
            b bVar = (b) obj;
            this.c = bVar.getAdZone().d() != null ? bVar.getAdZone().d().getLabel() : null;
            this.d = "AppLovin";
        } else if (obj instanceof q2) {
            q2 q2Var = (q2) obj;
            this.c = q2Var.getFormat().getLabel();
            this.d = q2Var.getNetworkName();
        }
    }

    public Object a() {
        return this.f3347b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String str = this.c;
        return str != null ? str : "Unknown";
    }

    public String d() {
        String str = this.d;
        return str != null ? str : "Unknown";
    }
}
