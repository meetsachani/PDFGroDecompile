package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;

public class MBridgeBaitClickView extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;
    /* access modifiers changed from: private */
    public MBridgeDyImageView a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public MBridgeDyImageView f5471b;
    private TextView c;
    private String d = "";
    private String e = "";
    private String f = "Click now for details";
    private int g = 1;
    private int h = 1342177280;
    /* access modifiers changed from: private */
    public Animation i;
    private Animation j;
    private Animation k;
    private Animation l;

    public MBridgeBaitClickView(@NonNull Context context) {
        super(context);
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.i = scaleAnimation;
        scaleAnimation.setDuration(500);
        this.i.setRepeatCount(-1);
        this.i.setRepeatMode(2);
        MBridgeDyImageView mBridgeDyImageView = this.a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.i);
        }
    }

    private void e() {
        MBridgeDyImageView mBridgeDyImageView = this.f5471b;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.setVisibility(4);
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.i = scaleAnimation;
        scaleAnimation.setDuration(500);
        this.i.setRepeatCount(1);
        this.i.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation2;
        scaleAnimation2.setDuration(1000);
        this.j.setRepeatCount(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(1000);
        this.k.setRepeatCount(0);
        final AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        this.j.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
                if (MBridgeBaitClickView.this.f5471b != null) {
                    MBridgeBaitClickView.this.f5471b.setVisibility(4);
                }
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                if (MBridgeBaitClickView.this.f5471b != null) {
                    MBridgeBaitClickView.this.f5471b.setVisibility(0);
                }
            }
        });
        this.i.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() {
                    public void run() {
                        if (MBridgeBaitClickView.this.a != null) {
                            MBridgeBaitClickView.this.a.startAnimation(MBridgeBaitClickView.this.i);
                        }
                    }
                }, 1000);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() {
                    public void run() {
                        if (MBridgeBaitClickView.this.f5471b != null) {
                            MBridgeBaitClickView.this.f5471b.startAnimation(animationSet);
                        }
                    }
                }, 550);
            }
        });
        MBridgeDyImageView mBridgeDyImageView2 = this.a;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(this.i);
        }
    }

    private void getDefaultClickText() {
        try {
            this.f = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh") ? "点击查看详情" : "Click now for details";
        } catch (Throwable th) {
            o0.b("MBridgeAnimationClickView", th.getMessage());
        }
    }

    public void init(int i2) {
        this.g = i2;
        init();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        Animation animation = this.i;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.j;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.k;
        if (animation3 != null) {
            animation3.cancel();
        }
        Animation animation4 = this.l;
        if (animation4 != null) {
            animation4.cancel();
        }
    }

    public void startAnimation() {
        int i2 = this.g;
        if (i2 == 2) {
            this.f5471b.setVisibility(4);
            d();
        } else if (i2 == 3) {
            e();
        } else if (i2 == 4) {
            this.f5471b.setVisibility(4);
            a();
        } else if (i2 != 5) {
            b();
        } else {
            c();
        }
    }

    private void a() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.i = scaleAnimation;
        scaleAnimation.setDuration(200);
        this.i.setRepeatCount(1);
        this.i.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() {
                    public void run() {
                        if (MBridgeBaitClickView.this.a != null) {
                            MBridgeBaitClickView.this.a.startAnimation(MBridgeBaitClickView.this.i);
                        }
                    }
                }, 1000);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        MBridgeDyImageView mBridgeDyImageView = this.a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.i);
        }
    }

    private void b() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.i = scaleAnimation;
        scaleAnimation.setDuration(200);
        this.i.setRepeatCount(-1);
        this.i.setRepeatMode(2);
        MBridgeDyImageView mBridgeDyImageView = this.a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.i);
        }
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation2;
        scaleAnimation2.setDuration(400);
        this.j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.3f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(400);
        this.k.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        MBridgeDyImageView mBridgeDyImageView2 = this.f5471b;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(animationSet);
        }
    }

    private void c() {
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.l = rotateAnimation;
        rotateAnimation.setDuration(300);
        this.l.setRepeatMode(2);
        this.l.setRepeatCount(-1);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation;
        scaleAnimation.setDuration(600);
        this.j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(600);
        this.k.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        MBridgeDyImageView mBridgeDyImageView = this.a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.l);
        }
        MBridgeDyImageView mBridgeDyImageView2 = this.f5471b;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(animationSet);
        }
    }

    public void init(int i2, int i3) {
        this.h = i2;
        this.g = i3;
        init();
    }

    public void init(int i2, int i3, String str, String str2, String str3) {
        this.h = i2;
        this.g = i3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        init();
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void init() {
        try {
            setBackgroundColor(this.h);
            getDefaultClickText();
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            int a2 = t0.a(getContext(), 55.0f);
            int a3 = t0.a(getContext(), 33.0f);
            this.f5471b = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a2, a2);
            layoutParams.setMargins(a3, a3, 0, 0);
            this.f5471b.setLayoutParams(layoutParams);
            final int a4 = g0.a(getContext(), "mbridge_icon_click_circle", "drawable");
            if (TextUtils.isEmpty(this.e)) {
                this.f5471b.setImageResource(a4);
            } else {
                b.a(c.m().d()).a(this.d, new com.mbridge.msdk.foundation.same.image.c() {
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f5471b.setImageResource(a4);
                    }

                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (!bitmap.isRecycled()) {
                            MBridgeBaitClickView.this.f5471b.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            int a5 = t0.a(getContext(), 108.0f);
            int a6 = t0.a(getContext(), 35.0f);
            int a7 = t0.a(getContext(), 43.0f);
            this.a = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(a5, a5);
            layoutParams2.setMargins(a6, a7, 0, 0);
            this.a.setLayoutParams(layoutParams2);
            final int a8 = g0.a(getContext(), "mbridge_icon_click_hand", "drawable");
            if (TextUtils.isEmpty(this.d)) {
                this.a.setImageResource(a8);
            } else {
                b.a(c.m().d()).a(this.d, new com.mbridge.msdk.foundation.same.image.c() {
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.a.setImageResource(a8);
                    }

                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (!bitmap.isRecycled()) {
                            MBridgeBaitClickView.this.a.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            relativeLayout.addView(this.f5471b);
            relativeLayout.addView(this.a);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            linearLayout.setLayoutParams(layoutParams3);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(relativeLayout);
            this.c = new TextView(getContext());
            this.c.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.c.setText(this.f);
            this.c.setTextColor(-1);
            this.c.setGravity(14);
            linearLayout.addView(this.c);
            addView(linearLayout);
        } catch (Throwable th) {
            o0.b("MBridgeAnimationClickView", th.getMessage());
        }
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }
}
