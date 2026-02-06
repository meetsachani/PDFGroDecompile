package com.applovin.impl;

import com.applovin.impl.sdk.k;
import org.json.JSONObject;

public class j0 extends w4 {
    /* access modifiers changed from: private */
    public final String g;
    /* access modifiers changed from: private */
    public final com.applovin.impl.sdk.network.a h;

    public j0(String str, com.applovin.impl.sdk.network.a aVar, k kVar) {
        super("CommunicatorRequestTask", kVar, str);
        this.g = str;
        this.h = aVar;
    }

    public void run() {
        this.a.q0().a((w4) new a(this.h, this.a, d()));
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        public void a(String str, JSONObject jSONObject, int i) {
            this.a.u().a(j0.this.g, j0.this.h.f(), i, jSONObject, (String) null, true);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            this.a.u().a(j0.this.g, j0.this.h.f(), i, jSONObject, str2, false);
        }
    }
}
