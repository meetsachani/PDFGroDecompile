package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class MBridgeNativeEndCardView extends MBridgeNativeEndCardViewDiff {
    private LinearLayout A;
    private Runnable B;
    private Runnable C;
    /* access modifiers changed from: private */
    public RelativeLayout D;
    private com.mbridge.msdk.video.signal.factory.b E;
    /* access modifiers changed from: private */
    public boolean F = false;
    /* access modifiers changed from: private */
    public boolean G = false;
    /* access modifiers changed from: private */
    public boolean H = false;
    /* access modifiers changed from: private */
    public boolean I = false;
    private int J = 0;
    /* access modifiers changed from: private */
    public AlphaAnimation K;
    /* access modifiers changed from: private */
    public int L;
    /* access modifiers changed from: private */
    public int M;
    /* access modifiers changed from: private */
    public int N;
    /* access modifiers changed from: private */
    public int O;
    /* access modifiers changed from: private */
    public Bitmap P;
    /* access modifiers changed from: private */
    public View Q;
    private FeedBackButton R;
    private String S;
    private CampaignUnit T;
    private MBShakeView U;
    private com.mbridge.msdk.shake.b V;
    private MBridgeBaitClickView W;
    /* access modifiers changed from: private */
    public boolean a0 = false;
    private int b0 = 1;
    private String c0;
    private ViewGroup m;
    private ViewGroup n;
    private RelativeLayout o;
    /* access modifiers changed from: private */
    public ImageView p;
    /* access modifiers changed from: private */
    public ImageView q;
    private ImageView r;
    private ImageView s;
    private TextView t;
    private ImageView u;
    private ImageView v;
    private TextView w;
    private TextView x;
    private TextView y;
    private LinearLayout z;

    public class a extends com.mbridge.msdk.widget.a {
        public a() {
        }

        public void a(View view) {
            if (MBridgeNativeEndCardView.this.ctaView == null) {
                return;
            }
            if (!com.mbridge.msdk.util.b.a()) {
                MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(0);
            } else if (MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            if (MBridgeNativeEndCardView.this.D != null) {
                CampaignEx campaignEx = MBridgeNativeEndCardView.this.f6106b;
                if (!(campaignEx == null || campaignEx.isDynamicView() || MBridgeNativeEndCardView.this.f6106b.getAdSpaceT() == 2)) {
                    MBridgeNativeEndCardView.this.D.setPadding(MBridgeNativeEndCardView.this.L, MBridgeNativeEndCardView.this.N, MBridgeNativeEndCardView.this.M, MBridgeNativeEndCardView.this.O);
                    MBridgeNativeEndCardView.this.D.startAnimation(MBridgeNativeEndCardView.this.K);
                }
                MBridgeNativeEndCardView.this.D.setVisibility(0);
            }
            if (!(MBridgeNativeEndCardView.this.Q == null || MBridgeNativeEndCardView.this.Q.getVisibility() == 0 || !MBridgeNativeEndCardView.this.G)) {
                MBridgeNativeEndCardView.this.Q.setVisibility(0);
            }
            MBridgeNativeEndCardView.this.f();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        public void a() {
            boolean unused = MBridgeNativeEndCardView.this.I = true;
        }

        public void close() {
            boolean unused = MBridgeNativeEndCardView.this.I = false;
        }

        public void a(String str) {
            boolean unused = MBridgeNativeEndCardView.this.I = false;
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        public void onClick(View view) {
            MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(5);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class e extends com.mbridge.msdk.shake.b {
        public e(int i, int i2) {
            super(i, i2);
        }

        public void a() {
            if ((!com.mbridge.msdk.util.b.a() || !MBridgeNativeEndCardView.this.checkChinaShakeState()) && !MBridgeNativeEndCardView.this.I && MBridgeNativeEndCardView.this.H) {
                MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                mBridgeNativeEndCardView.f = 0.0f;
                mBridgeNativeEndCardView.g = 0.0f;
                mBridgeNativeEndCardView.f6106b.setTriggerClickSource(5);
                MBridgeNativeEndCardView.this.c(4);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        public void onClick(View view) {
            MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        public void run() {
            MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.f6106b.setClickType(1);
            MBridgeNativeEndCardView.this.c(2);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        public void run() {
            MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.f6106b.setClickType(1);
            MBridgeNativeEndCardView.this.c(2);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        public void run() {
            boolean unused = MBridgeNativeEndCardView.this.G = true;
            if (MBridgeNativeEndCardView.this.Q != null) {
                MBridgeNativeEndCardView.this.Q.setVisibility(0);
            }
        }
    }

    public class k implements com.mbridge.msdk.foundation.same.image.c {
        public k() {
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    if (MBridgeNativeEndCardView.this.q != null) {
                        MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                        if (mBridgeNativeEndCardView.h) {
                            mBridgeNativeEndCardView.q.setBackground((Drawable) null);
                        }
                        MBridgeNativeEndCardView.this.q.setImageBitmap(bitmap);
                    }
                    MBridgeNativeEndCardView.this.setBannerBackGroundBlurBimap(bitmap);
                } catch (Throwable unused) {
                    if (MBridgeNativeEndCardView.this.p != null) {
                        MBridgeNativeEndCardView.this.p.setVisibility(4);
                    }
                }
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.feedback.a {
        public l() {
        }

        public void a() {
            boolean unused = MBridgeNativeEndCardView.this.I = true;
        }

        public void close() {
            boolean unused = MBridgeNativeEndCardView.this.I = false;
        }

        public void a(String str) {
            boolean unused = MBridgeNativeEndCardView.this.I = false;
        }
    }

    public class m implements Runnable {
        final /* synthetic */ Bitmap a;

        public class a implements Runnable {
            public a() {
            }

            public void run() {
                MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                if (mBridgeNativeEndCardView.h) {
                    mBridgeNativeEndCardView.p.setBackground((Drawable) null);
                }
                o0.b("async", "执行异步加载图");
                MBridgeNativeEndCardView.this.p.setImageBitmap(MBridgeNativeEndCardView.this.P);
            }
        }

        public m(Bitmap bitmap) {
            this.a = bitmap;
        }

        public void run() {
            MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
            Bitmap unused = mBridgeNativeEndCardView.P = mBridgeNativeEndCardView.blurBitmap(this.a);
            if (MBridgeNativeEndCardView.this.P != null && !MBridgeNativeEndCardView.this.P.isRecycled() && MBridgeNativeEndCardView.this.p != null) {
                MBridgeNativeEndCardView.this.p.post(new a());
            }
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        public void onClick(View view) {
            if (MBridgeNativeEndCardView.this.F) {
                MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(1);
            }
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        public void onClick(View view) {
            if (MBridgeNativeEndCardView.this.h) {
                try {
                    com.mbridge.msdk.video.dynview.moffer.a.a().b();
                } catch (Exception e) {
                    o0.b(MBridgeBaseView.TAG, e.getMessage());
                }
                try {
                    CampaignEx campaignEx = MBridgeNativeEndCardView.this.f6106b;
                    if (campaignEx != null) {
                        String a2 = z0.a(campaignEx.getendcard_url(), "ecid");
                        String a3 = z0.a(MBridgeNativeEndCardView.this.f6106b.getendcard_url(), "mof");
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", "choseFromTwoClose");
                        eVar.a("endcard_id", a2);
                        eVar.a("mof", a3);
                        com.mbridge.msdk.video.module.report.a.a("2000103", MBridgeNativeEndCardView.this.f6106b, eVar);
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar2.a("type", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", MBridgeNativeEndCardView.this.f6106b);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
            MBridgeNativeEndCardView.this.notifyListener.a(104, "");
        }
    }

    public class p extends com.mbridge.msdk.widget.a {
        public p() {
        }

        public void a(View view) {
            MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(1);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class q extends com.mbridge.msdk.widget.a {
        public q() {
        }

        public void a(View view) {
            if (MBridgeNativeEndCardView.this.ctaView == null) {
                return;
            }
            if (!com.mbridge.msdk.util.b.a()) {
                MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(0);
            } else if (MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                MBridgeNativeEndCardView.this.f6106b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(0);
            }
        }
    }

    public MBridgeNativeEndCardView(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public void setBannerBackGroundBlurBimap(Bitmap bitmap) {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new m(bitmap));
        } catch (Exception e2) {
            o0.a(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript create = RenderScript.create(this.a.getApplicationContext());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
            Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
            create2.setRadius(25.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createFromBitmap2);
            createFromBitmap2.copyTo(createBitmap);
            create.destroy();
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean canBackPress() {
        View view = this.Q;
        return view != null && view.getVisibility() == 0;
    }

    public void clearMoreOfferBitmap() {
        CampaignUnit campaignUnit;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView() && (campaignUnit = this.T) != null && campaignUnit.getAds() != null && this.T.getAds().size() > 0) {
            Iterator<CampaignEx> it2 = this.T.getAds().iterator();
            while (it2.hasNext()) {
                CampaignEx next = it2.next();
                if (!TextUtils.isEmpty(next.getIconUrl())) {
                    com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(next.getIconUrl());
                }
            }
        }
    }

    public void init(Context context) {
    }

    public boolean isDyXmlSuccess() {
        return this.a0;
    }

    public void notifyShowListener() {
        this.notifyListener.a(110, "");
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.B == null) {
            this.B = new i();
        }
        Runnable runnable = this.B;
        if (runnable != null) {
            postDelayed(runnable, (long) (this.J * 1000));
            if (!this.H) {
                this.H = true;
            }
            m();
        }
        e();
        g();
        n();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.B;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.C;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        if (this.V != null) {
            com.mbridge.msdk.shake.a.a().b(this.V);
            this.V = null;
        }
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            RelativeLayout relativeLayout = this.D;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            int i2 = configuration.orientation;
            this.d = i2;
            if (i2 == 2) {
                removeView(this.m);
                b((View) this.n);
                return;
            }
            removeView(this.n);
            b((View) this.m);
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.E = bVar;
        try {
            if (this.f6106b != null && this.e) {
                h();
            }
        } catch (Throwable th) {
            o0.a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void release() {
        try {
            removeAllViews();
            AlphaAnimation alphaAnimation = this.K;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            this.B = null;
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setCloseBtnDelay(int i2) {
        this.J = i2;
    }

    public void setLayout() {
        if (this.h) {
            i();
        } else {
            j();
        }
    }

    public void setMoreOfferCampaignUnit(CampaignUnit campaignUnit) {
        MBShakeView mBShakeView;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            this.T = campaignUnit;
            if (campaignUnit != null && campaignUnit.getAds() != null && this.T.getAds().size() > 5 && (mBShakeView = this.U) != null) {
                mBShakeView.setPadding(0, 0, 0, t0.a(getContext(), 5.0f));
            }
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        o0.b(MBridgeBaseView.TAG, "NOTCH NativeEndCard ".concat(String.format("%1s-%2s-%3s-%4s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)})));
        this.L = i2;
        this.M = i3;
        this.N = i4;
        this.O = i5;
        o();
    }

    public void setOnPause() {
        this.H = false;
    }

    public void setOnResume() {
        this.H = true;
    }

    public void setUnitId(String str) {
        this.S = str;
    }

    private void e() {
        int i2;
        MBridgeBaitClickView mBridgeBaitClickView;
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                String str = this.f6106b.getendcard_url();
                if (TextUtils.isEmpty(str)) {
                    str = this.f6106b.getEndScreenUrl();
                }
                String a2 = z0.a(str, "bait_click");
                i2 = Integer.parseInt(a2);
                if (!TextUtils.isEmpty(a2) && i2 != 0 && (mBridgeBaitClickView = this.W) != null) {
                    mBridgeBaitClickView.setVisibility(0);
                    this.W.init(1342177280, i2);
                    if (this.f6106b.getEcTemplateId() == 1302) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(1342177280);
                        gradientDrawable.setStroke(0, -65536);
                        gradientDrawable.setCornerRadius(25.0f);
                        this.W.setBackground(gradientDrawable);
                    }
                    this.W.startAnimation();
                    this.W.setOnClickListener(new f());
                }
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.S);
            com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.S, "_2"), this.f6106b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.S, "_2"), (com.mbridge.msdk.foundation.feedback.a) new c());
            com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
            b2.d(this.S + "_1");
            if (this.R != null) {
                com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.S, "_2"), this.R);
                return;
            }
            return;
        }
        FeedBackButton feedBackButton = this.R;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }

    private void g() {
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                String str = this.f6106b.getendcard_url();
                if (TextUtils.isEmpty(str)) {
                    str = this.f6106b.getEndScreenUrl();
                }
                String a2 = z0.a(str, "shake_show");
                String a3 = z0.a(str, "shake_strength");
                String a4 = z0.a(str, "shake_time");
                if (!TextUtils.isEmpty(a2) && a2.equals("1") && this.U == null) {
                    MBridgeBaitClickView mBridgeBaitClickView = this.W;
                    if (mBridgeBaitClickView != null) {
                        mBridgeBaitClickView.setVisibility(8);
                    }
                    MBShakeView mBShakeView = new MBShakeView(getContext());
                    this.U = mBShakeView;
                    mBShakeView.initView(this.f6106b.getAdCall(), true);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    if (!isLandscape()) {
                        layoutParams.addRule(2, filterFindViewId(this.a0, "mbridge_iv_logo"));
                        layoutParams.addRule(14);
                        this.U.setPadding(0, 0, 0, t0.a(getContext(), 20.0f));
                    } else {
                        layoutParams.addRule(13);
                    }
                    this.U.setLayoutParams(layoutParams);
                    RelativeLayout relativeLayout = this.o;
                    if (relativeLayout != null && relativeLayout.isShown()) {
                        this.o.addView(this.U);
                        TextView textView = this.ctaView;
                        if (textView != null) {
                            textView.setVisibility(4);
                        }
                        this.U.setOnClickListener(new d());
                        int i2 = 10;
                        if (!TextUtils.isEmpty(a3)) {
                            int parseInt = Integer.parseInt(a3);
                            if (parseInt > 0) {
                                i2 = parseInt;
                            }
                        }
                        int i3 = 5000;
                        if (!TextUtils.isEmpty(a4)) {
                            int parseInt2 = Integer.parseInt(a4);
                            if (parseInt2 > 0) {
                                i3 = parseInt2 * 1000;
                            }
                        }
                        this.V = new e(i2, i3);
                        com.mbridge.msdk.shake.a.a().a(this.V);
                    }
                }
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void h() {
        com.mbridge.msdk.foundation.same.image.b.a(this.a.getApplicationContext()).a(this.f6106b.getImageUrl(), new k());
        com.mbridge.msdk.foundation.same.image.b.a(this.a.getApplicationContext()).a(this.f6106b.getIconUrl(), new com.mbridge.msdk.video.module.listener.impl.j(this.r, C5436HISPj7KHQ7.HISPj7KHQ7(8.0f)));
        this.w.setText(this.f6106b.getAppName());
        TextView textView = this.ctaView;
        if (textView != null) {
            textView.setText(this.f6106b.getAdCall());
        }
        TextView textView2 = this.x;
        if (textView2 != null) {
            textView2.setText(this.f6106b.getAppDesc());
        }
        TextView textView3 = this.y;
        if (textView3 != null) {
            textView3.setText(this.f6106b.getNumberRating() + ")");
        }
        this.z.removeAllViews();
        double rating = this.f6106b.getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        LinearLayout linearLayout = this.z;
        if (linearLayout instanceof StarLevelView) {
            ((StarLevelView) linearLayout).initScore(rating);
        }
        LinearLayout linearLayout2 = this.z;
        if (linearLayout2 instanceof MBridgeLevelLayoutView) {
            ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, this.f6106b.getNumberRating());
        }
        LinearLayout linearLayout3 = this.z;
        if (linearLayout3 instanceof MBStarLevelLayoutView) {
            ((MBStarLevelLayoutView) linearLayout3).setRating((int) rating);
        }
        LinearLayout linearLayout4 = this.A;
        if (linearLayout4 != null && (linearLayout4 instanceof MBHeatLevelLayoutView)) {
            ((MBHeatLevelLayoutView) linearLayout4).setHeatCount(this.f6106b.getNumberRating());
        }
        if (!TextUtils.isEmpty(this.f6106b.getendcard_url()) && this.f6106b.getendcard_url().contains("alecfc=1")) {
            this.F = true;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            this.c0 = "AD";
        } else {
            this.s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            this.c0 = "广告";
        }
        if (this.b0 == 0) {
            ImageView imageView = this.s;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            ImageView imageView2 = this.u;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            TextView textView4 = this.t;
            if (textView4 != null) {
                textView4.setVisibility(0);
                this.t.setText(this.c0);
            }
        }
        t0.a(2, this.v, this.f6106b, this.a, true, new l());
        if (!this.G) {
            this.Q.setVisibility(8);
        }
    }

    private void i() {
        String str;
        if (com.mbridge.msdk.util.b.a()) {
            str = "cn_";
        } else {
            str = "en_";
        }
        com.mbridge.msdk.video.dynview.c a2 = new com.mbridge.msdk.video.dynview.wrapper.c().a(getContext(), this.f6106b, this.i, str);
        this.b0 = a2.o();
        com.mbridge.msdk.video.dynview.b.a().a(a2, new j());
    }

    /* access modifiers changed from: private */
    public void j() {
        int k2 = k();
        if (g0.a(k2)) {
            this.e = b(k2);
            l();
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null) {
                campaignEx.setECTemplateRenderSucc(false);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002f, code lost:
        if (r6.j != false) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r6.j != false) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int k() {
        /*
            r6 = this;
            int r0 = r6.k
            java.lang.String r1 = "mbridge_reward_endcard_native_land"
            java.lang.String r2 = "mbridge_reward_endcard_native_half_landscape"
            java.lang.String r3 = "mbridge_reward_endcard_native_hor"
            java.lang.String r4 = "mbridge_reward_endcard_native_half_portrait"
            if (r0 != 0) goto L_0x001f
            boolean r0 = r6.j
            if (r0 == 0) goto L_0x0011
            r3 = r4
        L_0x0011:
            boolean r0 = r6.isLandscape()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r6.j
            if (r0 == 0) goto L_0x0032
        L_0x001b:
            r1 = r2
            goto L_0x0032
        L_0x001d:
            r1 = r3
            goto L_0x0032
        L_0x001f:
            r5 = 1
            if (r0 != r5) goto L_0x0028
            boolean r5 = r6.j
            if (r5 == 0) goto L_0x002a
            r3 = r4
            goto L_0x002a
        L_0x0028:
            java.lang.String r3 = ""
        L_0x002a:
            r4 = 2
            if (r0 != r4) goto L_0x001d
            boolean r0 = r6.j
            if (r0 == 0) goto L_0x0032
            goto L_0x001b
        L_0x0032:
            int r0 = r6.findLayout(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.k():int");
    }

    /* access modifiers changed from: private */
    public void l() {
        d();
        if (!this.e) {
            this.notifyListener.a(104, "");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.K = alphaAnimation;
        alphaAnimation.setDuration(200);
    }

    private void m() {
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                String str = this.f6106b.getendcard_url();
                if (TextUtils.isEmpty(str)) {
                    str = this.f6106b.getEndScreenUrl();
                }
                String a2 = z0.a(str, "alac");
                if (!TextUtils.isEmpty(a2) && a2.equals("1") && this.f6106b.getAutoShowStoreMiniCard() != 1) {
                    postDelayed(new g(), 1000);
                }
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void n() {
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.getAutoShowStoreMiniCard() != 0 && !TextUtils.isEmpty(this.f6106b.getDeepLinkURL())) {
                long showStoreMiniCardDelayTime = (long) this.f6106b.getShowStoreMiniCardDelayTime();
                if (showStoreMiniCardDelayTime == 0) {
                    showStoreMiniCardDelayTime = 1;
                }
                if (this.C == null) {
                    this.C = new h();
                }
                postDelayed(this.C, showStoreMiniCardDelayTime * 1000);
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void o() {
        RelativeLayout relativeLayout;
        if (this.e && (relativeLayout = this.D) != null) {
            relativeLayout.postDelayed(new b(), 200);
        }
    }

    public void d() {
        if (this.e) {
            this.o.setOnClickListener(new n());
            this.Q.setOnClickListener(new o());
            TextView textView = this.ctaView;
            if (textView != null) {
                textView.setOnClickListener(new p());
            }
            this.r.setOnClickListener(new q());
            this.q.setOnClickListener(new a());
        }
    }

    /* access modifiers changed from: private */
    public void c(int i2) {
        JSONObject jSONObject;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.c rewardTemplateMode = this.f6106b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.f() + str;
                }
                com.mbridge.msdk.foundation.same.report.j.a(com.mbridge.msdk.foundation.controller.c.m().d(), "end_card_click", this.f6106b.getCampaignUnitId(), this.f6106b.isBidCampaign(), this.f6106b.getRequestId(), this.f6106b.getRequestIdNotice(), this.f6106b.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(i2));
                if (this.f6106b.getDynamicTempCode() == 5) {
                    jSONObject.put("camp_position", 0);
                }
            } catch (JSONException e3) {
                e = e3;
                e.printStackTrace();
                this.f6106b.setClickTempSource(2);
                this.notifyListener.a(105, jSONObject);
            }
        } catch (JSONException e4) {
            e = e4;
            jSONObject = null;
            e.printStackTrace();
            this.f6106b.setClickTempSource(2);
            this.notifyListener.a(105, jSONObject);
        }
        this.f6106b.setClickTempSource(2);
        this.notifyListener.a(105, jSONObject);
    }

    private void b(View view) {
        if (view == null) {
            setLayout();
            preLoadData(this.E);
        } else {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view);
            a(view);
            d();
        }
        o();
    }

    /* access modifiers changed from: private */
    public boolean a(View view) {
        View view2 = view;
        try {
            this.o = (RelativeLayout) view2.findViewById(filterFindViewId(this.a0, "mbridge_native_ec_layout"));
            this.q = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_adbanner"));
            this.r = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_icon"));
            this.s = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_flag"));
            this.t = (TextView) view2.findViewById(filterFindViewId(this.a0, "mbridge_tv_flag"));
            this.u = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_logo"));
            this.v = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_link"));
            this.w = (TextView) view2.findViewById(filterFindViewId(this.a0, "mbridge_tv_apptitle"));
            this.z = (LinearLayout) view2.findViewById(filterFindViewId(this.a0, "mbridge_sv_starlevel"));
            this.A = (LinearLayout) view2.findViewById(filterFindViewId(this.a0, "mbridge_sv_heat_count_level"));
            this.Q = view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_close"));
            this.ctaView = (TextView) view2.findViewById(filterFindViewId(this.a0, "mbridge_tv_cta"));
            this.R = (FeedBackButton) view2.findViewById(filterFindViewId(this.a0, "mbridge_native_endcard_feed_btn"));
            this.D = (RelativeLayout) view2.findViewById(filterFindViewId(this.a0, "mbridge_native_ec_controller"));
            this.p = (ImageView) view2.findViewById(filterFindViewId(this.a0, "mbridge_iv_adbanner_bg"));
            this.W = (MBridgeBaitClickView) findViewById(filterFindViewId(this.a0, "mbridge_animation_click_view"));
            this.x = (TextView) view2.findViewById(filterFindViewId(this.a0, "mbridge_tv_appdesc"));
            if (this.h) {
                ImageView imageView = this.q;
                if (imageView != null && (imageView instanceof RoundImageView)) {
                    ((RoundImageView) imageView).setBorderRadius(10);
                }
                ImageView imageView2 = this.r;
                if (imageView2 != null && (imageView2 instanceof RoundImageView)) {
                    ((RoundImageView) imageView2).setBorderRadius(10);
                }
                return isNotNULL(this.q, this.r, this.w, this.z, this.Q, this.ctaView);
            }
            TextView textView = (TextView) view2.findViewById(filterFindViewId(this.a0, "mbridge_tv_number"));
            this.y = textView;
            return isNotNULL(this.q, this.r, this.w, this.x, textView, this.z, this.Q, this.ctaView);
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public class j implements com.mbridge.msdk.video.dynview.listener.h {
        public j() {
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                MBridgeNativeEndCardView.this.addView(aVar.b());
                boolean unused = MBridgeNativeEndCardView.this.a0 = aVar.c();
                if (MBridgeNativeEndCardView.this.ctaViewCanGet(aVar.b(), MBridgeNativeEndCardView.this.a0)) {
                    MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView.e = mBridgeNativeEndCardView.a(aVar.b());
                    MBridgeNativeEndCardView.this.l();
                } else {
                    boolean unused2 = MBridgeNativeEndCardView.this.a0 = false;
                    MBridgeNativeEndCardView mBridgeNativeEndCardView2 = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView2.h = false;
                    mBridgeNativeEndCardView2.j();
                }
                MBridgeNativeEndCardView mBridgeNativeEndCardView3 = MBridgeNativeEndCardView.this;
                CampaignEx campaignEx = mBridgeNativeEndCardView3.f6106b;
                if (campaignEx != null) {
                    campaignEx.setECTemplateRenderSucc(mBridgeNativeEndCardView3.a0);
                }
            }
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            o0.b(MBridgeBaseView.TAG, "errorMsg:" + aVar.c());
        }
    }

    private boolean b(int i2) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.c.inflate(i2, (ViewGroup) null);
            this.n = viewGroup;
            addView(viewGroup);
            return a((View) this.n);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.c.inflate(i2, (ViewGroup) null);
        this.m = viewGroup2;
        addView(viewGroup2);
        return a((View) this.m);
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet, boolean z2, int i2, boolean z3, int i3, int i4) {
        super(context, attributeSet, z2, i2, z3, i3, i4);
    }
}
