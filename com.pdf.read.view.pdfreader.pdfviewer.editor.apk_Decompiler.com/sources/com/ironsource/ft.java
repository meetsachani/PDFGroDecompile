package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ft {
    @NotNull
    private final hk a = new hk();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final fj f4782b = new fj(IronSourceThreadManager.INSTANCE.getInitHandler());
    @NotNull
    private final vf c = on.s.d().f();

    public static final class a extends ks {
        final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    @Nullable
    public final qt a(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "appKey");
        return p.j().a(context, str);
    }

    @NotNull
    public final vf b() {
        return this.c;
    }

    @NotNull
    public final hk c() {
        return this.a;
    }

    @Nullable
    public final IronSourceSegment d() {
        return p.j().q();
    }

    public final void e(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new a(runnable), 0, 2, (Object) null);
    }

    public final void f() {
        p.j().S();
    }

    public final void g() {
        on.s.d().z().a(new zb(ac.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.getMediationAdditionalData(false)));
    }

    @NotNull
    public final String a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        String advertiserId = p.j().getAdvertiserId(context);
        C8255OooO0o0.OooOO0o(advertiserId, "getInstance().getAdvertiserId(context)");
        return advertiserId;
    }

    @NotNull
    public final String b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        String M = this.c.M(context);
        C8255OooO0o0.OooOO0o(M, "deviceInfoService.getOrG…UniqueIdentifier(context)");
        return M;
    }

    public final void c(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.f4782b.b(runnable);
    }

    public final void d(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0, 2, (Object) null);
    }

    public final boolean e() {
        return IronSourceUtils.isEncryptedResponse();
    }

    public final void a() {
        er.c().a();
    }

    public final void b(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        this.f4782b.a(ksVar);
    }

    public final boolean c(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return IronSourceUtils.isNetworkConnected(context);
    }

    public final void a(long j, @NotNull qt.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "responseOrigin");
        p.j().a(j, aVar);
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0, 2, (Object) null);
    }

    public final void a(@NotNull c4 c4Var) {
        C8255OooO0o0.OooOOO0(c4Var, "reporterSettings");
        q9.d().a(c4Var.b(), c4Var.d(), c4Var.c(), c4Var.e(), IronSourceUtils.getSessionId(), c4Var.a(), c4Var.g());
    }

    public final void a(@NotNull dt dtVar) {
        C8255OooO0o0.OooOOO0(dtVar, "initStatus");
        et.a.a(dtVar);
    }

    public static /* synthetic */ void a(ft ftVar, ks ksVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ftVar.a(ksVar, j);
    }

    public static /* synthetic */ void a(ft ftVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ftVar.a(runnable, j);
    }

    public final void a(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        a(this, ksVar, 0, 2, (Object) null);
    }

    public final void a(@NotNull ks ksVar, long j) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        this.f4782b.a(ksVar, j);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        this.f4782b.a(runnable);
    }

    public final void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, j);
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        if (!TextUtils.isEmpty(str2)) {
            ke.a().a(str, str2);
        }
    }
}
