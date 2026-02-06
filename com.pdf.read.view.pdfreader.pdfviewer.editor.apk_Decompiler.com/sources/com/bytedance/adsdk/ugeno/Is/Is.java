package com.bytedance.adsdk.ugeno.Is;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.Is.Eq;
import com.bytedance.adsdk.ugeno.Is.Is.Is;
import com.bytedance.adsdk.ugeno.Is.vDE.EM;
import com.bytedance.adsdk.ugeno.Is.vDE.vDE;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

public class Is extends AnimatorListenerAdapter {
    private String Da;
    private Context EM;
    private ValueAnimator Eq;
    private Eq Is;
    private vDE VH;
    private com.bytedance.adsdk.ugeno.Is.Is.Is bTR;
    private int eV;
    private int rJU = 1;
    private Eq vDE;

    public Is(Context context, Eq eq, Eq eq2) {
        this.Is = eq;
        this.vDE = eq2;
        this.EM = context;
    }

    public ValueAnimator EM() {
        com.bytedance.adsdk.ugeno.Is.vDE.Is is;
        Eq eq = this.vDE;
        if (eq == null || this.Is == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> vDE2 = eq.vDE();
        ArrayList arrayList = new ArrayList();
        if (vDE2 != null && !vDE2.isEmpty()) {
            for (Map.Entry next : vDE2.entrySet()) {
                if (next != null) {
                    String str = (String) next.getKey();
                    String Eq2 = eV.Is(str).Eq();
                    Eq2.getClass();
                    char c = 65535;
                    switch (Eq2.hashCode()) {
                        case 104431:
                            if (Eq2.equals("int")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 97526364:
                            if (Eq2.equals("float")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 106845584:
                            if (Eq2.equals("point")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            is = new com.bytedance.adsdk.ugeno.Is.vDE.Eq(this.EM, this.Is, str, (TreeMap) next.getValue());
                            break;
                        case 1:
                            is = new vDE(this.EM, this.Is, str, (TreeMap) next.getValue());
                            break;
                        case 2:
                            is = new EM(this.EM, this.Is, str, (Map) next.getValue());
                            break;
                        default:
                            is = null;
                            break;
                    }
                    if (is != null) {
                        arrayList.addAll(is.eV());
                    }
                }
            }
        }
        JSONObject Is2 = this.vDE.Is();
        if (Is2 != null) {
            com.bytedance.adsdk.ugeno.Is.Is.Is Is3 = Is.C0036Is.Is(this.Is, Is2);
            this.bTR = Is3;
            if (Is3 != null) {
                arrayList.addAll(Is3.Eq());
            }
        }
        final View PLq = this.Is.PLq();
        if (PLq == null) {
            return null;
        }
        final Eq.Is bTR2 = this.vDE.bTR();
        if (bTR2 != null) {
            PLq.post(new Runnable() {
                public void run() {
                    int width = PLq.getWidth();
                    int height = PLq.getHeight();
                    PLq.setPivotX((float) EM.Is(bTR2.Is, width));
                    PLq.setPivotY((float) EM.Is(bTR2.vDE, height));
                }
            });
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PLq, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.eV = EM.Is(this.vDE.EM());
        ofPropertyValuesHolder.setDuration(this.vDE.Eq());
        int i = this.eV;
        if (i != Integer.MIN_VALUE) {
            ofPropertyValuesHolder.setRepeatCount(i);
        }
        this.rJU = this.vDE.nO();
        this.Da = this.vDE.VH();
        ofPropertyValuesHolder.setStartDelay(this.vDE.rJU());
        ofPropertyValuesHolder.setRepeatMode(EM.Is(this.vDE.eV()));
        ofPropertyValuesHolder.setInterpolator(EM.vDE(this.vDE.Da()));
        ofPropertyValuesHolder.addListener(this);
        this.Eq = ofPropertyValuesHolder;
        return ofPropertyValuesHolder;
    }

    public void Eq() {
        ValueAnimator valueAnimator = this.Eq;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void Is() {
        ValueAnimator valueAnimator = this.Eq;
        if (valueAnimator != null && this.rJU != 0 && this.eV != Integer.MIN_VALUE) {
            valueAnimator.start();
        }
    }

    public String eV() {
        return this.Da;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        vDE vde = this.VH;
        if (vde != null) {
            vde.vDE();
        }
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        vDE vde = this.VH;
        if (vde != null) {
            vde.Is();
        }
    }

    public void vDE() {
        ValueAnimator valueAnimator = this.Eq;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public void vDE(Canvas canvas) {
        com.bytedance.adsdk.ugeno.Is.Is.Is is = this.bTR;
        if (is != null) {
            is.vDE(canvas);
        }
    }

    public void Is(vDE vde) {
        this.VH = vde;
    }

    public void Is(Canvas canvas) {
        com.bytedance.adsdk.ugeno.Is.Is.Is is = this.bTR;
        if (is != null) {
            is.Is(canvas);
        }
    }

    public void Is(int i, int i2) {
        com.bytedance.adsdk.ugeno.Is.Is.Is is = this.bTR;
        if (is != null) {
            is.Is(i, i2);
        }
    }
}
