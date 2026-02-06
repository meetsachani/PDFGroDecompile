package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.m0;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.ko;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class z5 extends w4 implements m0.e {
    /* access modifiers changed from: private */
    public final com.applovin.impl.sdk.network.a g;
    private final m0.e h;
    /* access modifiers changed from: private */
    public r5.b i;
    /* access modifiers changed from: private */
    public l4 j;
    /* access modifiers changed from: private */
    public l4 k;
    protected m0.b l;

    public z5(com.applovin.impl.sdk.network.a aVar, k kVar) {
        this(aVar, kVar, false);
    }

    public abstract void a(String str, int i2, String str2, Object obj);

    public abstract void a(String str, Object obj, int i2);

    public void run() {
        m0 x = b().x();
        if (!b().E0() && !b().B0()) {
            o.h("AppLovinSdk", "AppLovin SDK is disabled");
            a(this.g.f(), -22, (String) null, (Object) null);
        } else if (!StringUtils.isValidString(this.g.f()) || this.g.f().length() < 4) {
            if (o.a()) {
                this.c.b(this.f3570b, "Task has an invalid or null request endpoint.");
            }
            a(this.g.f(), AppLovinErrorCodes.INVALID_URL, (String) null, (Object) null);
        } else {
            if (TextUtils.isEmpty(this.g.h())) {
                this.g.b(this.g.b() != null ? ko.f4878b : ko.a);
            }
            x.a(this.g, this.l, this.h);
        }
    }

    public class a implements m0.e {
        final /* synthetic */ k a;

        public a(k kVar) {
            this.a = kVar;
        }

        public void a(String str, Object obj, int i) {
            z5.this.g.a(0);
            z5.this.a(str, obj, i);
        }

        public void a(String str, int i, String str2, Object obj) {
            long j;
            boolean z = false;
            boolean z2 = i < 200 || i >= 500;
            boolean z3 = i == 429;
            boolean z4 = i != -1009 || z5.this.g.q();
            boolean z5 = (i == -900 || i == -1000) ? false : true;
            if (!z4 || !z5 || (!z2 && !z3 && !z5.this.g.p())) {
                z5 z5Var = z5.this;
                z5Var.a(z5Var.g.f(), i, str2, obj);
                return;
            }
            String a2 = z5.this.g.a();
            if (z5.this.g.j() > 0) {
                o oVar = z5.this.c;
                if (o.a()) {
                    z5 z5Var2 = z5.this;
                    o oVar2 = z5Var2.c;
                    String str3 = z5Var2.f3570b;
                    StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Unable to send request due to server failure (code ", "). ");
                    OooOO0.append(z5.this.g.j());
                    OooOO0.append(" attempts left, retrying in ");
                    OooOO0.append(TimeUnit.MILLISECONDS.toSeconds((long) z5.this.g.k()));
                    OooOO0.append(" seconds...");
                    oVar2.k(str3, OooOO0.toString());
                }
                int j2 = z5.this.g.j() - 1;
                z5.this.g.a(j2);
                if (j2 == 0) {
                    z5 z5Var3 = z5.this;
                    z5Var3.a(z5Var3.j);
                    if (StringUtils.isValidString(a2) && a2.length() >= 4) {
                        o oVar3 = z5.this.c;
                        if (o.a()) {
                            z5 z5Var4 = z5.this;
                            z5Var4.c.d(z5Var4.f3570b, "Switching to backup endpoint ".concat(a2));
                        }
                        z5.this.g.a(a2);
                        z = true;
                    }
                }
                if (((Boolean) this.a.a(l4.Y2)).booleanValue() && z) {
                    j = 0;
                } else if (z5.this.g.n()) {
                    j = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, (double) z5.this.g.c()));
                } else {
                    j = (long) z5.this.g.k();
                }
                r5 q0 = this.a.q0();
                z5 z5Var5 = z5.this;
                q0.a((w4) z5Var5, z5Var5.i, j);
                return;
            }
            if (a2 == null || !a2.equals(z5.this.g.f())) {
                z5 z5Var6 = z5.this;
                z5Var6.a(z5Var6.j);
            } else {
                z5 z5Var7 = z5.this;
                z5Var7.a(z5Var7.k);
            }
            z5 z5Var8 = z5.this;
            z5Var8.a(z5Var8.g.f(), i, str2, obj);
        }
    }

    public z5(com.applovin.impl.sdk.network.a aVar, k kVar, boolean z) {
        super("TaskRepeatRequest", kVar, z);
        this.i = r5.b.OTHER;
        if (aVar != null) {
            a(aVar.f());
            this.g = aVar;
            this.l = new m0.b();
            this.h = new a(kVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }

    public void b(l4 l4Var) {
        this.k = l4Var;
    }

    public void c(l4 l4Var) {
        this.j = l4Var;
    }

    public void a(r5.b bVar) {
        this.i = bVar;
    }

    /* access modifiers changed from: private */
    public void a(l4 l4Var) {
        if (l4Var != null) {
            b().o0().a(l4Var, l4Var.a());
        }
    }
}
