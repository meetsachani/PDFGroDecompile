package com.mbridge.msdk.splash.middle;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.error.b;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.splash.manager.d;
import com.mbridge.msdk.splash.manager.e;
import com.mbridge.msdk.splash.manager.f;
import com.mbridge.msdk.splash.view.BaseSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashView;

public class c {
    private static String D = "SplashProvider";
    private CampaignEx A;
    private MBSplashPopView B;
    private boolean C = false;
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5877b;
    private MBridgeIds c;
    private int d = 5;
    private long e;
    private e f;
    private f g;
    private b h;
    private MBSplashShowListener i;
    private d j;
    private MBSplashView k;
    private ViewGroup l;
    private View m;
    private l n;
    private boolean o;
    private ViewGroup p;
    private j q;
    private boolean r;
    private int s = 1;
    private int t = k0.n(com.mbridge.msdk.foundation.controller.c.m().d());
    private int u = k0.m(com.mbridge.msdk.foundation.controller.c.m().d());
    private Object v = new Object();
    private Object w = new Object();
    public boolean x = false;
    private Activity y;
    private boolean z;

    public class a implements Runnable {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5878b;
        final /* synthetic */ boolean c;

        public a(CampaignEx campaignEx, int i, boolean z) {
            this.a = campaignEx;
            this.f5878b = i;
            this.c = z;
        }

        public void run() {
            c.this.a(this.a, this.f5878b - 1, this.c);
        }
    }

    public c(Activity activity, String str, String str2) {
        this.f5877b = TextUtils.isEmpty(str) ? "" : str;
        this.a = str2;
        this.c = new MBridgeIds(str, str2);
        this.y = activity;
        b(activity);
    }

    public void b(boolean z2) {
        this.o = z2;
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        } else if (this.h != null) {
            this.h.a(new b(880035), 1);
        }
    }

    public int d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public boolean f() {
        return this.r;
    }

    public boolean g() {
        return this.o;
    }

    public void h() {
        f fVar = this.g;
        if (fVar != null) {
            fVar.f();
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null && this.C) {
            mBSplashPopView.pauseCountDown();
        }
    }

    public void i() {
        f fVar = this.g;
        if (fVar != null) {
            fVar.g();
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null && this.C) {
            mBSplashPopView.reStartCountDown();
        }
    }

    public void j() {
        this.C = true;
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null) {
            mBSplashPopView.startCountDown();
        }
    }

    public void k() {
        this.C = false;
        MBSplashShowListener mBSplashShowListener = this.i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayFinish(new MBridgeIds(this.f5877b, this.a));
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null) {
            mBSplashPopView.release();
        }
    }

    public void a(ViewGroup viewGroup) {
        this.p = viewGroup;
    }

    public void b(String str) {
        a(str, 1);
    }

    public void d(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            MBSplashShowListener mBSplashShowListener = this.i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.c, "activity is except,please check it");
                return;
            }
            return;
        }
        d(str, a2);
    }

    public void a(int i2) {
        this.s = i2;
    }

    public void b(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 != null) {
            b(str, a2);
        } else if (this.h != null) {
            this.h.a(new b(880036), 1);
        }
    }

    public void a(long j2) {
        this.e = j2;
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        if (this.h == null) {
            this.h = new b(this, this.c);
        }
        this.h.a(mBSplashLoadListener);
    }

    public void c(boolean z2) {
        this.r = z2;
    }

    public void d(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            MBSplashShowListener mBSplashShowListener = this.i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.c, "token is null or empty");
                return;
            }
            return;
        }
        c(str, viewGroup);
    }

    public String c() {
        if (!this.x) {
            e eVar = this.f;
            if (eVar != null) {
                return eVar.d();
            }
            return "";
        }
        f fVar = this.g;
        if (fVar != null) {
            return fVar.d();
        }
        return "";
    }

    public void a(MBSplashShowListener mBSplashShowListener) {
        this.i = mBSplashShowListener;
    }

    public void b(String str, ViewGroup viewGroup) {
        if (!TextUtils.isEmpty(str)) {
            a(str, viewGroup);
        } else if (this.h != null) {
            this.h.a(new b(880035), 1);
        }
    }

    public void a(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 != null) {
            a(str, a2);
        } else if (this.h != null) {
            this.h.a(new b(880036), 1);
        }
    }

    public void d(boolean z2) {
        this.z = z2;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public void c(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            MBSplashShowListener mBSplashShowListener = this.i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.c, "activity is except,please check it");
                return;
            }
            return;
        }
        c(str, a2);
    }

    public void a(String str, ViewGroup viewGroup) {
        this.l = viewGroup;
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        a(str, 2);
    }

    public void b(int i2, int i3) {
        a(i3, i2);
    }

    public String b() {
        if (!this.x) {
            e eVar = this.f;
            if (eVar != null) {
                return eVar.c();
            }
            return "";
        }
        f fVar = this.g;
        if (fVar != null) {
            return fVar.c();
        }
        return "";
    }

    public void c(String str, ViewGroup viewGroup) {
        this.l = viewGroup;
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        CampaignEx a2 = d.a(this.k, this.f5877b, this.a, str, this.r, this.d, true, false);
        if (a2 != null) {
            if (this.n == null) {
                this.n = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.a);
            }
            d dVar = new d(this, this.i, a2);
            this.j = dVar;
            if (this.t == 0 || this.u == 0) {
                dVar.a(this.c, "width or height is 0  or width or height is too small");
                return;
            }
            int i2 = this.d;
            if (i2 < 2 || i2 > 10) {
                MBridgeIds mBridgeIds = this.c;
                dVar.a(mBridgeIds, "countDownTime must in 2 - 10 ,but now is " + this.d);
                return;
            }
            b(a2, this.n.E(), false);
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.c, "campaignEx is vali");
        }
    }

    public boolean a(String str) {
        return d.a(this.k, this.f5877b, this.a, str, this.r, this.d, false, true) != null;
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, int i2, boolean z2) {
        if (d.a(this.k, campaignEx)) {
            a(true);
            ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.height = -1;
                layoutParams.width = -1;
            }
            this.l.setLayoutParams(layoutParams);
            this.l.removeAllViews();
            this.g.c(this.d);
            this.g.a(this.p);
            this.g.a(this.j);
            o0.b(D, "start show process");
            ViewGroup viewGroup = this.l;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                c1.a((View) this.k);
                this.l.addView(this.k);
            }
            this.g.a(this.r);
            this.g.a(campaignEx, this.k);
        } else if (i2 > 0) {
            this.g.y.postDelayed(new a(campaignEx, i2, z2), 1);
        } else {
            d dVar = this.j;
            if (dVar != null) {
                dVar.a(this.c, "campaignEx is not ready");
            }
        }
    }

    public void b(CampaignEx campaignEx, int i2, boolean z2) {
        if (campaignEx != null && z2) {
            if (this.n == null) {
                this.n = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.a);
            }
            this.j = new d(this, this.i, campaignEx);
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup == null) {
            d dVar = this.j;
            if (dVar != null) {
                dVar.a(this.c, "container is null");
                return;
            }
            return;
        }
        if (this.g == null) {
            this.g = new f(viewGroup.getContext(), this.f5877b, this.a);
        }
        this.A = campaignEx;
        a(campaignEx, i2, z2);
    }

    private void b(Activity activity) {
        if (this.g == null) {
            if (activity != null) {
                this.g = new f(activity, this.f5877b, this.a);
            } else {
                this.g = new f(com.mbridge.msdk.foundation.controller.c.m().d(), this.f5877b, this.a);
            }
        }
        if (this.k == null) {
            if (activity != null) {
                this.k = new MBSplashView(activity);
            } else {
                this.k = new MBSplashView(com.mbridge.msdk.foundation.controller.c.m().d());
            }
        }
        if (this.q == null) {
            this.q = new j();
        }
        this.q.a(com.mbridge.msdk.foundation.controller.c.m().d(), com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c(), this.a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        r0 = r7.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        if (r0 < 2) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002d, code lost:
        if (r0 <= 10) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        if (r7.t == 0) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
        if (r7.u != 0) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r0 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0048, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d1, code lost:
        if (r7.h == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d3, code lost:
        r7.h.a(new com.mbridge.msdk.foundation.error.b(880028), r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e3, code lost:
        if (r7.h == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e5, code lost:
        r8 = new com.mbridge.msdk.foundation.error.b(880037);
        r8.c("countDownTime must in 2 - 10");
        r7.h.a(r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.lang.String r8, int r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.v
            monitor-enter(r0)
            boolean r1 = r7.o     // Catch:{ all -> 0x001e }
            r2 = 1
            if (r1 == 0) goto L_0x0023
            com.mbridge.msdk.splash.middle.b r8 = r7.h     // Catch:{ all -> 0x001e }
            if (r8 == 0) goto L_0x0021
            com.mbridge.msdk.foundation.error.b r8 = new com.mbridge.msdk.foundation.error.b     // Catch:{ all -> 0x001e }
            java.lang.String r1 = "current unit is loading"
            r3 = 880016(0xd6d90, float:1.233165E-39)
            r8.<init>(r3, r1)     // Catch:{ all -> 0x001e }
            com.mbridge.msdk.splash.middle.b r1 = r7.h     // Catch:{ all -> 0x001e }
            r1.a((com.mbridge.msdk.foundation.error.b) r8, (int) r9)     // Catch:{ all -> 0x001e }
            r7.o = r2     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00f8
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return
        L_0x0023:
            r7.o = r2     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            int r0 = r7.d
            r1 = 2
            if (r0 < r1) goto L_0x00e1
            r1 = 10
            if (r0 <= r1) goto L_0x0031
            goto L_0x00e1
        L_0x0031:
            int r0 = r7.t
            if (r0 == 0) goto L_0x00cf
            int r0 = r7.u
            if (r0 != 0) goto L_0x003b
            goto L_0x00cf
        L_0x003b:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0048 }
            android.content.Context r0 = r0.d()     // Catch:{ Exception -> 0x0048 }
            boolean r0 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(r0)     // Catch:{ Exception -> 0x0048 }
            goto L_0x0049
        L_0x0048:
            r0 = 0
        L_0x0049:
            if (r0 != 0) goto L_0x005d
            com.mbridge.msdk.splash.middle.b r8 = r7.h
            if (r8 == 0) goto L_0x005c
            com.mbridge.msdk.foundation.error.b r8 = new com.mbridge.msdk.foundation.error.b
            r0 = 880029(0xd6d9d, float:1.233183E-39)
            r8.<init>(r0)
            com.mbridge.msdk.splash.middle.b r0 = r7.h
            r0.a((com.mbridge.msdk.foundation.error.b) r8, (int) r9)
        L_0x005c:
            return
        L_0x005d:
            com.mbridge.msdk.splash.view.MBSplashView r0 = r7.k
            r0.clearResState()
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r1 = r1.b()
            java.lang.String r2 = r7.a
            com.mbridge.msdk.setting.l r0 = r0.d(r1, r2)
            r7.n = r0
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            if (r0 != 0) goto L_0x008a
            com.mbridge.msdk.splash.manager.e r0 = new com.mbridge.msdk.splash.manager.e
            java.lang.String r1 = r7.f5877b
            java.lang.String r2 = r7.a
            long r3 = r7.e
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.<init>(r1, r2, r3)
            r7.f = r0
        L_0x008a:
            com.mbridge.msdk.splash.middle.b r0 = r7.h
            if (r0 == 0) goto L_0x0098
            r0.a((java.lang.String) r8)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            com.mbridge.msdk.splash.middle.b r1 = r7.h
            r0.a((com.mbridge.msdk.splash.middle.b) r1)
        L_0x0098:
            com.mbridge.msdk.splash.view.MBSplashView r0 = r7.k
            r0.resetLoadState()
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            int r1 = r7.d
            r0.a((int) r1)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            com.mbridge.msdk.splash.view.MBSplashView r1 = r7.k
            r0.a((com.mbridge.msdk.splash.view.MBSplashView) r1)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            com.mbridge.msdk.setting.l r1 = r7.n
            r0.a((com.mbridge.msdk.setting.l) r1)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            int r1 = r7.t
            int r2 = r7.u
            r0.a((int) r1, (int) r2)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            boolean r1 = r7.r
            r0.a((boolean) r1)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            int r1 = r7.s
            r0.b((int) r1)
            com.mbridge.msdk.splash.manager.e r0 = r7.f
            r0.a((java.lang.String) r8, (int) r9)
            return
        L_0x00cf:
            com.mbridge.msdk.splash.middle.b r8 = r7.h
            if (r8 == 0) goto L_0x00e0
            com.mbridge.msdk.foundation.error.b r8 = new com.mbridge.msdk.foundation.error.b
            r0 = 880028(0xd6d9c, float:1.233182E-39)
            r8.<init>(r0)
            com.mbridge.msdk.splash.middle.b r0 = r7.h
            r0.a((com.mbridge.msdk.foundation.error.b) r8, (int) r9)
        L_0x00e0:
            return
        L_0x00e1:
            com.mbridge.msdk.splash.middle.b r8 = r7.h
            if (r8 == 0) goto L_0x00f7
            com.mbridge.msdk.foundation.error.b r8 = new com.mbridge.msdk.foundation.error.b
            r0 = 880037(0xd6da5, float:1.233194E-39)
            r8.<init>(r0)
            java.lang.String r0 = "countDownTime must in 2 - 10"
            r8.c(r0)
            com.mbridge.msdk.splash.middle.b r0 = r7.h
            r0.a((com.mbridge.msdk.foundation.error.b) r8, (int) r9)
        L_0x00f7:
            return
        L_0x00f8:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.middle.c.a(java.lang.String, int):void");
    }

    public void a(View view, RelativeLayout.LayoutParams layoutParams) {
        this.m = view;
        if (view != null) {
            a(layoutParams.width, layoutParams.height);
            MBSplashView mBSplashView = this.k;
            if (mBSplashView != null) {
                mBSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    public ViewGroup a(ZoomOutTypeEnum zoomOutTypeEnum) {
        MBSplashPopView mBSplashPopView = new MBSplashPopView(com.mbridge.msdk.foundation.controller.c.m().d(), new BaseSplashPopView.i(this.f5877b, this.a, zoomOutTypeEnum.getIndex(), this.A), this.j);
        this.B = mBSplashPopView;
        return mBSplashPopView;
    }

    private void a(int i2, int i3) {
        int n2 = k0.n(com.mbridge.msdk.foundation.controller.c.m().d());
        int m2 = k0.m(com.mbridge.msdk.foundation.controller.c.m().d());
        int i4 = this.s;
        if (i4 == 1) {
            if (m2 >= i3 * 4) {
                this.u = m2 - i3;
                this.t = n2;
                return;
            }
            this.u = 0;
            this.t = 0;
        } else if (i4 != 2) {
        } else {
            if (n2 >= i2 * 4) {
                this.t = n2 - i2;
                this.u = m2;
                return;
            }
            this.u = 0;
            this.t = 0;
        }
    }

    public void a(boolean z2) {
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setAllowClickSplash(z2);
        }
    }

    private ViewGroup a(Activity activity) {
        ViewGroup viewGroup;
        Throwable th;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (activity == null) {
            o0.d(D, "splash can't show because, activity is null or activity is finishing");
            return null;
        }
        try {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(16908290);
            try {
                return (ViewGroup) viewGroup.getChildAt(0);
            } catch (Exception e2) {
                e2.printStackTrace();
                return viewGroup;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            viewGroup = null;
            th.printStackTrace();
            return viewGroup;
        }
    }

    public void a(int i2, int i3, int i4, int i5) {
        try {
            MBSplashView mBSplashView = this.k;
            if (mBSplashView != null) {
                mBSplashView.setNotchPadding(i2, i3, i4, i5);
            }
        } catch (Throwable th) {
            o0.b(D, th.getMessage());
        }
    }

    public void a() {
        this.A = null;
        if (this.i != null) {
            this.i = null;
        }
        if (this.h != null) {
            this.h = null;
        }
        if (this.j != null) {
            this.j = null;
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.e();
        }
        f fVar = this.g;
        if (fVar != null) {
            fVar.h();
        }
        if (this.y != null) {
            this.y = null;
        }
    }
}
