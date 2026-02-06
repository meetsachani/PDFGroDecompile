package com.mbridge.msdk.video.dynview.wrapper;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.video.dynview.c;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.util.Map;

public class b {
    private String a = "mbridge_top_play_bg";

    /* renamed from: b  reason: collision with root package name */
    private String f6105b = "mbridge_top_finger_bg";
    private String c = "mbridge_bottom_play_bg";
    private String d = "mbridge_bottom_finger_bg";
    private String e = "mbridge_tv_count";
    private String f = "mbridge_sound_switch";
    private String g = "mbridge_top_control";
    private String h = "mbridge_tv_title";
    private String i = "mbridge_tv_desc";
    private String j = "mbridge_tv_install";
    private String k = "mbridge_sv_starlevel";
    private String l = "mbridge_sv_heat_count_level";
    private String m = "mbridge_tv_cta";
    private String n = "mbridge_native_ec_controller";
    private String o = "mbridge_reward_shape_choice_rl";
    private String p = "#FFFFFF";
    private String q = "#FF000000";
    private String r = "#40000000";
    private String s = "#CAEF79";
    private String t = "#2196F3";
    private String u = "#402196F3";
    private String v = "#8FC31F";
    private String w = "#03A9F4";
    private String x = "#FF89C120";
    private String y = "#FF2BAE5D";
    private boolean z = false;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public void a(View view, c cVar) {
    }

    public void b(View view, c cVar) {
        Context context;
        int i2;
        if (view != null && cVar != null && (context = view.getContext()) != null) {
            if (cVar.h() == 1) {
                view.setBackground(context.getResources().getDrawable(g0.a(context, this.o, "drawable")));
                TextView textView = (TextView) view.findViewById(b(this.h));
                if (textView != null) {
                    textView.setTextColor(Color.parseColor(this.q));
                }
                TextView textView2 = (TextView) view.findViewById(b(this.i));
                if (textView2 != null) {
                    textView2.setTextColor(Color.parseColor(this.q));
                }
                i2 = t0.a(context, 2.0f);
            } else {
                i2 = t0.a(context, 10.0f);
                view.getBackground().setAlpha(100);
            }
            int a2 = t0.a(context, 8.0f);
            View findViewById = view.findViewById(b(this.j));
            if (findViewById != null) {
                if (cVar.i() != null && (cVar.i() instanceof MBridgeClickCTAView)) {
                    ((MBridgeClickCTAView) cVar.i()).setObjectAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(findViewById));
                }
                if (findViewById instanceof TextView) {
                    TextView textView3 = (TextView) findViewById;
                    textView3.setTextColor(Color.parseColor(this.p));
                    textView3.setTextSize(15.0f);
                    String str = this.v;
                    String str2 = this.s;
                    com.mbridge.msdk.video.dynview.util.drawable.a.a(textView3, 1.0f, 5.0f, str2, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
            }
            if (view.getLayoutParams() == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(i2, i2, i2, a2);
                layoutParams.height = t0.a(context, 60.0f);
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public void a(View view, Map<String, Object> map) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        if (view != null && (view instanceof MBridgeFramLayout)) {
            MBridgeFramLayout mBridgeFramLayout = (MBridgeFramLayout) view;
            AnimatorSet animatorSet = new AnimatorSet();
            if (view.getContext() != null) {
                if (map != null && map.containsKey("is_dy_success")) {
                    this.z = ((Boolean) map.get("is_dy_success")).booleanValue();
                }
                if (this.z) {
                    imageView = (ImageView) view.findViewById(a(this.a));
                    imageView4 = (ImageView) view.findViewById(a(this.f6105b));
                    imageView3 = (ImageView) view.findViewById(a(this.c));
                    imageView2 = (ImageView) view.findViewById(a(this.d));
                } else {
                    imageView = (ImageView) view.findViewById(b(this.a));
                    imageView4 = (ImageView) view.findViewById(b(this.f6105b));
                    imageView3 = (ImageView) view.findViewById(b(this.c));
                    imageView2 = (ImageView) view.findViewById(b(this.d));
                }
                ObjectAnimator objectAnimator = null;
                ObjectAnimator b2 = imageView != null ? new com.mbridge.msdk.video.dynview.ui.b().b(imageView) : null;
                ObjectAnimator c2 = imageView4 != null ? new com.mbridge.msdk.video.dynview.ui.b().c(imageView4) : null;
                ObjectAnimator b3 = imageView3 != null ? new com.mbridge.msdk.video.dynview.ui.b().b(imageView3) : null;
                if (imageView2 != null) {
                    objectAnimator = new com.mbridge.msdk.video.dynview.ui.b().c(imageView2);
                }
                if (b2 != null && b3 != null && c2 != null && objectAnimator != null) {
                    animatorSet.playTogether(new Animator[]{b2, b3, c2, objectAnimator});
                    mBridgeFramLayout.setAnimatorSet(animatorSet);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.view.View r9, com.mbridge.msdk.video.dynview.c r10, java.util.Map<java.lang.String, java.lang.Object> r11) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x0007
            android.content.Context r0 = r9.getContext()
            goto L_0x0008
        L_0x0007:
            r0 = 0
        L_0x0008:
            if (r0 == 0) goto L_0x012e
            if (r10 != 0) goto L_0x000e
            goto L_0x012e
        L_0x000e:
            java.lang.String r1 = "mbridge_reward_click_tv"
            if (r11 == 0) goto L_0x0056
            java.lang.String r2 = "is_dy_success"
            boolean r3 = r11.containsKey(r2)
            if (r3 == 0) goto L_0x0056
            java.lang.Object r11 = r11.get(r2)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r8.z = r11
            if (r11 == 0) goto L_0x003f
            java.lang.String r11 = r8.e
            int r11 = r8.a((java.lang.String) r11)
            android.view.View r11 = r9.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            int r1 = r8.a((java.lang.String) r1)
            android.view.View r1 = r9.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            goto L_0x006c
        L_0x003f:
            java.lang.String r11 = r8.e
            int r11 = r8.b(r11)
            android.view.View r11 = r9.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            int r1 = r8.b(r1)
            android.view.View r1 = r9.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            goto L_0x006c
        L_0x0056:
            java.lang.String r11 = r8.e
            int r11 = r8.b(r11)
            android.view.View r11 = r9.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            int r1 = r8.b(r1)
            android.view.View r1 = r9.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
        L_0x006c:
            if (r11 == 0) goto L_0x0087
            java.lang.String r2 = "mbridge_reward_shape_progress"
            java.lang.String r3 = "drawable"
            int r0 = com.mbridge.msdk.foundation.tools.g0.a(r0, r2, r3)
            r11.setBackgroundResource(r0)
            java.lang.String r0 = r8.p
            int r0 = android.graphics.Color.parseColor(r0)
            r11.setTextColor(r0)
            r0 = 1093664768(0x41300000, float:11.0)
            r11.setTextSize(r0)
        L_0x0087:
            if (r1 == 0) goto L_0x00b4
            r11 = 1101004800(0x41a00000, float:20.0)
            r1.setTextSize(r11)
            boolean r11 = r1 instanceof com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView
            if (r11 == 0) goto L_0x00a1
            com.mbridge.msdk.video.dynview.ui.b r11 = new com.mbridge.msdk.video.dynview.ui.b
            r11.<init>()
            android.animation.ObjectAnimator r11 = r11.a(r1)
            r0 = r1
            com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView r0 = (com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView) r0
            r0.setObjectAnimator(r11)
        L_0x00a1:
            boolean r11 = r1 instanceof com.mbridge.msdk.dycreator.baseview.MBTextView
            if (r11 == 0) goto L_0x00b4
            com.mbridge.msdk.video.dynview.ui.b r11 = new com.mbridge.msdk.video.dynview.ui.b
            r11.<init>()
            android.animation.ObjectAnimator r11 = r11.a(r1)
            r0 = r1
            com.mbridge.msdk.dycreator.baseview.MBTextView r0 = (com.mbridge.msdk.dycreator.baseview.MBTextView) r0
            r0.setAnimator(r11)
        L_0x00b4:
            java.lang.String r11 = r8.q
            java.lang.String r0 = r8.s
            int r2 = r10.l()
            r3 = 302(0x12e, float:4.23E-43)
            r4 = 1092616192(0x41200000, float:10.0)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r2 == r3) goto L_0x00f0
            r3 = 802(0x322, float:1.124E-42)
            if (r2 == r3) goto L_0x00e1
            r3 = 5002010(0x4c531a, float:7.009309E-39)
            if (r2 == r3) goto L_0x00d8
            java.lang.String r2 = r8.v
            java.lang.String r3 = r8.s
            r4 = 1084227584(0x40a00000, float:5.0)
        L_0x00d3:
            r7 = r5
            r5 = r0
            r0 = r2
            r2 = r7
            goto L_0x00f9
        L_0x00d8:
            java.lang.String r2 = r8.v
            java.lang.String r11 = r8.p
            r0 = r2
            r3 = r0
            r2 = r5
            r5 = r3
            goto L_0x00f9
        L_0x00e1:
            java.lang.String r2 = r8.p
            java.lang.String r11 = r8.q
            java.lang.String r0 = r8.r
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1103626240(0x41c80000, float:25.0)
            r5 = r0
            r0 = r2
            r2 = r3
            r3 = r0
            goto L_0x00f9
        L_0x00f0:
            java.lang.String r2 = r8.t
            java.lang.String r3 = r8.w
            java.lang.String r11 = r8.p
            java.lang.String r0 = r8.u
            goto L_0x00d3
        L_0x00f9:
            if (r1 == 0) goto L_0x010e
            int r11 = android.graphics.Color.parseColor(r11)
            r1.setTextColor(r11)
            java.lang.String[] r11 = new java.lang.String[]{r0, r3}
            android.graphics.drawable.GradientDrawable$Orientation r6 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            r3 = r4
            r4 = r5
            r5 = r11
            com.mbridge.msdk.video.dynview.util.drawable.a.a(r1, r2, r3, r4, r5, r6)
        L_0x010e:
            android.view.View r11 = r10.i()
            if (r11 == 0) goto L_0x012b
            android.view.View r11 = r10.i()
            android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r11 = (android.widget.RelativeLayout.LayoutParams) r11
            if (r11 == 0) goto L_0x012b
            r0 = 0
            r11.setMargins(r0, r0, r0, r0)
            android.view.View r10 = r10.i()
            r10.setLayoutParams(r11)
        L_0x012b:
            r8.a((android.view.View) r9)
        L_0x012e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.wrapper.b.a(android.view.View, com.mbridge.msdk.video.dynview.c, java.util.Map):void");
    }

    public void b(View view, c cVar, Map<String, Object> map) {
        LinearLayout linearLayout;
        View findViewById;
        if (view != null && cVar != null) {
            Context context = view.getContext();
            if (context != null) {
                if (map != null && map.containsKey("is_dy_success")) {
                    this.z = ((Boolean) map.get("is_dy_success")).booleanValue();
                }
                if (this.z) {
                    linearLayout = (LinearLayout) view.findViewById(a(this.k));
                    findViewById = view.findViewById(a(this.m));
                } else {
                    linearLayout = (LinearLayout) view.findViewById(b(this.k));
                    findViewById = view.findViewById(b(this.m));
                }
                View view2 = findViewById;
                if (linearLayout != null && (linearLayout instanceof MBridgeLevelLayoutView)) {
                    if (cVar.h() == 1) {
                        linearLayout.setOrientation(1);
                    } else {
                        linearLayout.setOrientation(0);
                    }
                }
                if (linearLayout != null && (linearLayout instanceof MBStarLevelLayoutView)) {
                    linearLayout.setOrientation(0);
                }
                a(context, view, cVar);
                if (view2 != null) {
                    if (view2 instanceof TextView) {
                        TextView textView = (TextView) view2;
                        textView.setTextColor(Color.parseColor(this.p));
                        textView.setTextSize(22.0f);
                        com.mbridge.msdk.video.dynview.util.drawable.a.a(view2, 1.0f, (float) (cVar.l() == 1302 ? 25 : 5), this.s, new String[]{this.x, this.y}, GradientDrawable.Orientation.LEFT_RIGHT);
                    }
                    try {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(new Animator[]{new com.mbridge.msdk.video.dynview.ui.b().a(view2)});
                        animatorSet.addListener(new a());
                        if (view instanceof MBFrameLayout) {
                            ((MBFrameLayout) view).setAnimator(animatorSet);
                        }
                        if (view instanceof MBridgeFramLayout) {
                            ((MBridgeFramLayout) view).setAnimatorSet(animatorSet);
                        }
                        if (view instanceof MBridgeRelativeLayout) {
                            ((MBridgeRelativeLayout) view).setAnimatorSet(animatorSet);
                        }
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
            new com.mbridge.msdk.video.dynview.ui.b().a(view, 500);
        }
    }

    public int b(String str) {
        return g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "id");
    }

    private void a(View view) {
        RelativeLayout relativeLayout;
        if (this.z) {
            relativeLayout = (RelativeLayout) view.findViewById(a(this.g));
        } else {
            relativeLayout = (RelativeLayout) view.findViewById(b(this.g));
        }
        if (relativeLayout == null) {
            return;
        }
        if (com.mbridge.msdk.video.dynview.constant.a.a != 0 || com.mbridge.msdk.video.dynview.constant.a.f6063b != 0 || com.mbridge.msdk.video.dynview.constant.a.c != 0 || com.mbridge.msdk.video.dynview.constant.a.d != 0) {
            relativeLayout.setVisibility(4);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
            alphaAnimation.setDuration(200);
            relativeLayout.startAnimation(alphaAnimation);
            relativeLayout.setVisibility(0);
        }
    }

    private void a(Context context, View view, c cVar) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(b(this.n));
        if (relativeLayout != null) {
            if (relativeLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams.setMargins(layoutParams.leftMargin + com.mbridge.msdk.video.dynview.constant.a.a, layoutParams.topMargin + com.mbridge.msdk.video.dynview.constant.a.c, layoutParams.rightMargin + com.mbridge.msdk.video.dynview.constant.a.f6063b, layoutParams.bottomMargin + com.mbridge.msdk.video.dynview.constant.a.d);
                relativeLayout.setLayoutParams(layoutParams);
            }
            if (relativeLayout.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams2.setMargins(layoutParams2.leftMargin + com.mbridge.msdk.video.dynview.constant.a.a, layoutParams2.topMargin + com.mbridge.msdk.video.dynview.constant.a.c, layoutParams2.rightMargin + com.mbridge.msdk.video.dynview.constant.a.f6063b, layoutParams2.bottomMargin + com.mbridge.msdk.video.dynview.constant.a.d);
                relativeLayout.setLayoutParams(layoutParams2);
            }
        }
    }

    public int a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.hashCode();
        }
        return -1;
    }
}
