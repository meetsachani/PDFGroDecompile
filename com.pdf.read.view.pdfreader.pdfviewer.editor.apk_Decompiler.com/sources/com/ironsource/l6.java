package com.ironsource;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.c2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.n1;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class l6 extends n1 {
    /* access modifiers changed from: private */
    @NotNull
    public final WeakReference<o6> k;
    @NotNull
    private final a l = new a();
    @NotNull
    private final m6 m;

    public final class a extends n1.a implements z5 {
        public a() {
            super();
        }

        public void a(@NotNull x5 x5Var) {
            C8255OooO0o0.OooOOO0(x5Var, m5.p);
            IronLog.INTERNAL.verbose(l6.this.a(x5Var.p()));
            o6 o6Var = (o6) l6.this.k.get();
            if (o6Var != null) {
                o6Var.j();
            }
        }

        public void b(@NotNull x5 x5Var) {
            C8255OooO0o0.OooOOO0(x5Var, m5.p);
            IronLog.INTERNAL.verbose(l6.this.a(x5Var.p()));
            o6 o6Var = (o6) l6.this.k.get();
            if (o6Var != null) {
                o6Var.m();
            }
        }

        public void c(@NotNull x5 x5Var) {
            C8255OooO0o0.OooOOO0(x5Var, m5.p);
            IronLog.INTERNAL.verbose(l6.this.a(x5Var.p()));
            o6 o6Var = (o6) l6.this.k.get();
            if (o6Var != null) {
                o6Var.k();
            }
        }

        public void b(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            super.b(zVar);
            w1 i = l6.this.i();
            if (i != null) {
                i.b();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l6(@NotNull m1 m1Var, @NotNull m6 m6Var, @NotNull o6 o6Var) {
        super(m1Var, m6Var, o6Var, (te) null, 8, (C8263OyIbF7L6XB) null);
        int i;
        String str;
        C8255OooO0o0.OooOOO0(m1Var, EventKeys.tools);
        C8255OooO0o0.OooOOO0(m6Var, "adUnitData");
        C8255OooO0o0.OooOOO0(o6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.k = new WeakReference<>(o6Var);
        this.m = m6Var;
        Placement g = g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + g);
        if (g == null || TextUtils.isEmpty(g.getPlacementName())) {
            str = String.format("can't load banner - %s", Arrays.copyOf(new Object[]{g == null ? "placement is null" : "placement name is empty"}, 1));
            i = y1.b(m6Var.b().a());
        } else {
            str = null;
            i = 510;
        }
        if (str != null) {
            IronLog.API.error(a(str));
            a(i, str);
        }
    }

    private final ISBannerSize m() {
        return f().a(this.m.b().h());
    }

    @NotNull
    public c0 a() {
        return new C4762BsUTWEAMAI(this, 15);
    }

    @NotNull
    public p1 b() {
        return new s6(this.m.b(), a(m()));
    }

    private final ISBannerSize a(ISBannerSize iSBannerSize) {
        if (iSBannerSize.isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? l.a() : ISBannerSize.BANNER;
        }
        return iSBannerSize;
    }

    /* access modifiers changed from: private */
    public static final z a(l6 l6Var, a0 a0Var, g0 g0Var) {
        C8255OooO0o0.OooOOO0(l6Var, "this$0");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        return new x5(new u2(l6Var.f(), c2.b.PROVIDER), a0Var, g0Var, l6Var.l);
    }

    public final void a(@Nullable xw xwVar, @NotNull w1 w1Var) {
        C8255OooO0o0.OooOOO0(w1Var, "displayListener");
        if (xwVar != null) {
            a((i0) new b6(xwVar), w1Var);
        }
    }
}
