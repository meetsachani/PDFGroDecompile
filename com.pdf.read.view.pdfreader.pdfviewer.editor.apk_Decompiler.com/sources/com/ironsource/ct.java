package com.ironsource;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.o0oo0OoO.C6576BsUTWEAMAI;
import oOOO0O0O.o0oo0OoO.C6578HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6611Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ct implements gp {
    @NotNull
    public static final ct a = new ct();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final ft f4679b = new ft();

    public static final class a implements ts {
        final /* synthetic */ ts a;

        public a(ts tsVar) {
            this.a = tsVar;
        }

        public void a(@NotNull ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
            ct.f4679b.a((Runnable) new C6578HISPj7KHQ7(nsVar, this.a));
        }

        /* access modifiers changed from: private */
        public static final void a(ns nsVar, ts tsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "$sdkConfig");
            C8255OooO0o0.OooOOO0(tsVar, "$listener");
            ct.a.a(nsVar, tsVar);
        }

        public void a(@NotNull ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "error");
            ct.f4679b.d(new C6611Wja3o2vx62(this.a, psVar, 1));
        }

        /* access modifiers changed from: private */
        public static final void a(ts tsVar, ps psVar) {
            C8255OooO0o0.OooOOO0(tsVar, "$listener");
            C8255OooO0o0.OooOOO0(psVar, "$error");
            tsVar.a(psVar);
        }
    }

    private ct() {
    }

    /* access modifiers changed from: private */
    public static final void b(Context context, vs vsVar, ts tsVar) {
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(vsVar, "$initRequest");
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        new hk().a(us.LEVEL_PLAY_INIT);
        a.a(context, vsVar, tsVar, false);
    }

    /* access modifiers changed from: private */
    public static final void d(Context context, vs vsVar, ts tsVar) {
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(vsVar, "$initRequest");
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        p j = p.j();
        String d = vsVar.d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) vsVar.e().toArray(new IronSource.AD_UNIT[0]);
        List<IronSource.AD_UNIT> a2 = j.a(context, d, false, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        C8255OooO0o0.OooOO0o(a2, "validAdUnitsList");
        vsVar.a(a2);
        new hk().a(us.EXTERNAL_MEDIATION_INIT);
        a.a(context, vsVar, tsVar, true);
    }

    public final void c(@NotNull Context context, @NotNull vs vsVar, @NotNull ts tsVar) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vsVar, "initRequest");
        C8255OooO0o0.OooOOO0(tsVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f4679b.c((Runnable) new C6576BsUTWEAMAI(context, vsVar, tsVar, 0));
    }

    public void onInitFailed(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        f4679b.a((Runnable) new C6573cWbN6pumKk(ironSourceError, 21));
    }

    /* access modifiers changed from: private */
    public static final void b(qt qtVar) {
        C8255OooO0o0.OooOOO0(qtVar, "$serverResponse");
        bt.a.a(new ws(qtVar));
    }

    public final void a(@NotNull Context context, @NotNull vs vsVar, @NotNull ts tsVar) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vsVar, "initRequest");
        C8255OooO0o0.OooOOO0(tsVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f4679b.c((Runnable) new C6576BsUTWEAMAI(context, vsVar, tsVar, 1));
    }

    private final void a(Context context, vs vsVar, ts tsVar, boolean z) {
        String f = vsVar.f();
        if (f == null || f.length() <= 0) {
            vsVar = new vs(vsVar.d(), p.j().l(), OooOO0.o0000ooO(vsVar.e()));
        } else {
            p.j().p(vsVar.f());
        }
        p j = p.j();
        String d = vsVar.d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) vsVar.e().toArray(new IronSource.AD_UNIT[0]);
        IronSourceError a2 = j.a(context, d, z, (InitializationListener) null, this, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        if (a2 == null || a2.getErrorCode() == 2020) {
            bt.a.a(context, vsVar, (ts) new a(tsVar));
            return;
        }
        if (a2.getErrorCode() == 2040) {
            qt e = p.j().e();
            if (e != null) {
                a(new ns(new ws(e)), tsVar);
                return;
            }
        } else if (a2.getErrorCode() == 2030) {
            bt.a.e();
            return;
        }
        f4679b.d(new C6530OooOO0o(25, (Object) tsVar, (Object) a2));
    }

    /* access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        bt.a.b(new ps(ironSourceError));
    }

    /* access modifiers changed from: private */
    public final void a(ns nsVar, ts tsVar) {
        if (!p.j().a(false, nsVar.d())) {
            f4679b.d(new C6573cWbN6pumKk(tsVar, 23));
        } else {
            f4679b.d(new C6578HISPj7KHQ7(tsVar, nsVar, 1));
        }
    }

    public void a(@NotNull qt qtVar) {
        C8255OooO0o0.OooOOO0(qtVar, "serverResponse");
        f4679b.a((Runnable) new C6573cWbN6pumKk(qtVar, 22));
    }

    /* access modifiers changed from: private */
    public static final void a(ts tsVar) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        tsVar.a(new ps(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "An unknown error has occurred"));
    }

    /* access modifiers changed from: private */
    public static final void a(ts tsVar, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        C8255OooO0o0.OooOO0o(ironSourceError, "error");
        tsVar.a(new ps(ironSourceError));
    }

    /* access modifiers changed from: private */
    public static final void a(ts tsVar, ns nsVar) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        C8255OooO0o0.OooOOO0(nsVar, "$sdkInitResponse");
        tsVar.a(nsVar);
    }
}
