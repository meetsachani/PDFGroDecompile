package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class gr {
    @NotNull
    private final zf a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<Long> f4799b;
    @NotNull
    private final fg c;
    @NotNull
    private final Executor d;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Long> {
        public static final a a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @NotNull
        /* renamed from: a */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public static final class b implements OutcomeReceiver {
        final /* synthetic */ gr a;

        public b(gr grVar) {
            this.a = grVar;
        }

        /* renamed from: a */
        public void onError(@NotNull Exception exc) {
            C8255OooO0o0.OooOOO0(exc, "error");
            this.a.a(exc.getMessage());
        }

        public void onResult(@Nullable Object obj) {
            this.a.c();
        }
    }

    public gr() {
        this((zf) null, (Function0) null, (fg) null, (Executor) null, 15, (C8263OyIbF7L6XB) null);
    }

    private final Uri a(Context context) {
        vf f = this.c.f();
        String connectionType = IronSourceUtils.getConnectionType(context);
        Uri build = new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter(d9.i.l, Build.MODEL).appendQueryParameter("sdkVersion", LevelPlay.getSdkVersion()).appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter(ne.T0, f.p(context)).appendQueryParameter(ne.J0, f.G(context)).appendQueryParameter(ne.L0, f.t(context)).appendQueryParameter("isFirstSession", String.valueOf(b(context))).appendQueryParameter("coppa", b()).appendQueryParameter(ne.h0, String.valueOf(i1.a())).appendQueryParameter("origin", "1").appendQueryParameter("timestamp", String.valueOf(this.f4799b.invoke().longValue())).appendQueryParameter(d9.i.x, f.b(context)).appendQueryParameter("deviceCarrier", f.j(context)).appendQueryParameter(d9.i.t, connectionType).appendQueryParameter(z8.f5374b, String.valueOf(C8337OooOOo0.o00Oo0(connectionType, z8.f5374b, true))).build();
        C8255OooO0o0.OooOO0o(build, "Builder()\n        .schem…arameter\n        .build()");
        return build;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String b() {
        /*
            r3 = this;
            com.ironsource.xk r0 = com.ironsource.xk.b()
            java.util.concurrent.ConcurrentHashMap r0 = r0.c()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            java.lang.String r2 = "is_child_directed"
            java.lang.Object r0 = r0.get(r2)
            java.util.List r0 = (java.util.List) r0
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            if (r0 == 0) goto L_0x001e
            java.lang.Object r0 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r0)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
        L_0x001e:
            if (r1 != 0) goto L_0x0022
            java.lang.String r1 = ""
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.gr.b():java.lang.String");
    }

    /* access modifiers changed from: private */
    public final void c() {
        this.a.a(new zb(ac.REGISTER_TRIGGER_SUCCESS, (JSONObject) null));
    }

    private final void d() {
        this.a.a(new zb(ac.REGISTER_TRIGGER, (JSONObject) null));
    }

    public gr(@NotNull zf zfVar, @NotNull Function0<Long> function0, @NotNull fg fgVar, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(zfVar, "eventManager");
        C8255OooO0o0.OooOOO0(function0, "getTimeFunction");
        C8255OooO0o0.OooOOO0(fgVar, "serviceProvider");
        C8255OooO0o0.OooOOO0(executor, "executor");
        this.a = zfVar;
        this.f4799b = function0;
        this.c = fgVar;
        this.d = executor;
    }

    private final OutcomeReceiver a() {
        return new b(this);
    }

    private final boolean b(Context context) {
        return IronSourceUtils.getFirstSession(context);
    }

    public final void c(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        d();
        try {
            MeasurementManager a2 = i1.a(context);
            if (a2 == null) {
                a("could not obtain measurement manager");
            } else {
                a2.registerTrigger(a(context), this.d, a());
            }
        } catch (Exception e) {
            a(e.getMessage());
            q9.d().a((Throwable) e);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ gr(com.ironsource.zf r1, kotlin.jvm.functions.Function0 r2, com.ironsource.fg r3, java.util.concurrent.Executor r4, int r5, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r6) {
        /*
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L_0x000e
            com.ironsource.on$b r1 = com.ironsource.on.s
            com.ironsource.fg r1 = r1.d()
            com.ironsource.u3 r1 = r1.z()
        L_0x000e:
            r6 = r5 & 2
            if (r6 == 0) goto L_0x0014
            com.ironsource.gr$a r2 = com.ironsource.gr.a.a
        L_0x0014:
            r6 = r5 & 4
            if (r6 == 0) goto L_0x001e
            com.ironsource.on$b r3 = com.ironsource.on.s
            com.ironsource.fg r3 = r3.d()
        L_0x001e:
            r5 = r5 & 8
            if (r5 == 0) goto L_0x002b
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r5 = "newSingleThreadExecutor()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
        L_0x002b:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.gr.<init>(com.ironsource.zf, kotlin.jvm.functions.Function0, com.ironsource.fg, java.util.concurrent.Executor, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public final void a(String str) {
        this.a.a(new zb(ac.REGISTER_TRIGGER_FAIL, new JSONObject().put("reason", str)));
    }
}
