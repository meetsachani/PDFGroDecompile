package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import org.json.JSONException;
import org.json.JSONObject;

public class MBridgeBTNativeEC extends MBridgeBTNativeECDiff {
    private TextView A;
    private StarLevelView B;
    /* access modifiers changed from: private */
    public boolean C = false;
    /* access modifiers changed from: private */
    public boolean D = false;
    private int E = 0;
    private Runnable F;
    private boolean G = false;
    /* access modifiers changed from: private */
    public View H;
    /* access modifiers changed from: private */
    public String I;
    private k J;
    /* access modifiers changed from: private */
    public WebView K;
    private ViewGroup p;
    private ViewGroup q;
    private RelativeLayout r;
    private ImageView s;
    private RoundImageView t;
    private ImageView u;
    private ImageView v;
    private ImageView w;
    private ImageView x;
    private TextView y;
    private TextView z;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            boolean unused = MBridgeBTNativeEC.this.D = true;
            if (MBridgeBTNativeEC.this.H != null) {
                MBridgeBTNativeEC.this.H.setVisibility(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            if (MBridgeBTNativeEC.this.C) {
                MBridgeBTNativeEC.this.a(1, view.getContext());
                MBridgeBTNativeEC.this.a(view.getX(), view.getY());
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        public void onClick(View view) {
            if (MBridgeBTNativeEC.this.K != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", MBridgeBTNativeEC.this.d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("unitId", MBridgeBTNativeEC.this.I);
                    jSONObject.put("data", jSONObject2);
                    o0.a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(BTBaseView.TAG, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(MBridgeBTNativeEC.this.K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }
    }

    public class d extends com.mbridge.msdk.widget.a {
        public d() {
        }

        public void a(View view) {
            MBridgeBTNativeEC.this.a(0, view.getContext());
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public class e extends com.mbridge.msdk.widget.a {
        public e() {
        }

        public void a(View view) {
            if (!com.mbridge.msdk.util.b.a()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            } else if (MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            }
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public class f extends com.mbridge.msdk.widget.a {
        public f() {
        }

        public void a(View view) {
            if (!com.mbridge.msdk.util.b.a()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            } else if (MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            }
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public MBridgeBTNativeEC(Context context) {
        super(context);
    }

    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            RenderScript create = RenderScript.create(this.a.getApplicationContext());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
            Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createFromBitmap2);
            createFromBitmap2.copyTo(createBitmap);
            bitmap.recycle();
            create.destroy();
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void init(Context context) {
        int c2 = c();
        if (g0.a(c2)) {
            this.h = b(c2);
            b();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.F == null) {
            this.F = new a();
        }
        Runnable runnable = this.F;
        if (runnable != null) {
            postDelayed(runnable, (long) (this.E * 1000));
        }
        if (!this.h && this.K != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("unitId", this.I);
                jSONObject.put("data", jSONObject2);
                o0.a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
            } catch (JSONException e2) {
                o0.a(BTBaseView.TAG, e2.getMessage());
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        }
        if (this.K != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", this.d);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("unitId", this.I);
                jSONObject3.put("data", jSONObject4);
                o0.a(BTBaseView.TAG, "NativeEC Call H5 onEndCardShow " + jSONObject3.toString());
            } catch (JSONException e3) {
                o0.a(BTBaseView.TAG, e3.getMessage());
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.K, "onNativeECShow", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
        }
    }

    public void onDestory() {
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.F;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        int i = configuration.orientation;
        this.g = i;
        if (i == 2) {
            removeView(this.p);
            b((View) this.q);
            return;
        }
        removeView(this.q);
        b((View) this.p);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r7.s.setVisibility(8);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x00da */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0173 A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x018e A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void preLoadData() {
        /*
            r7 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r7.f6050b     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x019d
            boolean r1 = r7.h     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x019d
            int r0 = r0.getCbd()     // Catch:{ all -> 0x0018 }
            r1 = -2
            if (r0 <= r1) goto L_0x001b
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r7.f6050b     // Catch:{ all -> 0x0018 }
            int r0 = r0.getCbd()     // Catch:{ all -> 0x0018 }
            r7.E = r0     // Catch:{ all -> 0x0018 }
            goto L_0x0025
        L_0x0018:
            r0 = move-exception
            goto L_0x0194
        L_0x001b:
            com.mbridge.msdk.videocommon.setting.c r0 = r7.e     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x0025
            int r0 = r0.i()     // Catch:{ all -> 0x0018 }
            r7.E = r0     // Catch:{ all -> 0x0018 }
        L_0x0025:
            com.mbridge.msdk.video.module.listener.impl.e r0 = new com.mbridge.msdk.video.module.listener.impl.e     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.videocommon.view.RoundImageView r1 = r7.t     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = r7.I     // Catch:{ all -> 0x0018 }
            r0.<init>(r1, r2, r3)     // Catch:{ all -> 0x0018 }
            android.content.Context r1 = r7.a     // Catch:{ all -> 0x0018 }
            android.content.Context r1 = r1.getApplicationContext()     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.same.image.b r1 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r1)     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = r2.getImageUrl()     // Catch:{ all -> 0x0018 }
            r1.a(r2, r0)     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.video.module.listener.impl.j r0 = new com.mbridge.msdk.video.module.listener.impl.j     // Catch:{ all -> 0x0018 }
            android.widget.ImageView r1 = r7.u     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0018 }
            android.content.Context r2 = r2.d()     // Catch:{ all -> 0x0018 }
            r3 = 1090519040(0x41000000, float:8.0)
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r3)     // Catch:{ all -> 0x0018 }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x0018 }
            android.content.Context r1 = r7.a     // Catch:{ all -> 0x0018 }
            android.content.Context r1 = r1.getApplicationContext()     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.same.image.b r1 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r1)     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = r2.getIconUrl()     // Catch:{ all -> 0x0018 }
            r1.a(r2, r0)     // Catch:{ all -> 0x0018 }
            android.widget.TextView r0 = r7.y     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getAppName()     // Catch:{ all -> 0x0018 }
            r0.setText(r1)     // Catch:{ all -> 0x0018 }
            android.widget.TextView r0 = r7.z     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getAppDesc()     // Catch:{ all -> 0x0018 }
            r0.setText(r1)     // Catch:{ all -> 0x0018 }
            android.widget.TextView r0 = r7.A     // Catch:{ all -> 0x0018 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0018 }
            r1.<init>()     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f6050b     // Catch:{ all -> 0x0018 }
            int r2 = r2.getNumberRating()     // Catch:{ all -> 0x0018 }
            r1.append(r2)     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0018 }
            r0.setText(r1)     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.videocommon.view.StarLevelView r0 = r7.B     // Catch:{ all -> 0x0018 }
            r0.removeAllViews()     // Catch:{ all -> 0x0018 }
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x00ad
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r7.f6050b     // Catch:{ all -> 0x0018 }
            r7.setChinaCTAData(r0)     // Catch:{ all -> 0x0018 }
        L_0x00ad:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r7.f6050b     // Catch:{ all -> 0x0018 }
            double r0 = r0.getRating()     // Catch:{ all -> 0x0018 }
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x00bb
            r0 = 4617315517961601024(0x4014000000000000, double:5.0)
        L_0x00bb:
            com.mbridge.msdk.videocommon.view.StarLevelView r2 = r7.B     // Catch:{ all -> 0x0018 }
            r2.initScore(r0)     // Catch:{ all -> 0x0018 }
            r0 = 8
            com.mbridge.msdk.videocommon.view.RoundImageView r1 = r7.t     // Catch:{ all -> 0x00da }
            android.graphics.drawable.Drawable r1 = r1.getDrawable()     // Catch:{ all -> 0x00da }
            android.graphics.Bitmap r1 = r7.a((android.graphics.drawable.Drawable) r1)     // Catch:{ all -> 0x00da }
            if (r1 == 0) goto L_0x00df
            android.graphics.Bitmap r1 = r7.blurBitmap(r1)     // Catch:{ all -> 0x00da }
            if (r1 == 0) goto L_0x00df
            android.widget.ImageView r2 = r7.s     // Catch:{ all -> 0x00da }
            r2.setImageBitmap(r1)     // Catch:{ all -> 0x00da }
            goto L_0x00df
        L_0x00da:
            android.widget.ImageView r1 = r7.s     // Catch:{ all -> 0x0018 }
            r1.setVisibility(r0)     // Catch:{ all -> 0x0018 }
        L_0x00df:
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0018 }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0018 }
            r2 = 1
            if (r1 != 0) goto L_0x00fc
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = "alecfc=1"
            boolean r1 = r1.contains(r3)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x00fc
            r7.C = r2     // Catch:{ all -> 0x0018 }
        L_0x00fc:
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0018 }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x0118
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r7.f6050b     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = "wlgo=1"
            boolean r1 = r1.contains(r3)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0118
            r7.G = r2     // Catch:{ all -> 0x0018 }
        L_0x0118:
            java.util.Locale r1 = java.util.Locale.getDefault()     // Catch:{ all -> 0x0018 }
            java.lang.String r1 = r1.getLanguage()     // Catch:{ all -> 0x0018 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = "drawable"
            if (r2 != 0) goto L_0x0150
            java.lang.String r2 = "zh"
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0150
            android.widget.ImageView r1 = r7.v     // Catch:{ all -> 0x0018 }
            android.content.res.Resources r2 = r7.getResources()     // Catch:{ all -> 0x0018 }
            android.content.res.Resources r4 = r7.getResources()     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = "mbridge_reward_flag_cn"
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = r6.h()     // Catch:{ all -> 0x0018 }
            int r3 = r4.getIdentifier(r5, r3, r6)     // Catch:{ all -> 0x0018 }
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)     // Catch:{ all -> 0x0018 }
            r1.setImageDrawable(r2)     // Catch:{ all -> 0x0018 }
            goto L_0x016f
        L_0x0150:
            android.widget.ImageView r1 = r7.v     // Catch:{ all -> 0x0018 }
            android.content.res.Resources r2 = r7.getResources()     // Catch:{ all -> 0x0018 }
            android.content.res.Resources r4 = r7.getResources()     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = "mbridge_reward_flag_en"
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = r6.h()     // Catch:{ all -> 0x0018 }
            int r3 = r4.getIdentifier(r5, r3, r6)     // Catch:{ all -> 0x0018 }
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)     // Catch:{ all -> 0x0018 }
            r1.setImageDrawable(r2)     // Catch:{ all -> 0x0018 }
        L_0x016f:
            boolean r1 = r7.G     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x017e
            android.widget.ImageView r1 = r7.v     // Catch:{ all -> 0x0018 }
            r2 = 4
            r1.setVisibility(r2)     // Catch:{ all -> 0x0018 }
            android.widget.ImageView r1 = r7.x     // Catch:{ all -> 0x0018 }
            r1.setVisibility(r2)     // Catch:{ all -> 0x0018 }
        L_0x017e:
            android.widget.ImageView r2 = r7.w     // Catch:{ all -> 0x0018 }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r7.f6050b     // Catch:{ all -> 0x0018 }
            android.content.Context r4 = r7.a     // Catch:{ all -> 0x0018 }
            r5 = 1
            r6 = 0
            r1 = 2
            com.mbridge.msdk.foundation.tools.t0.a(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0018 }
            boolean r1 = r7.D     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x019d
            android.view.View r1 = r7.H     // Catch:{ all -> 0x0018 }
            r1.setVisibility(r0)     // Catch:{ all -> 0x0018 }
            goto L_0x019d
        L_0x0194:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "BTBaseView"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r1, (java.lang.String) r0)
        L_0x019d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.preLoadData():void");
    }

    public void setCreateWebView(WebView webView) {
        this.K = webView;
    }

    public void setJSCommon(k kVar) {
        this.J = kVar;
    }

    public void setUnitId(String str) {
        this.I = str;
    }

    private void b(View view) {
        if (view == null) {
            init(this.a);
            preLoadData();
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        a(view);
        b();
    }

    private int c() {
        String str;
        if (isLandscape()) {
            str = "mbridge_reward_endcard_native_land";
        } else {
            str = "mbridge_reward_endcard_native_hor";
        }
        return findLayout(str);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001c A[Catch:{ all -> 0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r3, android.content.Context r4) {
        /*
            r2 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0013 }
            r0.<init>()     // Catch:{ JSONException -> 0x0013 }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.j     // Catch:{ JSONException -> 0x0011 }
            org.json.JSONObject r3 = r2.a(r3)     // Catch:{ JSONException -> 0x0011 }
            r0.put(r1, r3)     // Catch:{ JSONException -> 0x0011 }
            goto L_0x0018
        L_0x000f:
            r3 = move-exception
            goto L_0x0037
        L_0x0011:
            r3 = move-exception
            goto L_0x0015
        L_0x0013:
            r3 = move-exception
            r0 = 0
        L_0x0015:
            r3.printStackTrace()     // Catch:{ all -> 0x000f }
        L_0x0018:
            com.mbridge.msdk.video.signal.impl.k r3 = r2.J     // Catch:{ all -> 0x000f }
            if (r3 == 0) goto L_0x0040
            boolean r3 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x000f }
            if (r3 == 0) goto L_0x0027
            com.mbridge.msdk.video.signal.impl.k r3 = r2.J     // Catch:{ all -> 0x000f }
            r2.doChinaJumpClick(r4, r3)     // Catch:{ all -> 0x000f }
        L_0x0027:
            com.mbridge.msdk.video.signal.impl.k r3 = r2.J     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0030
            java.lang.String r4 = r0.toString()     // Catch:{ all -> 0x000f }
            goto L_0x0032
        L_0x0030:
            java.lang.String r4 = ""
        L_0x0032:
            r0 = 1
            r3.click(r0, r4)     // Catch:{ all -> 0x000f }
            goto L_0x0040
        L_0x0037:
            java.lang.String r3 = r3.getMessage()
            java.lang.String r4 = "BTBaseView"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r4, (java.lang.String) r3)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.a(int, android.content.Context):void");
    }

    public MBridgeBTNativeEC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private boolean b(int i) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.f.inflate(i, (ViewGroup) null);
            this.q = viewGroup;
            addView(viewGroup);
            return a((View) this.q);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f.inflate(i, (ViewGroup) null);
        this.p = viewGroup2;
        addView(viewGroup2);
        return a((View) this.p);
    }

    private boolean a(View view) {
        try {
            this.r = (RelativeLayout) view.findViewById(findID("mbridge_native_ec_layout"));
            this.s = (ImageView) view.findViewById(findID("mbridge_iv_adbanner_bg"));
            this.t = (RoundImageView) view.findViewById(findID("mbridge_iv_adbanner"));
            this.u = (ImageView) view.findViewById(findID("mbridge_iv_icon"));
            this.v = (ImageView) view.findViewById(findID("mbridge_iv_flag"));
            this.w = (ImageView) view.findViewById(findID("mbridge_iv_link"));
            this.y = (TextView) view.findViewById(findID("mbridge_tv_apptitle"));
            this.z = (TextView) view.findViewById(findID("mbridge_tv_appdesc"));
            this.A = (TextView) view.findViewById(findID("mbridge_tv_number"));
            this.B = (StarLevelView) view.findViewById(findID("mbridge_sv_starlevel"));
            this.H = view.findViewById(findID("mbridge_iv_close"));
            this.ctaView = view.findViewById(findID("mbridge_tv_cta"));
            this.x = (ImageView) view.findViewById(findID("mbridge_iv_logo"));
            return isNotNULL(this.s, this.t, this.u, this.y, this.z, this.A, this.B, this.H, this.ctaView);
        } catch (Throwable th) {
            o0.b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public void b() {
        if (this.h) {
            this.r.setOnClickListener(new b());
            this.H.setOnClickListener(new c());
            this.ctaView.setOnClickListener(new d());
            this.u.setOnClickListener(new e());
            this.t.setOnClickListener(new f());
        }
    }

    private Bitmap a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            o0.a(BTBaseView.TAG, th.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void a(float f2, float f3) {
        if (this.K != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", BTBaseView.n);
                jSONObject.put("id", this.d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", String.valueOf(f2));
                jSONObject2.put("y", String.valueOf(f3));
                jSONObject.put("data", jSONObject2);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.K, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.component.d.c().a(this.K, "onClicked", this.d);
            }
        }
    }
}
