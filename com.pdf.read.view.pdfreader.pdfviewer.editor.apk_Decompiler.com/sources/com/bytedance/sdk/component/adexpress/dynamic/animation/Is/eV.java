package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Is;
import java.util.List;

public class eV extends EM {
    public eV(View view, Is is) {
        super(view, is);
    }

    private void EM(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationY", new float[]{0.0f, -bTR.Is(EM.Is(), (float) this.vDE.ySz())}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        duration.setInterpolator(new BounceInterpolator());
        list.add(Is(duration));
    }

    private void Eq(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationY", new float[]{0.0f, -bTR.Is(EM.Is(), (float) this.vDE.ySz())}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                eV.this.Eq.setTranslationY(0.0f);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(Is(duration));
    }

    private void vDE(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationY", new float[]{0.0f, -bTR.Is(EM.Is(), (float) this.vDE.ySz())}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                eV.this.Eq.setTranslationY(0.0f);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(Is(duration));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<android.animation.ObjectAnimator> Is() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bytedance.sdk.component.adexpress.dynamic.EM.Is r1 = r5.vDE
            java.lang.String r1 = r1.feP()
            int r2 = r1.hashCode()
            r3 = 1
            r4 = 2
            switch(r2) {
                case 3029889: goto L_0x0033;
                case 3387192: goto L_0x0029;
                case 483313230: goto L_0x001f;
                case 1356771568: goto L_0x0015;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x003d
        L_0x0015:
            java.lang.String r2 = "backwards"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x003d
            r1 = r4
            goto L_0x003e
        L_0x001f:
            java.lang.String r2 = "forwards"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x003d
            r1 = r3
            goto L_0x003e
        L_0x0029:
            java.lang.String r2 = "none"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x003d
            r1 = 3
            goto L_0x003e
        L_0x0033:
            java.lang.String r2 = "both"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x003d
            r1 = 0
            goto L_0x003e
        L_0x003d:
            r1 = -1
        L_0x003e:
            if (r1 == 0) goto L_0x0050
            if (r1 == r3) goto L_0x004c
            if (r1 == r4) goto L_0x0048
            r5.Eq(r0)
            goto L_0x0053
        L_0x0048:
            r5.vDE(r0)
            goto L_0x0053
        L_0x004c:
            r5.EM(r0)
            goto L_0x0053
        L_0x0050:
            r5.Is(r0)
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.animation.Is.eV.Is():java.util.List");
    }

    private void Is(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "translationY", new float[]{0.0f, -bTR.Is(EM.Is(), (float) this.vDE.ySz())}).setDuration((long) (((int) (this.vDE.nO() * 1000.0d)) / 2));
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        Is is = this.vDE;
        is.rJU(is.sWS() * 2);
        list.add(Is(duration));
    }
}
