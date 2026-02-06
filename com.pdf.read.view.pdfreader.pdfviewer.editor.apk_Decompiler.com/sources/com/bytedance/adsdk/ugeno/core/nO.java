package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.core.Is;
import java.util.ArrayList;
import java.util.List;

public class nO {
    /* access modifiers changed from: private */
    public View EM;
    private AnimatorSet Eq = new AnimatorSet();
    Paint Is;
    private String bTR;
    private int eV;
    private int rJU;
    private Is vDE;

    public nO(View view, Is is) {
        this.EM = view;
        this.vDE = is;
        Paint paint = new Paint();
        this.Is = paint;
        paint.setAntiAlias(true);
    }

    public void vDE() {
        AnimatorSet animatorSet = this.Eq;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void Is() {
        ArrayList arrayList = new ArrayList();
        List<Is.C0038Is> Eq2 = this.vDE.Eq();
        if (Eq2 != null && Eq2.size() > 0) {
            for (Is.C0038Is next : Eq2) {
                if (next != null) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    objectAnimator.setDuration(next.Is());
                    if (TextUtils.equals(next.eV(), "translateX")) {
                        objectAnimator.setPropertyName("translationX");
                    } else if (TextUtils.equals(next.eV(), "translateY")) {
                        objectAnimator.setPropertyName("translationY");
                    } else {
                        objectAnimator.setPropertyName(next.eV());
                    }
                    objectAnimator.setStartDelay(next.EM());
                    objectAnimator.setTarget(this.EM);
                    if (TextUtils.equals(next.eV(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        objectAnimator.setIntValues(new int[]{(int) next.rJU(), (int) next.bTR()});
                        Log.d("UGenAnimation", "playAnimation: from = " + next.rJU() + "; to=" + next.bTR());
                    } else {
                        objectAnimator.setFloatValues(new float[]{next.rJU(), next.bTR()});
                    }
                    int vDE2 = (int) this.vDE.vDE();
                    if (vDE2 != 0) {
                        objectAnimator.setRepeatCount(vDE2);
                    } else {
                        objectAnimator.setRepeatCount((int) next.vDE());
                    }
                    if (TextUtils.equals(next.eV(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        objectAnimator.setEvaluator(new ArgbEvaluator());
                    }
                    String rJU2 = this.vDE.rJU();
                    if (TextUtils.isEmpty(rJU2)) {
                        rJU2 = next.Eq();
                    }
                    if (TextUtils.equals(rJU2, "reverse")) {
                        objectAnimator.setRepeatMode(2);
                    } else {
                        objectAnimator.setRepeatMode(1);
                    }
                    if (next.Da() != null && next.Da().length > 0) {
                        objectAnimator.setFloatValues(next.Da());
                    }
                    if (TextUtils.equals(next.eV(), "rotationX")) {
                        this.EM.post(new Runnable() {
                            public void run() {
                                nO.this.EM.setPivotX(((float) nO.this.EM.getWidth()) / 2.0f);
                                nO.this.EM.setPivotY((float) nO.this.EM.getHeight());
                            }
                        });
                    }
                    if (TextUtils.equals(next.eV(), "ripple")) {
                        this.bTR = next.nO();
                    }
                    String VH = next.VH();
                    VH.getClass();
                    char c = 65535;
                    switch (VH.hashCode()) {
                        case -1354466595:
                            if (VH.equals("accelerate")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1263948740:
                            if (VH.equals("decelerate")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -1102672091:
                            if (VH.equals("linear")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 475910905:
                            if (VH.equals("accelerateDecelerate")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 1312628413:
                            if (VH.equals("standard")) {
                                c = 4;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            objectAnimator.setInterpolator(new AccelerateInterpolator());
                            break;
                        case 1:
                            objectAnimator.setInterpolator(new DecelerateInterpolator());
                            break;
                        case 2:
                        case 4:
                            objectAnimator.setInterpolator(new LinearInterpolator());
                            break;
                        case 3:
                            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                            break;
                    }
                    arrayList.add(objectAnimator);
                }
            }
            if (this.vDE.EM() != 0) {
                this.Eq.setDuration(this.vDE.EM());
            }
            this.Eq.setStartDelay(this.vDE.eV());
            if (TextUtils.equals(this.vDE.Is(), "sequentially")) {
                this.Eq.playSequentially(arrayList);
            } else {
                this.Eq.playTogether(arrayList);
            }
            this.Eq.start();
        }
    }

    public void Is(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() != 0.0f && !TextUtils.isEmpty(this.bTR)) {
                this.Is.setColor(com.bytedance.adsdk.ugeno.bTR.Is.Is(this.bTR));
                this.Is.setAlpha(90);
                ((ViewGroup) this.EM.getParent()).setClipChildren(true);
                int i = this.eV;
                int i2 = this.rJU;
                canvas.drawCircle((float) i, (float) i2, ((float) (Math.min(i, i2) * 2)) * iAnimation.getRipple(), this.Is);
            }
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void Is(int i, int i2) {
        this.eV = i / 2;
        this.rJU = i2 / 2;
    }
}
