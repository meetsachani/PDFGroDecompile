package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.util.List;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public class y4 extends w4 {
    private final List g;
    private final Activity h;

    public y4(List list, Activity activity, k kVar) {
        super("TaskAutoInitAdapters", kVar, true);
        this.g = list;
        this.h = activity;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(a3 a3Var) {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Auto-initing adapter: " + a3Var);
        }
        this.a.S().a(a3Var, this.h);
    }

    public void run() {
        if (this.g.size() > 0) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                StringBuilder sb = new StringBuilder("Auto-initing ");
                sb.append(this.g.size());
                sb.append(" adapters");
                sb.append(this.a.s0().c() ? " in test mode" : "");
                sb.append("...");
                oVar.a(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.a.V())) {
                this.a.P0();
            } else if (!this.a.G0()) {
                o.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.a.V());
            }
            if (this.h == null) {
                o.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (a3 a3Var : this.g) {
                if (a3Var.s()) {
                    this.a.q0().a((Runnable) new C3406SJowARcXwM(18, this, a3Var), r5.b.MEDIATION);
                } else {
                    this.a.O();
                    if (o.a()) {
                        o O = this.a.O();
                        String str2 = this.f3570b;
                        O.a(str2, "Skipping eager auto-init for adapter " + a3Var);
                    }
                }
            }
        }
    }
}
