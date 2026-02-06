package com.mbridge.msdk.splash.view.nativeview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.t0;

public class MBSplashClickView extends RelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK = 3;
    public final int TYPE_SPLASH_BTN_GO = 2;
    public final int TYPE_SPLASH_BTN_OPEN = 1;
    private final String a = "浏览第三方应用";

    /* renamed from: b  reason: collision with root package name */
    private final String f5895b = "View";
    private final String c = "打开第三方应用";
    private final String d = "Open";
    private final String e = "下载第三方应用";
    private final String f = "Install";
    private final String g = "mbridge_splash_btn_arrow_right";
    private final String h = "mbridge_splash_btn_circle";
    private final String i = "mbridge_splash_btn_finger";
    private final String j = "mbridge_splash_btn_go";
    private final String k = "mbridge_splash_btn_light";
    private String l;
    private int m;
    /* access modifiers changed from: private */
    public ImageView n;
    /* access modifiers changed from: private */
    public ImageView o;
    private final RectF p = new RectF();
    private final Paint q = new Paint();
    private final Paint r = new Paint();

    public class a implements Animation.AnimationListener {
        final /* synthetic */ ScaleAnimation a;

        /* renamed from: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView$a$a  reason: collision with other inner class name */
        public class C0233a implements Runnable {
            public C0233a() {
            }

            public void run() {
                MBSplashClickView.this.o.startAnimation(a.this.a);
            }
        }

        public a(ScaleAnimation scaleAnimation) {
            this.a = scaleAnimation;
        }

        public void onAnimationEnd(Animation animation) {
            MBSplashClickView.this.o.setVisibility(4);
            MBSplashClickView.this.o.postDelayed(new C0233a(), 700);
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
            MBSplashClickView.this.o.setVisibility(0);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ ScaleAnimation a;

        public b(ScaleAnimation scaleAnimation) {
            this.a = scaleAnimation;
        }

        public void run() {
            MBSplashClickView.this.o.startAnimation(this.a);
        }
    }

    public class c implements Animation.AnimationListener {

        public class a implements Runnable {
            final /* synthetic */ Animation a;

            public a(Animation animation) {
                this.a = animation;
            }

            public void run() {
                MBSplashClickView.this.n.startAnimation(this.a);
            }
        }

        public c() {
        }

        public void onAnimationEnd(Animation animation) {
            MBSplashClickView.this.n.setVisibility(4);
            MBSplashClickView.this.n.postDelayed(new a(animation), 2000);
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
            MBSplashClickView.this.n.setVisibility(0);
        }
    }

    public MBSplashClickView(Context context) {
        super(context);
        a();
    }

    private void c() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(400);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(200);
        scaleAnimation2.setAnimationListener(new a(scaleAnimation2));
        this.o.setVisibility(4);
        this.n.startAnimation(scaleAnimation);
        this.o.postDelayed(new b(scaleAnimation2), 500);
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        this.n.startAnimation(scaleAnimation);
    }

    private void e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(1000);
        translateAnimation.setAnimationListener(new c());
        this.n.startAnimation(translateAnimation);
    }

    private void setBgDrawable(int i2) {
        int parseColor = Color.parseColor("#666666");
        int parseColor2 = Color.parseColor("#8FC31F");
        int parseColor3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i2 == 2) {
            gradientDrawable.setColor(parseColor2);
        } else {
            gradientDrawable.setColor(parseColor3);
            gradientDrawable.setStroke(2, parseColor);
        }
        gradientDrawable.setCornerRadius((float) 200);
        setBackground(gradientDrawable);
    }

    public void draw(Canvas canvas) {
        canvas.saveLayer(this.p, this.r, 31);
        canvas.drawRoundRect(this.p, 200.0f, 200.0f, this.r);
        canvas.saveLayer(this.p, this.q, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void initView(String str) {
        this.l = str;
        b();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = this.m;
        if (i2 == 2) {
            d();
        } else if (i2 == 1) {
            e();
        } else if (i2 == 3) {
            c();
        }
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.p.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
    }

    private void a() {
        this.q.setAntiAlias(true);
        this.q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.r.setAntiAlias(true);
        this.r.setColor(-1);
    }

    private void b() {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        if (!a(this.l)) {
            boolean contains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.l)) {
                this.l = contains ? "浏览第三方应用" : "View";
            }
            this.m = 2;
        }
        setBgDrawable(this.m);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.l);
        this.n = new ImageView(getContext());
        int i3 = this.m;
        if (i3 == 2) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 35.0f), t0.a(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = t0.a(getContext(), 10.0f);
        } else if (i3 == 1) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = t0.a(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i3 == 3) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 25.0f), t0.a(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = t0.a(getContext(), 50.0f);
            layoutParams.topMargin = t0.a(getContext(), 18.0f);
            this.o = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(t0.a(getContext(), 30.0f), t0.a(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = t0.a(getContext(), 50.0f);
            layoutParams4.topMargin = t0.a(getContext(), 5.0f);
            this.o.setLayoutParams(layoutParams4);
            this.o.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            addView(this.o);
        } else {
            layoutParams = null;
            i2 = 0;
        }
        this.n.setLayoutParams(layoutParams);
        this.n.setImageResource(i2);
        addView(textView);
        addView(this.n);
        invalidate();
    }

    private boolean a(String str) {
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -672744069:
                if (str.equals("Install")) {
                    c2 = 0;
                    break;
                }
                break;
            case 2464362:
                if (str.equals("Open")) {
                    c2 = 1;
                    break;
                }
                break;
            case 2666181:
                if (str.equals("View")) {
                    c2 = 2;
                    break;
                }
                break;
            case 855294846:
                if (str.equals("下载第三方应用")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1383132195:
                if (str.equals("打开第三方应用")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1681333335:
                if (str.equals("浏览第三方应用")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 3:
                this.m = 3;
                break;
            case 1:
            case 4:
                this.m = 1;
                break;
            case 2:
            case 5:
                this.m = 2;
                break;
            default:
                return false;
        }
        return true;
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }
}
