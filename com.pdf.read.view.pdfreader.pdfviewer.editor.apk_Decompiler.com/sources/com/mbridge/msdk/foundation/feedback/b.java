package com.mbridge.msdk.foundation.feedback;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.feedback.bean.a;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;

public class b {
    public static int d = -2;
    public static int e = -2;
    public static volatile boolean f = false;
    private final RelativeLayout.LayoutParams a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, com.mbridge.msdk.foundation.feedback.bean.a> f5560b;
    private g c;

    /* renamed from: com.mbridge.msdk.foundation.feedback.b$b  reason: collision with other inner class name */
    public static class C0172b {
        /* access modifiers changed from: private */
        public static final b a = new b();
    }

    public static b b() {
        return C0172b.a;
    }

    private com.mbridge.msdk.foundation.feedback.bean.a c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = c.m().b();
        }
        if (this.f5560b.containsKey(str)) {
            return this.f5560b.get(str);
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r3, android.content.Context r4, android.view.ViewGroup r5, android.view.ViewGroup.LayoutParams r6, com.mbridge.msdk.foundation.feedback.a r7) {
        /*
            r2 = this;
            boolean r0 = r2.a()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r2.b(r3)
            if (r7 == 0) goto L_0x0015
            com.mbridge.msdk.foundation.feedback.bean.a$g r1 = new com.mbridge.msdk.foundation.feedback.bean.a$g
            r1.<init>(r3, r7)
            r0.a((com.mbridge.msdk.foundation.feedback.bean.a.g) r1)
        L_0x0015:
            com.mbridge.msdk.widget.FeedBackButton r3 = r0.i()
            if (r3 == 0) goto L_0x004f
            if (r6 != 0) goto L_0x002a
            r6 = 1092616192(0x41200000, float:10.0)
            int r6 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.HISPj7KHQ7(r6)
            android.widget.RelativeLayout$LayoutParams r7 = r2.a
            r7.setMargins(r6, r6, r6, r6)
            android.widget.RelativeLayout$LayoutParams r6 = r2.a
        L_0x002a:
            android.view.ViewParent r7 = r3.getParent()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            if (r7 == 0) goto L_0x0035
            r7.removeView(r3)
        L_0x0035:
            android.app.Activity r4 = r2.a((android.content.Context) r4)
            if (r4 == 0) goto L_0x0047
            if (r5 != 0) goto L_0x0047
            r5 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r4 = r4.findViewById(r5)
            r5 = r4
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
        L_0x0047:
            if (r5 == 0) goto L_0x004f
            r5.removeView(r3)
            r5.addView(r3, r6)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.feedback.b.a(java.lang.String, android.content.Context, android.view.ViewGroup, android.view.ViewGroup$LayoutParams, com.mbridge.msdk.foundation.feedback.a):void");
    }

    public void d(String str) {
        try {
            com.mbridge.msdk.foundation.feedback.bean.a c2 = c(str);
            if (c2 != null) {
                c2.f();
            }
            this.f5560b.remove(str);
            f = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private b() {
        this.a = new RelativeLayout.LayoutParams(e, d);
        this.f5560b = new ConcurrentHashMap<>();
    }

    public com.mbridge.msdk.foundation.feedback.bean.a b(String str) {
        com.mbridge.msdk.foundation.feedback.bean.a aVar;
        if (TextUtils.isEmpty(str)) {
            str = c.m().b();
        }
        if (!this.f5560b.containsKey(str)) {
            aVar = new com.mbridge.msdk.foundation.feedback.bean.a(str);
            this.f5560b.put(str, aVar);
        } else {
            aVar = this.f5560b.get(str);
        }
        if (aVar != null) {
            return aVar;
        }
        com.mbridge.msdk.foundation.feedback.bean.a aVar2 = new com.mbridge.msdk.foundation.feedback.bean.a(str);
        this.f5560b.put(str, aVar2);
        return aVar2;
    }

    public void b(String str, int i) {
        b(str).c(i);
    }

    public boolean a() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        this.c = DxDJysLV5r;
        if (DxDJysLV5r != null) {
            return false;
        }
        this.c = h.b().a();
        return false;
    }

    public Activity a(Context context) {
        Activity activity;
        Context f2 = c.m().f();
        Activity activity2 = null;
        try {
            Activity activity3 = f2 instanceof Activity ? (Activity) f2 : null;
            try {
                if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                    activity3 = (Activity) context;
                }
                WeakReference<Activity> a2 = c.m().a();
                if (a2 != null && (activity = a2.get()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    activity3 = activity;
                }
                if (activity3 == null || activity3.isFinishing() || activity3.isDestroyed()) {
                    return null;
                }
                return activity3;
            } catch (Exception e2) {
                e = e2;
                activity2 = activity3;
                e.printStackTrace();
                return activity2;
            }
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return activity2;
        }
    }

    public void a(String str, int i, ViewGroup viewGroup) {
        com.mbridge.msdk.foundation.feedback.bean.a b2 = b(str);
        if (b2.i() != null) {
            b2.d(i);
            if (i == 0) {
                a(str, c.m().d(), viewGroup, (ViewGroup.LayoutParams) null, (a) null);
            }
        }
    }

    public void a(String str, int i, int i2, int i3, float f2, float f3, float f4, String str2, String str3, float f5, JSONArray jSONArray) {
        com.mbridge.msdk.foundation.feedback.bean.a b2 = b(str);
        Context d2 = c.m().d();
        b2.a(t0.a(d2, f2), t0.a(d2, f3), t0.a(d2, (float) i), t0.a(d2, (float) i2), t0.a(d2, (float) i3), f4, str2, str3, f5, jSONArray);
    }

    public void a(String str, int i, a aVar) {
        com.mbridge.msdk.foundation.feedback.bean.a b2 = b(str);
        b2.a(new a.g(str, aVar));
        if (i == 1) {
            b2.g();
        } else {
            b2.p();
        }
    }

    public FeedBackButton a(String str) {
        return b(str).i();
    }

    public void a(String str, int i, int i2, String str2, String str3) {
        String str4;
        String str5;
        String str6 = str;
        com.mbridge.msdk.foundation.feedback.bean.a c2 = c(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_1"));
        int i3 = 0;
        if (c2 == null) {
            c2 = c(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_2"));
            if (c2 == null && (c2 = c(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_3"))) == null && (c2 = c(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_4"))) == null) {
                c2 = b(str);
            } else {
                c2.c(0);
            }
        }
        if (c2 != null) {
            CampaignEx h = c2.h();
            if (h != null) {
                str4 = h.getCampaignUnitId();
            } else {
                str4 = "";
            }
            int k = c2.k();
            int j = c2.j();
            if (!TextUtils.isEmpty(str2)) {
                str5 = str2;
            } else {
                str5 = "";
            }
            if (h != null) {
                i3 = h.getAdType();
            }
            j.a(h, str4, k, j, str5, i, i3, i2, str3);
        }
    }

    public void a(String str, CampaignEx campaignEx) {
        b(str).a(campaignEx);
    }

    public void a(String str, String str2) {
        b(str).b(str2);
    }

    public void a(String str, FeedBackButton feedBackButton) {
        b(str).a(feedBackButton);
    }

    public void a(String str, a aVar) {
        com.mbridge.msdk.foundation.feedback.bean.a b2 = b(str);
        if (aVar != null) {
            b2.a(new a.g(str, aVar));
        }
    }

    public void a(String str, int i) {
        b(str).b(i);
    }

    public boolean a(String str, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog != null) {
            return a(context, mBFeedBackDialog);
        }
        o0.c("", "mbAlertDialog  is null");
        return false;
    }

    private boolean a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity a2 = a(context);
        if (a2 == null || mBFeedBackDialog == null || a2.isDestroyed()) {
            return false;
        }
        try {
            if (mBFeedBackDialog.isShowing() || a2.isFinishing()) {
                return false;
            }
            mBFeedBackDialog.show();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
