package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.widget.RelativeLayout;
import com.ironsource.dv;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class tv implements dv.c, dv.d, dv.b {
    @NotNull
    private final WeakReference<TestSuiteActivity> a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f5264b;
    @Nullable
    private RelativeLayout c;
    @Nullable
    private IronSourceBannerLayout d;

    public tv(@NotNull TestSuiteActivity testSuiteActivity, @NotNull Handler handler) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "activity");
        C8255OooO0o0.OooOOO0(handler, "handler");
        this.a = new WeakReference<>(testSuiteActivity);
        this.f5264b = handler;
    }

    private final RelativeLayout a(TestSuiteActivity testSuiteActivity) {
        RelativeLayout relativeLayout = new RelativeLayout(testSuiteActivity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    private final TestSuiteActivity f() {
        return this.a.get();
    }

    public void b() {
        IronSourceBannerLayout ironSourceBannerLayout = this.d;
        if (ironSourceBannerLayout != null) {
            qv.a.a(ironSourceBannerLayout);
        }
        this.f5264b.post(new C6573cWbN6pumKk(this, 29));
        this.d = null;
    }

    public void c() {
        qv.a.a((Activity) this.a.get());
    }

    public void d() {
        qv.a.b((Activity) this.a.get());
    }

    public boolean e() {
        return qv.a.e();
    }

    public void a(double d2) {
        TestSuiteActivity f;
        if (this.c == null && (f = f()) != null) {
            IronSourceBannerLayout ironSourceBannerLayout = this.d;
            if (ironSourceBannerLayout != null) {
                ironSourceBannerLayout.setLayoutParams(vv.a.a((Context) f));
            }
            this.c = a(f);
            this.f5264b.post(new C6585OooO0o0(18, this, f));
        }
    }

    public void b(@NotNull jv jvVar) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        qv qvVar = qv.a;
        qvVar.a(IronSource.AD_UNIT.REWARDED_VIDEO, jvVar);
        qvVar.h();
    }

    public void a(@NotNull jv jvVar) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        qv qvVar = qv.a;
        qvVar.a(IronSource.AD_UNIT.INTERSTITIAL, jvVar);
        qvVar.g();
    }

    public void a(@NotNull jv jvVar, @NotNull String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        C8255OooO0o0.OooOOO0(str, "description");
        b();
        qv qvVar = qv.a;
        qvVar.a(IronSource.AD_UNIT.BANNER, jvVar);
        TestSuiteActivity f = f();
        if (f != null) {
            IronSourceBannerLayout a2 = qvVar.a((Activity) f, qvVar.a(str, i, i2));
            this.d = a2;
            qvVar.b(a2);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(tv tvVar) {
        RelativeLayout container;
        C8255OooO0o0.OooOOO0(tvVar, "this$0");
        RelativeLayout relativeLayout = tvVar.c;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        TestSuiteActivity f = tvVar.f();
        if (!(f == null || (container = f.getContainer()) == null)) {
            container.removeView(tvVar.c);
        }
        tvVar.c = null;
    }

    /* access modifiers changed from: private */
    public static final void a(tv tvVar, TestSuiteActivity testSuiteActivity) {
        C8255OooO0o0.OooOOO0(tvVar, "this$0");
        RelativeLayout relativeLayout = tvVar.c;
        if (relativeLayout != null) {
            relativeLayout.addView(tvVar.d);
        }
        testSuiteActivity.getContainer().addView(tvVar.c);
    }

    public boolean a() {
        return qv.a.f();
    }
}
