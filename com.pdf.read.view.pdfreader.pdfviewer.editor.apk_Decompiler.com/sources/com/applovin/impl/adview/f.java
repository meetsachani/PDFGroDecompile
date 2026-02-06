package com.applovin.impl.adview;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.adview.e;
import com.applovin.impl.i1;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import oOOO0O0O.o00oO0o.C3038OoooO;

class f extends Dialog implements i1 {
    private final Activity a;

    /* renamed from: b  reason: collision with root package name */
    private final k f3272b;
    private final o c;
    private final b d;
    private final com.applovin.impl.sdk.ad.a e;
    private RelativeLayout f;
    /* access modifiers changed from: private */
    public e g;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        public void onAnimationEnd(Animation animation) {
            f.this.g.setClickable(true);
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    public f(com.applovin.impl.sdk.ad.a aVar, b bVar, Activity activity, k kVar) {
        super(activity, 16973840);
        if (aVar == null) {
            throw new IllegalArgumentException("No ad specified");
        } else if (bVar == null) {
            throw new IllegalArgumentException("No main view specified");
        } else if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        } else if (activity != null) {
            this.f3272b = kVar;
            this.c = kVar.O();
            this.a = activity;
            this.d = bVar;
            this.e = aVar;
            requestWindowFeature(1);
            setCancelable(false);
        } else {
            throw new IllegalArgumentException("No activity specified");
        }
    }

    private void d() {
        this.d.setLayoutParams(C3038OoooO.BsUTWEAMAI(-1, -1, 13));
        RelativeLayout relativeLayout = new RelativeLayout(this.a);
        this.f = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f.setBackgroundColor(-1157627904);
        this.f.addView(this.d);
        if (!this.e.t1()) {
            a(this.e.n1());
            g();
        }
        setContentView(this.f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f.removeView(this.d);
        super.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        try {
            if (this.g == null) {
                a();
            }
            this.g.setVisibility(0);
            this.g.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300);
            alphaAnimation.setAnimationListener(new a());
            this.g.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a("ExpandedAdDialog", "Unable to fade in close button", th);
            }
            a();
        }
    }

    private void g() {
        this.a.runOnUiThread(new Wja3o2vx62(this, 1));
    }

    public b c() {
        return this.d;
    }

    public void dismiss(String str) {
        this.a.runOnUiThread(new Wja3o2vx62(this, 0));
    }

    public void onBackPressed() {
        this.d.a("javascript:al_onBackPressed();");
        dismiss("expanded_ad_dialog_back_button");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d();
    }

    public void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.a.getWindow().getAttributes().flags, this.a.getWindow().getAttributes().flags);
                window.addFlags(16777216);
            } else if (o.a()) {
                this.c.b("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a("ExpandedAdDialog", "Setting window flags failed.", th);
            }
        }
    }

    private void a() {
        this.d.a("javascript:al_onCloseTapped();");
        dismiss("expanded_ad_dialog_close_button");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.g.isClickable()) {
            this.g.performClick();
        }
    }

    private void a(e.a aVar) {
        if (this.g == null) {
            e a2 = e.a(aVar, this.a);
            this.g = a2;
            a2.setVisibility(8);
            this.g.setOnClickListener(new HISPj7KHQ7(this, 0));
            this.g.setClickable(false);
            int a3 = a(((Integer) this.f3272b.a(l4.x1)).intValue());
            RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(a3, a3, 10);
            k kVar = this.f3272b;
            l4 l4Var = l4.A1;
            int i = 11;
            BsUTWEAMAI.addRule(((Boolean) kVar.a(l4Var)).booleanValue() ? 9 : 11);
            this.g.a(a3);
            int a4 = a(((Integer) this.f3272b.a(l4.z1)).intValue());
            int a5 = a(((Integer) this.f3272b.a(l4.y1)).intValue());
            BsUTWEAMAI.setMargins(a5, a4, a5, 0);
            this.f.addView(this.g, BsUTWEAMAI);
            this.g.bringToFront();
            int a6 = a(((Integer) this.f3272b.a(l4.B1)).intValue());
            View view = new View(this.a);
            view.setBackgroundColor(0);
            int i2 = a3 + a6;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
            layoutParams.addRule(10);
            if (((Boolean) this.f3272b.a(l4Var)).booleanValue()) {
                i = 9;
            }
            layoutParams.addRule(i);
            layoutParams.setMargins(a5 - a(5), a4 - a(5), a5 - a(5), 0);
            view.setOnClickListener(new HISPj7KHQ7(this, 1));
            this.f.addView(view, layoutParams);
            view.bringToFront();
        } else if (o.a()) {
            this.c.k("ExpandedAdDialog", "Attempting to create duplicate close button");
        }
    }

    public com.applovin.impl.sdk.ad.a b() {
        return this.e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a();
    }

    private int a(int i) {
        return AppLovinSdkUtils.dpToPx(this.a, i);
    }
}
