package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;

public class MBSplashClickView extends MBRelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK = 3;
    public final int TYPE_SPLASH_BTN_GO = 2;
    public final int TYPE_SPLASH_BTN_OPEN = 1;
    private final String f = "浏览第三方应用";
    private final String g = "View";
    private final String h = "打开第三方应用";
    private final String i = "Open";
    private final String j = "下载第三方应用";
    private final String k = "Install";
    private final String l = "mbridge_splash_btn_arrow_right";
    private final String m = "mbridge_splash_btn_circle";
    private final String n = "mbridge_splash_btn_finger";
    private final String o = "mbridge_splash_btn_go";
    private final String p = "mbridge_splash_btn_light";
    private final String q = "mbridge_expand_data";
    private String r;
    private int s;
    /* access modifiers changed from: private */
    public ImageView t;
    /* access modifiers changed from: private */
    public ImageView u;
    private final RectF v = new RectF();
    private final Paint w = new Paint();
    private final Paint x = new Paint();

    public MBSplashClickView(Context context) {
        super(context);
        a();
    }

    private void c() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(1000);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        final ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(400);
        scaleAnimation2.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
                MBSplashClickView.this.u.setVisibility(4);
                MBSplashClickView.this.u.postDelayed(new Runnable() {
                    public void run() {
                        MBSplashClickView.this.u.startAnimation(scaleAnimation2);
                    }
                }, 1600);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                MBSplashClickView.this.u.setVisibility(0);
            }
        });
        this.u.setVisibility(4);
        this.t.startAnimation(scaleAnimation);
        this.u.postDelayed(new Runnable() {
            public void run() {
                MBSplashClickView.this.u.startAnimation(scaleAnimation2);
            }
        }, 800);
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        this.t.startAnimation(scaleAnimation);
    }

    private void e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(1000);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(final Animation animation) {
                MBSplashClickView.this.t.setVisibility(4);
                MBSplashClickView.this.t.postDelayed(new Runnable() {
                    public void run() {
                        MBSplashClickView.this.t.startAnimation(animation);
                    }
                }, 2000);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                MBSplashClickView.this.t.setVisibility(0);
            }
        });
        this.t.startAnimation(translateAnimation);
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
        canvas.saveLayer(this.v, this.x, 31);
        canvas.drawRoundRect(this.v, 200.0f, 200.0f, this.x);
        canvas.saveLayer(this.v, this.w, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void initView(String str) {
        this.r = str;
        b();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = this.s;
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
        this.v.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
    }

    private void a() {
        this.w.setAntiAlias(true);
        this.w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.x.setAntiAlias(true);
        this.x.setColor(-1);
    }

    private void b() {
        String str;
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        View a;
        if (!a(this.r)) {
            boolean contains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.r)) {
                this.r = contains ? "浏览第三方应用" : "View";
            }
            this.s = 2;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null || (a = a(viewGroup, "mbridge_expand_data")) == null || !(a instanceof TextView)) {
            str = "";
        } else {
            str = ((TextView) a).getText().toString();
        }
        setBgDrawable(this.s);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.r);
        this.t = new ImageView(getContext());
        int i3 = this.s;
        if (i3 == 2) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 35.0f), t0.a(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = t0.a(getContext(), 10.0f);
        } else if (i3 == 1) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = t0.a(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", c.m().h()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i3 == 3) {
            i2 = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 25.0f), t0.a(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = t0.a(getContext(), 50.0f);
            layoutParams.topMargin = t0.a(getContext(), 18.0f);
            this.u = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(t0.a(getContext(), 30.0f), t0.a(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = t0.a(getContext(), 50.0f);
            layoutParams4.topMargin = t0.a(getContext(), 5.0f);
            this.u.setLayoutParams(layoutParams4);
            this.u.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", c.m().h()));
            addView(this.u);
        } else {
            layoutParams = null;
            i2 = 0;
        }
        this.t.setLayoutParams(layoutParams);
        if (TextUtils.isEmpty(str)) {
            this.t.setImageResource(i2);
        } else {
            a(this.t, str, i2);
        }
        addView(textView);
        addView(this.t);
        invalidate();
    }

    private boolean a(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -672744069:
                if (str.equals("Install")) {
                    c = 0;
                    break;
                }
                break;
            case 2464362:
                if (str.equals("Open")) {
                    c = 1;
                    break;
                }
                break;
            case 2666181:
                if (str.equals("View")) {
                    c = 2;
                    break;
                }
                break;
            case 855294846:
                if (str.equals("下载第三方应用")) {
                    c = 3;
                    break;
                }
                break;
            case 1383132195:
                if (str.equals("打开第三方应用")) {
                    c = 4;
                    break;
                }
                break;
            case 1681333335:
                if (str.equals("浏览第三方应用")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
                this.s = 3;
                break;
            case 1:
            case 4:
                this.s = 1;
                break;
            case 2:
            case 5:
                this.s = 2;
                break;
            default:
                return false;
        }
        return true;
    }

    private void a(final ImageView imageView, String str, final int i2) {
        if (imageView != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    imageView.setBackgroundResource(i2);
                }
                b.a(c.m().d()).a(str, new com.mbridge.msdk.foundation.same.image.c() {
                    public void onFailedLoad(String str, String str2) {
                        ImageView imageView = imageView;
                        if (imageView != null) {
                            imageView.setBackgroundResource(i2);
                        }
                    }

                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (imageView == null) {
                            return;
                        }
                        if (bitmap == null || bitmap.isRecycled()) {
                            imageView.setBackgroundResource(i2);
                            return;
                        }
                        if (MBSplashClickView.this.u != null) {
                            MBSplashClickView mBSplashClickView = MBSplashClickView.this;
                            mBSplashClickView.removeView(mBSplashClickView.u);
                        }
                        imageView.setImageBitmap(bitmap);
                    }
                });
            } catch (Exception e) {
                o0.a("MBSplashClickView", e.getMessage());
                imageView.setBackgroundResource(i2);
            }
        }
    }

    private View a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (viewGroup.getId() == str.hashCode()) {
                        return viewGroup;
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt.getId() == str.hashCode()) {
                            return childAt;
                        }
                        if (childAt instanceof ViewGroup) {
                            a((ViewGroup) childAt, str);
                        }
                    }
                    return null;
                }
            } catch (Exception e) {
                o0.b("MBSplashClickView", e.getMessage());
            }
        }
        return null;
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}
