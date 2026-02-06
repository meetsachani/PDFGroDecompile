package com.mbridge.msdk.foundation.feedback.bean;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.b;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;

public class a {
    private static int A = -1;
    /* access modifiers changed from: private */
    public static String B;
    private float a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    private String f5561b;
    private CampaignEx c;
    private String d = "";
    private FeedBackButton e;
    private String f;
    private float g = -1.0f;
    private int h = -1;
    private String i;
    /* access modifiers changed from: private */
    public MBFeedBackDialog j;
    /* access modifiers changed from: private */
    public Dialog k;
    private JSONArray l;
    private int m = -1;
    private int n = -1;
    private int o = -1;
    private int p = -1;
    private int q;
    private List<g> r = new ArrayList();
    private int s = C5436HISPj7KHQ7.HISPj7KHQ7(20.0f);
    private String t = "";
    private int u;
    private com.mbridge.msdk.widget.dialog.b v = new C0173a();
    private int w = A;
    private int x = -1;
    private int y = -1;
    private int z = -1;

    /* renamed from: com.mbridge.msdk.foundation.feedback.bean.a$a  reason: collision with other inner class name */
    public class C0173a implements com.mbridge.msdk.widget.dialog.b {
        public C0173a() {
        }

        public void a() {
            a.this.m();
        }

        public void b() {
            a.this.l();
        }

        public void c() {
            a.this.n();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            a.this.p();
        }
    }

    public class c implements com.mbridge.msdk.widget.dialog.b {
        public c() {
        }

        public void a() {
            a.this.m();
        }

        public void b() {
            a.this.l();
        }

        public void c() {
            a.this.n();
        }
    }

    public class d implements CompoundButton.OnCheckedChangeListener {
        public d() {
        }

        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                String unused = a.B = (String) compoundButton.getText();
            }
            if (a.this.j != null) {
                a.this.j.setCancelButtonClickable(!TextUtils.isEmpty(a.B));
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        public void run() {
            try {
                if (a.this.k != null && a.this.k.isShowing()) {
                    a.this.k.dismiss();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        public void onClick(View view) {
            a.this.p();
        }
    }

    public a(String str) {
        this.i = str;
        if (this.r == null) {
            this.r = new ArrayList();
        }
        d();
        e();
        c();
    }

    /* access modifiers changed from: private */
    public void l() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 1, 4, B, this.d);
        List<g> list = this.r;
        if (list != null) {
            for (g next : list) {
                if (next != null) {
                    next.b();
                }
            }
        }
        o();
        B = "";
    }

    /* access modifiers changed from: private */
    public void m() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 0, 4, B, this.d);
        List<g> list = this.r;
        if (list != null) {
            for (g next : list) {
                if (next != null) {
                    next.a();
                }
            }
        }
        B = "";
    }

    /* access modifiers changed from: private */
    public void n() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 0, 4, B, this.d);
        Context f2 = com.mbridge.msdk.foundation.controller.c.m().f();
        if (f2 == null) {
            f2 = com.mbridge.msdk.foundation.controller.c.m().d();
        }
        List<g> list = this.r;
        if (list != null) {
            for (g next : list) {
                if (next != null) {
                    next.a();
                }
            }
        }
        a(f2);
        B = "";
    }

    private void o() {
        if (!TextUtils.isEmpty(this.t)) {
            try {
                Activity a2 = com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d());
                if (a2 != null) {
                    View inflate = LayoutInflater.from(a2).inflate(g0.a(a2, "mbridge_cm_feedback_notice_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    Dialog dialog = new Dialog(a2, 3);
                    this.k = dialog;
                    dialog.requestWindowFeature(1);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    Window window = this.k.getWindow();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    this.k.setContentView(inflate);
                    this.k.show();
                    window.setAttributes(layoutParams);
                    inflate.postDelayed(new e(), 2000);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void f() {
        FeedBackButton feedBackButton = this.e;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener((View.OnClickListener) null);
            this.e.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.e.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.e);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.j;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.j.setListener((com.mbridge.msdk.widget.dialog.b) null);
        }
        this.j = null;
        this.r = null;
        this.e = null;
        this.v = null;
    }

    public void g() {
        MBFeedBackDialog mBFeedBackDialog = this.j;
        if (mBFeedBackDialog != null && mBFeedBackDialog.isShowing()) {
            this.j.cancel();
        }
    }

    public CampaignEx h() {
        return this.c;
    }

    public FeedBackButton i() {
        if (this.e == null) {
            e();
        }
        return this.e;
    }

    public int j() {
        return this.q;
    }

    public int k() {
        return this.u;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x003b A[Catch:{ Exception -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d A[Catch:{ Exception -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f A[Catch:{ Exception -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055 A[Catch:{ Exception -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p() {
        /*
            r6 = this;
            com.mbridge.msdk.foundation.feedback.b r0 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ Exception -> 0x002a }
            java.lang.String r1 = r6.i     // Catch:{ Exception -> 0x002a }
            java.lang.String r4 = B     // Catch:{ Exception -> 0x002a }
            java.lang.String r5 = r6.d     // Catch:{ Exception -> 0x002a }
            r2 = 0
            r3 = 1
            r0.a((java.lang.String) r1, (int) r2, (int) r3, (java.lang.String) r4, (java.lang.String) r5)     // Catch:{ Exception -> 0x002a }
            com.mbridge.msdk.foundation.feedback.b r0 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ Exception -> 0x002a }
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002a }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x002a }
            android.app.Activity r0 = r0.a((android.content.Context) r1)     // Catch:{ Exception -> 0x002a }
            com.mbridge.msdk.widget.dialog.MBFeedBackDialog r1 = r6.j     // Catch:{ Exception -> 0x002a }
            if (r1 == 0) goto L_0x002c
            android.content.Context r1 = r1.getContext()     // Catch:{ Exception -> 0x002a }
            if (r1 == r0) goto L_0x002f
            goto L_0x002c
        L_0x002a:
            r0 = move-exception
            goto L_0x0059
        L_0x002c:
            r6.c()     // Catch:{ Exception -> 0x002a }
        L_0x002f:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002a }
            android.content.Context r0 = r0.d()     // Catch:{ Exception -> 0x002a }
            com.mbridge.msdk.widget.FeedBackButton r1 = r6.e     // Catch:{ Exception -> 0x002a }
            if (r1 == 0) goto L_0x003f
            android.content.Context r0 = r1.getContext()     // Catch:{ Exception -> 0x002a }
        L_0x003f:
            com.mbridge.msdk.foundation.feedback.b r1 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ Exception -> 0x002a }
            java.lang.String r2 = r6.i     // Catch:{ Exception -> 0x002a }
            com.mbridge.msdk.widget.dialog.MBFeedBackDialog r3 = r6.j     // Catch:{ Exception -> 0x002a }
            boolean r1 = r1.a((java.lang.String) r2, (android.content.Context) r0, (com.mbridge.msdk.widget.dialog.MBFeedBackDialog) r3)     // Catch:{ Exception -> 0x002a }
            if (r1 == 0) goto L_0x004f
            r2 = 2
            goto L_0x0050
        L_0x004f:
            r2 = 3
        L_0x0050:
            r6.a((int) r2)     // Catch:{ Exception -> 0x002a }
            if (r1 != 0) goto L_0x005c
            r6.a((android.content.Context) r0)     // Catch:{ Exception -> 0x002a }
            goto L_0x005c
        L_0x0059:
            r0.printStackTrace()
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.feedback.bean.a.p():void");
    }

    private void c() {
        try {
            if (com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d()) != null) {
                com.mbridge.msdk.setting.g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d2 == null) {
                    d2 = h.b().a();
                }
                b.C0222b z2 = d2.z();
                if (z2 == null) {
                    o0.c("", "feedback fbk is null");
                    return;
                }
                d();
                this.j = new MBFeedBackDialog(com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d()), this.v);
                FeedbackRadioGroup a2 = a(z2);
                this.j.setCancelText(z2.d());
                this.j.setConfirmText(z2.a());
                this.j.setPrivacyText(z2.c());
                this.t = z2.e();
                this.j.setTitle(z2.f());
                this.j.setContent(a2);
                this.j.setCancelButtonClickable(!TextUtils.isEmpty(B));
                a(a2, z2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void d() {
        if (this.v == null) {
            this.v = new c();
        }
    }

    private void e() {
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        if (d2 != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(d2);
                this.e = feedBackButton;
                int i2 = 8;
                if (this.w != 8) {
                    i2 = 0;
                }
                feedBackButton.setVisibility(i2);
                this.e.setOnClickListener(new b());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(String str) {
        this.d = str;
    }

    public static class g implements com.mbridge.msdk.widget.dialog.b {
        private com.mbridge.msdk.foundation.feedback.a a;

        /* renamed from: b  reason: collision with root package name */
        private String f5562b;

        public g(String str, com.mbridge.msdk.foundation.feedback.a aVar) {
            this.a = aVar;
            this.f5562b = str;
        }

        public void a() {
            com.mbridge.msdk.foundation.feedback.b.f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.a;
            if (aVar != null) {
                aVar.close();
            }
        }

        public void b() {
            com.mbridge.msdk.foundation.feedback.b.f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.a;
            if (aVar != null) {
                aVar.a(a.B);
            }
        }

        public void c() {
            com.mbridge.msdk.foundation.feedback.a aVar = this.a;
            if (aVar != null) {
                aVar.close();
            }
        }

        public void a(int i) {
            if (this.a != null && i == 2) {
                com.mbridge.msdk.foundation.feedback.b.f = true;
                this.a.a();
            }
        }
    }

    private void b() {
        FeedBackButton feedBackButton = this.e;
        if (feedBackButton != null) {
            int i2 = this.y;
            if (i2 > -1) {
                feedBackButton.setX((float) i2);
            }
            int i3 = this.z;
            if (i3 > -1) {
                this.e.setY((float) i3);
            }
            float f2 = this.a;
            if (f2 >= 0.0f) {
                this.e.setAlpha(f2);
                this.e.setEnabled(this.a != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            int i4 = this.x;
            if (i4 > 0) {
                this.e.setWidth(i4);
                if (layoutParams != null) {
                    layoutParams.width = this.x;
                }
            }
            int i5 = this.h;
            if (i5 > 0) {
                this.e.setHeight(i5);
                if (layoutParams != null) {
                    layoutParams.height = this.h;
                }
            }
            if (layoutParams != null) {
                this.e.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f)) {
                    this.e.setTextColor(Color.parseColor(this.f));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            float f3 = this.g;
            if (f3 > 0.0f) {
                this.e.setTextSize(f3);
            }
            JSONArray jSONArray = this.l;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                this.e.setPadding(t0.a(d2, (float) this.l.optDouble(0)), t0.a(d2, (float) this.l.optDouble(1)), t0.a(d2, (float) this.l.optDouble(2)), t0.a(d2, (float) this.l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i6 = this.s;
            if (i6 > 0) {
                gradientDrawable.setCornerRadius((float) i6);
            }
            if (!TextUtils.isEmpty(this.f5561b)) {
                gradientDrawable.setColor(Color.parseColor(this.f5561b));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.e.setBackground(gradientDrawable);
        }
    }

    public void a(g gVar) {
        if (this.r == null) {
            this.r = new ArrayList();
        }
        this.r.add(gVar);
    }

    public void d(int i2) {
        this.w = i2;
        FeedBackButton feedBackButton = this.e;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i2);
        }
    }

    public void a(CampaignEx campaignEx) {
        this.c = campaignEx;
    }

    private void a(int i2) {
        if (i2 == 2) {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 0, 2, B, this.d);
        } else {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 0, 3, B, this.d);
        }
        List<g> list = this.r;
        if (list != null) {
            for (g next : list) {
                if (next != null) {
                    next.a(i2);
                }
            }
        }
    }

    private void a(Context context) {
        if (context != null) {
            try {
                com.mbridge.msdk.click.c.e(context, t0.a(this.c));
            } catch (Exception unused) {
                com.mbridge.msdk.click.c.c(context, t0.a(this.c));
            }
        }
    }

    private FeedbackRadioGroup a(b.C0222b bVar) {
        JSONArray b2 = bVar.b();
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        if (b2 == null || b2.length() <= 0 || d2 == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(d2);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    public void c(int i2) {
        this.u = i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.mbridge.msdk.widget.FeedbackRadioGroup r11, com.mbridge.msdk.setting.b.C0222b r12) {
        /*
            r10 = this;
            org.json.JSONArray r12 = r12.b()
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            if (r12 == 0) goto L_0x007e
            int r1 = r12.length()
            if (r1 <= 0) goto L_0x007e
            if (r0 == 0) goto L_0x007e
            java.lang.String r1 = "mbridge_cm_feedback_choice_btn_bg"
            java.lang.String r2 = "drawable"
            com.mbridge.msdk.foundation.tools.g0.a(r0, r1, r2)
            android.content.res.Resources r1 = com.mbridge.msdk.foundation.tools.g0.a((android.content.Context) r0)
            java.lang.String r2 = "mbridge_cm_feedback_rb_text_color_color_list"
            java.lang.String r3 = "color"
            int r2 = com.mbridge.msdk.foundation.tools.g0.a(r0, r2, r3)
            if (r1 == 0) goto L_0x0034
            android.content.res.ColorStateList r1 = r1.getColorStateList(r2)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0035
        L_0x0030:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0034:
            r1 = 0
        L_0x0035:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r0, (float) r2)
            int r4 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r0, (float) r2)
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r0, (float) r2)
            r5 = 0
        L_0x0044:
            int r6 = r12.length()
            if (r5 >= r6) goto L_0x007e
            java.lang.String r6 = r12.optString(r5)
            android.widget.RadioButton r7 = new android.widget.RadioButton
            r7.<init>(r0)
            r7.setButtonTintList(r1)
            r7.setText(r6)
            if (r1 == 0) goto L_0x005e
            r7.setTextColor(r1)
        L_0x005e:
            r7.setCompoundDrawablePadding(r3)
            r7.setPadding(r3, r4, r3, r4)
            android.text.TextUtils$TruncateAt r6 = android.text.TextUtils.TruncateAt.END
            r7.setEllipsize(r6)
            android.widget.RadioGroup$LayoutParams r6 = new android.widget.RadioGroup$LayoutParams
            r8 = -1
            r9 = -2
            r6.<init>(r8, r9)
            int r8 = r2 / 4
            r6.setMargins(r2, r8, r2, r8)
            r10.a((android.widget.RadioButton) r7)
            r11.addView(r7, r6)
            int r5 = r5 + 1
            goto L_0x0044
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.feedback.bean.a.a(com.mbridge.msdk.widget.FeedbackRadioGroup, com.mbridge.msdk.setting.b$b):void");
    }

    public void b(int i2) {
        this.q = i2;
    }

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new d());
        }
    }

    public void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.e;
        int i2 = 8;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.a);
            feedBackButton.setEnabled(this.a != 0.0f);
            if (this.w != 8) {
                i2 = 0;
            }
            feedBackButton.setVisibility(i2);
            this.e = feedBackButton;
            CampaignEx campaignEx = this.c;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                b();
            }
            feedBackButton.setOnClickListener(new f());
        }
    }

    public void a(int i2, int i3, int i4, int i5, int i6, float f2, String str, String str2, float f3, JSONArray jSONArray) {
        if (i2 > -1) {
            this.y = i2;
        }
        if (i3 > -1) {
            this.z = i3;
        }
        if (i4 > -1) {
            this.x = i4;
        }
        if (i5 > -1) {
            this.h = i5;
        }
        if (f3 > -1.0f) {
            this.g = f3;
        }
        if (jSONArray != null) {
            this.l = jSONArray;
        }
        this.f = str;
        this.f5561b = str2;
        this.a = f2;
        this.s = i6;
        b();
    }
}
