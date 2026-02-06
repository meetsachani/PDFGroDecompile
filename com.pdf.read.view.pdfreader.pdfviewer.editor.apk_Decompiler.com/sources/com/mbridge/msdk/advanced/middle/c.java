package com.mbridge.msdk.advanced.middle;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.manager.b;
import com.mbridge.msdk.advanced.manager.d;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import org.json.JSONObject;

public class c {
    /* access modifiers changed from: private */
    public static String G = "NativeAdvancedProvider";
    private boolean A;
    private boolean B;
    private boolean C;
    /* access modifiers changed from: private */
    public boolean D = true;
    public boolean E = false;
    private ViewTreeObserver.OnScrollChangedListener F = new a();
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5421b;
    private MBridgeIds c;
    private b d;
    private com.mbridge.msdk.advanced.manager.c e;
    private b f;
    private NativeAdvancedAdListener g;
    private d h;
    private MBNativeAdvancedView i;
    private MBNativeAdvancedWebview j;
    private com.mbridge.msdk.advanced.view.a k;
    private l l;
    private boolean m;
    private j n;
    private int o = -1;
    private boolean p = false;
    private int q = 0;
    private boolean r = false;
    private int s = 0;
    private boolean t = false;
    private int u = 0;
    private int v = 0;
    private Object w = new Object();
    private JSONObject x;
    private boolean y = false;
    /* access modifiers changed from: private */
    public MBOutNativeAdvancedViewGroup z;

    public class a implements ViewTreeObserver.OnScrollChangedListener {

        /* renamed from: com.mbridge.msdk.advanced.middle.c$a$a  reason: collision with other inner class name */
        public class C0159a implements Runnable {
            public C0159a() {
            }

            public void run() {
                boolean unused = c.this.D = true;
            }
        }

        public a() {
        }

        public void onScrollChanged() {
            if (c.this.D) {
                boolean unused = c.this.D = false;
                if (c.this.z != null) {
                    c.this.z.postDelayed(new C0159a(), 1000);
                }
                try {
                    c.this.i();
                } catch (Exception e) {
                    o0.b(c.G, e.getMessage());
                }
            }
        }
    }

    public c(String str, String str2, Activity activity) {
        this.f5421b = TextUtils.isEmpty(str) ? "" : str;
        this.a = str2;
        this.c = new MBridgeIds(str, str2);
        a(activity);
    }

    private void e(int i2) {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
        if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
            try {
                if (this.j != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("netstat", i2);
                    f.a().a((WebView) this.j, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            } catch (Throwable th) {
                o0.a(G, th.getMessage());
            }
        }
    }

    private void j() {
        a(this.o);
        c(this.q);
        g(this.s);
        a(this.x);
        e(k0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
    }

    public MBOutNativeAdvancedViewGroup d() {
        return this.z;
    }

    public int f() {
        return this.o;
    }

    public boolean g() {
        return this.m;
    }

    public void h(int i2) {
        this.t = true;
        g(i2);
    }

    public void i(int i2) {
        if (i2 == 1) {
            this.A = true;
        } else if (i2 == 2) {
            this.B = true;
        } else if (i2 == 3) {
            this.C = true;
        }
        try {
            i();
        } catch (Exception e2) {
            o0.b(G, e2.getMessage());
        }
    }

    private void g(int i2) {
        if (this.t) {
            this.s = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
                com.mbridge.msdk.advanced.signal.a.a(this.j, "setVideoPlayMode", "autoPlay", Integer.valueOf(i2));
            }
        }
    }

    public void b(JSONObject jSONObject) {
        this.y = true;
        a(jSONObject);
    }

    public void c(String str) {
        b bVar = new b(this, this.c);
        this.f = bVar;
        bVar.a(this.g);
        this.f.a(str);
        a(str, 2);
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            NativeAdvancedAdListener nativeAdvancedAdListener = this.g;
            if (nativeAdvancedAdListener != null) {
                nativeAdvancedAdListener.onLoadFailed(this.c, "bid  token is null or empty");
                return;
            }
            return;
        }
        c(str);
    }

    public void f(int i2) {
        if (i2 == 1) {
            this.A = false;
        } else if (i2 == 2) {
            this.B = false;
        } else if (i2 == 3) {
            this.C = false;
        }
        h();
    }

    private void h() {
        com.mbridge.msdk.advanced.manager.c cVar = this.e;
        if (cVar != null) {
            cVar.e();
        }
    }

    public void a(boolean z2) {
        this.m = z2;
    }

    public boolean b(String str) {
        if (this.z != null) {
            if (d.a(this.i, this.f5421b, this.a, str, this.o, false, true) != null) {
                return true;
            }
        }
        return false;
    }

    private void a(JSONObject jSONObject) {
        if (this.y) {
            this.x = jSONObject;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
                com.mbridge.msdk.advanced.signal.a.a(this.j, "setStyleList", "", jSONObject);
            }
        }
    }

    public void b(int i2) {
        this.p = true;
        a(i2);
    }

    private void c(int i2) {
        if (this.r) {
            this.q = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
                com.mbridge.msdk.advanced.signal.a.a(this.j, "setVolume", CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i2));
            }
        }
    }

    /* access modifiers changed from: private */
    public void i() {
        if (this.A && this.B && this.C) {
            CampaignEx a2 = d.a(this.i, this.f5421b, this.a, "", this.o, true, true);
            if (a2 != null) {
                a2.getImpReportType();
            }
            if (!b1.a((View) this.i.getAdvancedNativeWebview(), 0) && this.z.getAlpha() >= 0.5f && this.z.getVisibility() == 0) {
                com.mbridge.msdk.advanced.manager.c cVar = this.e;
                if (cVar != null) {
                    cVar.f();
                }
                b(a2);
            }
        }
    }

    public void d(int i2) {
        this.r = true;
        c(i2);
    }

    public void b(int i2, int i3) {
        a(i2, i3);
    }

    public String e() {
        if (this.E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.e;
            if (cVar != null) {
                return cVar.c();
            }
            return "";
        }
        b bVar = this.d;
        if (bVar != null) {
            return bVar.d();
        }
        return "";
    }

    public void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (this.l == null) {
                this.l = h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.a);
            }
            this.h = new d(this, this.g, campaignEx);
            o0.a(G, "show start");
            if (this.u == 0 || this.v == 0) {
                d dVar = this.h;
                if (dVar != null) {
                    dVar.a(this.c, "width or height is 0  or width or height is too small");
                    return;
                }
                return;
            }
            a(campaignEx, false);
        }
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.g = nativeAdvancedAdListener;
    }

    private void a(int i2) {
        if (this.p) {
            this.o = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
                int i3 = this.o;
                if (i3 == 1) {
                    this.e.a(true);
                    com.mbridge.msdk.advanced.signal.a.a(this.j, "showCloseButton", "", (Object) null);
                } else if (i3 == 0) {
                    this.e.a(false);
                    com.mbridge.msdk.advanced.signal.a.a(this.j, "hideCloseButton", "", (Object) null);
                }
            }
        }
    }

    public String c() {
        if (this.E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.e;
            if (cVar != null) {
                return cVar.a();
            }
            return "";
        }
        b bVar = this.d;
        if (bVar != null) {
            return bVar.c();
        }
        return "";
    }

    public void b() {
        if (this.g != null) {
            this.g = null;
        }
        if (this.f != null) {
            this.f = null;
        }
        if (this.h != null) {
            this.h = null;
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.a((MBNativeAdvancedView) null);
            this.d.e();
        }
        com.mbridge.msdk.advanced.manager.c cVar = this.e;
        if (cVar != null) {
            cVar.g();
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.i;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        com.mbridge.msdk.advanced.common.c.b(this.f5421b + this.a + e());
        com.mbridge.msdk.advanced.view.a aVar = this.k;
        if (aVar != null) {
            aVar.b();
        }
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.z;
        if (mBOutNativeAdvancedViewGroup != null) {
            mBOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.F);
            this.z.removeAllViews();
            this.z = null;
        }
    }

    public void a(CampaignEx campaignEx, boolean z2) {
        j();
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.z;
        if (mBOutNativeAdvancedViewGroup != null && mBOutNativeAdvancedViewGroup.getParent() != null) {
            if (campaignEx != null && z2) {
                if (this.l == null) {
                    this.l = h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.a);
                }
                this.h = new d(this, this.g, campaignEx);
            }
            if (this.e == null) {
                com.mbridge.msdk.advanced.manager.c cVar = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.m().d(), this.f5421b, this.a);
                this.e = cVar;
                cVar.a(this);
            }
            a(campaignEx);
        }
    }

    private void a(CampaignEx campaignEx) {
        if (d.a(this.i, campaignEx, this.f5421b, this.a)) {
            this.e.a(this.h);
            o0.b(G, "start show process");
            this.e.a(campaignEx, this.i, true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002a, code lost:
        if (r5.u == 0) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        if (r5.v != 0) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r5.i != null) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0038, code lost:
        if (r5.f == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003a, code lost:
        r5.f.a(new com.mbridge.msdk.foundation.error.b(880030), r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r0 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0055, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0056, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(G, r0.getMessage());
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e1, code lost:
        if (r5.f == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e3, code lost:
        r5.f.a(new com.mbridge.msdk.foundation.error.b(880028), r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.lang.String r6, int r7) {
        /*
            r5 = this;
            r0 = 1
            r5.D = r0
            java.lang.Object r1 = r5.w
            monitor-enter(r1)
            boolean r2 = r5.m     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0025
            com.mbridge.msdk.advanced.middle.b r6 = r5.f     // Catch:{ all -> 0x0020 }
            if (r6 == 0) goto L_0x0023
            com.mbridge.msdk.foundation.error.b r6 = new com.mbridge.msdk.foundation.error.b     // Catch:{ all -> 0x0020 }
            java.lang.String r2 = "current unit is loading"
            r3 = 880016(0xd6d90, float:1.233165E-39)
            r6.<init>(r3, r2)     // Catch:{ all -> 0x0020 }
            com.mbridge.msdk.advanced.middle.b r2 = r5.f     // Catch:{ all -> 0x0020 }
            r2.a((com.mbridge.msdk.foundation.error.b) r6, (int) r7)     // Catch:{ all -> 0x0020 }
            r5.m = r0     // Catch:{ all -> 0x0020 }
            goto L_0x0023
        L_0x0020:
            r6 = move-exception
            goto L_0x00f1
        L_0x0023:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return
        L_0x0025:
            r5.m = r0     // Catch:{ all -> 0x0020 }
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            int r0 = r5.u
            if (r0 == 0) goto L_0x00df
            int r0 = r5.v
            if (r0 != 0) goto L_0x0032
            goto L_0x00df
        L_0x0032:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = r5.i
            if (r0 != 0) goto L_0x0048
            com.mbridge.msdk.advanced.middle.b r6 = r5.f
            if (r6 == 0) goto L_0x0047
            com.mbridge.msdk.foundation.error.b r6 = new com.mbridge.msdk.foundation.error.b
            r0 = 880030(0xd6d9e, float:1.233185E-39)
            r6.<init>(r0)
            com.mbridge.msdk.advanced.middle.b r0 = r5.f
            r0.a((com.mbridge.msdk.foundation.error.b) r6, (int) r7)
        L_0x0047:
            return
        L_0x0048:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0055 }
            android.content.Context r0 = r0.d()     // Catch:{ Exception -> 0x0055 }
            boolean r0 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(r0)     // Catch:{ Exception -> 0x0055 }
            goto L_0x0060
        L_0x0055:
            r0 = move-exception
            java.lang.String r1 = G
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
            r0 = 0
        L_0x0060:
            if (r0 != 0) goto L_0x0074
            com.mbridge.msdk.advanced.middle.b r6 = r5.f
            if (r6 == 0) goto L_0x0073
            com.mbridge.msdk.foundation.error.b r6 = new com.mbridge.msdk.foundation.error.b
            r0 = 880029(0xd6d9d, float:1.233183E-39)
            r6.<init>(r0)
            com.mbridge.msdk.advanced.middle.b r0 = r5.f
            r0.a((com.mbridge.msdk.foundation.error.b) r6, (int) r7)
        L_0x0073:
            return
        L_0x0074:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = r5.i
            r0.clearResStateAndRemoveClose()
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r1 = r1.b()
            java.lang.String r2 = r5.a
            com.mbridge.msdk.setting.l r0 = r0.a((java.lang.String) r1, (java.lang.String) r2)
            r5.l = r0
            if (r0 != 0) goto L_0x0097
            java.lang.String r0 = r5.a
            com.mbridge.msdk.setting.l r0 = com.mbridge.msdk.setting.l.k(r0)
            r5.l = r0
        L_0x0097:
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            if (r0 != 0) goto L_0x00a8
            com.mbridge.msdk.advanced.manager.b r0 = new com.mbridge.msdk.advanced.manager.b
            java.lang.String r1 = r5.f5421b
            java.lang.String r2 = r5.a
            r3 = 0
            r0.<init>(r1, r2, r3)
            r5.d = r0
        L_0x00a8:
            com.mbridge.msdk.advanced.middle.b r0 = r5.f
            if (r0 == 0) goto L_0x00b6
            r0.a((java.lang.String) r6)
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            com.mbridge.msdk.advanced.middle.b r1 = r5.f
            r0.a((com.mbridge.msdk.advanced.middle.b) r1)
        L_0x00b6:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = r5.i
            r0.resetLoadState()
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r1 = r5.i
            r0.a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r1)
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            com.mbridge.msdk.setting.l r1 = r5.l
            r0.a((com.mbridge.msdk.setting.l) r1)
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            int r1 = r5.u
            int r2 = r5.v
            r0.a((int) r1, (int) r2)
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            int r1 = r5.o
            r0.a((int) r1)
            com.mbridge.msdk.advanced.manager.b r0 = r5.d
            r0.b((java.lang.String) r6, (int) r7)
            return
        L_0x00df:
            com.mbridge.msdk.advanced.middle.b r6 = r5.f
            if (r6 == 0) goto L_0x00f0
            com.mbridge.msdk.foundation.error.b r6 = new com.mbridge.msdk.foundation.error.b
            r0 = 880028(0xd6d9c, float:1.233182E-39)
            r6.<init>(r0)
            com.mbridge.msdk.advanced.middle.b r0 = r5.f
            r0.a((com.mbridge.msdk.foundation.error.b) r6, (int) r7)
        L_0x00f0:
            return
        L_0x00f1:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.middle.c.a(java.lang.String, int):void");
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=android.app.Activity, code=android.content.Context, for r5v0, types: [android.app.Activity] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.content.Context r5) {
        /*
            r4 = this;
            com.mbridge.msdk.advanced.manager.c r0 = r4.e
            if (r0 != 0) goto L_0x001a
            com.mbridge.msdk.advanced.manager.c r0 = new com.mbridge.msdk.advanced.manager.c
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r1 = r1.d()
            java.lang.String r2 = r4.f5421b
            java.lang.String r3 = r4.a
            r0.<init>(r1, r2, r3)
            r4.e = r0
            r0.a((com.mbridge.msdk.advanced.middle.c) r4)
        L_0x001a:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r0 = r4.j
            if (r0 != 0) goto L_0x0061
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r0 = new com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x002e }
            r0.<init>(r1)     // Catch:{ Exception -> 0x002e }
            r4.j = r0     // Catch:{ Exception -> 0x002e }
            goto L_0x0038
        L_0x002e:
            r0 = move-exception
            java.lang.String r1 = G
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x0038:
            com.mbridge.msdk.advanced.view.a r0 = r4.k
            if (r0 != 0) goto L_0x0056
            com.mbridge.msdk.advanced.view.a r0 = new com.mbridge.msdk.advanced.view.a     // Catch:{ Exception -> 0x004c }
            java.lang.String r1 = r4.a     // Catch:{ Exception -> 0x004c }
            com.mbridge.msdk.advanced.manager.c r2 = r4.e     // Catch:{ Exception -> 0x004c }
            com.mbridge.msdk.advanced.middle.a r2 = r2.b()     // Catch:{ Exception -> 0x004c }
            r0.<init>(r1, r2, r4)     // Catch:{ Exception -> 0x004c }
            r4.k = r0     // Catch:{ Exception -> 0x004c }
            goto L_0x0056
        L_0x004c:
            r0 = move-exception
            java.lang.String r1 = G
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x0056:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r0 = r4.j
            if (r0 == 0) goto L_0x0061
            com.mbridge.msdk.advanced.view.a r1 = r4.k
            if (r1 == 0) goto L_0x0061
            r0.setWebViewClient(r1)
        L_0x0061:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = r4.i
            r1 = -1
            if (r0 != 0) goto L_0x0094
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            if (r5 == 0) goto L_0x0071
            goto L_0x0072
        L_0x0071:
            r5 = r0
        L_0x0072:
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = new com.mbridge.msdk.advanced.view.MBNativeAdvancedView
            r0.<init>(r5)
            r4.i = r0
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r5 = r4.j
            r0.setAdvancedNativeWebview(r5)
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r5 = r4.j
            if (r5 == 0) goto L_0x0094
            android.view.ViewParent r5 = r5.getParent()
            if (r5 != 0) goto L_0x0094
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r5 = r4.i
            com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview r0 = r4.j
            android.view.ViewGroup$LayoutParams r2 = new android.view.ViewGroup$LayoutParams
            r2.<init>(r1, r1)
            r5.addView(r0, r2)
        L_0x0094:
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r5 = r4.z
            if (r5 != 0) goto L_0x00db
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r5 = new com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            r5.<init>(r0)
            r4.z = r5
            int r5 = r4.u
            if (r5 == 0) goto L_0x00ba
            int r5 = r4.v
            if (r5 != 0) goto L_0x00b0
            goto L_0x00ba
        L_0x00b0:
            android.view.ViewGroup$LayoutParams r5 = new android.view.ViewGroup$LayoutParams
            int r0 = r4.u
            int r1 = r4.v
            r5.<init>(r0, r1)
            goto L_0x00bf
        L_0x00ba:
            android.view.ViewGroup$LayoutParams r5 = new android.view.ViewGroup$LayoutParams
            r5.<init>(r1, r1)
        L_0x00bf:
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r0 = r4.z
            r0.setLayoutParams(r5)
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r5 = r4.z
            r5.setProvider(r4)
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r5 = r4.z
            com.mbridge.msdk.advanced.view.MBNativeAdvancedView r0 = r4.i
            r5.addView(r0)
            com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup r5 = r4.z
            android.view.ViewTreeObserver r5 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnScrollChangedListener r0 = r4.F
            r5.addOnScrollChangedListener(r0)
        L_0x00db:
            com.mbridge.msdk.setting.j r5 = r4.n
            if (r5 != 0) goto L_0x00e6
            com.mbridge.msdk.setting.j r5 = new com.mbridge.msdk.setting.j
            r5.<init>()
            r4.n = r5
        L_0x00e6:
            com.mbridge.msdk.setting.j r5 = r4.n
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r1 = r1.b()
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r2 = r2.c()
            java.lang.String r3 = r4.a
            r5.a((android.content.Context) r0, (java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.middle.c.a(android.app.Activity):void");
    }

    public String a(String str) {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.a(str);
        }
        return "";
    }

    private void a(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.v = i2;
            this.u = i3;
            this.z.setLayoutParams(new ViewGroup.LayoutParams(i3, i2));
        }
    }
}
