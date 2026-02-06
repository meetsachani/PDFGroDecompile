package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;

public class nO extends EM {
    /* access modifiers changed from: private */
    public Is EM;
    /* access modifiers changed from: private */
    public float eV;
    private float rJU;

    public class Is {
        private View vDE;

        public Is(View view) {
            this.vDE = view;
        }

        public void Is(int i) {
            if (ViewHierarchyConstants.DIMENSION_TOP_KEY.equals(nO.this.vDE.Is())) {
                if (nO.this.Eq instanceof ViewGroup) {
                    for (int i2 = 0; i2 < ((ViewGroup) nO.this.Eq).getChildCount(); i2++) {
                        ((ViewGroup) nO.this.Eq).getChildAt(i2).setTranslationY(((float) i) - nO.this.eV);
                    }
                }
                nO nOVar = nO.this;
                nOVar.Eq.setTranslationY(nOVar.eV - ((float) i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.vDE.getLayoutParams();
            layoutParams.height = i;
            this.vDE.setLayoutParams(layoutParams);
            this.vDE.requestLayout();
        }
    }

    public nO(View view, com.bytedance.sdk.component.adexpress.dynamic.EM.Is is) {
        super(view, is);
    }

    public List<ObjectAnimator> Is() {
        int i;
        String str;
        View view = this.Eq;
        if ((view instanceof ImageView) && (view.getParent() instanceof eV)) {
            this.Eq = (View) this.Eq.getParent();
        }
        this.Eq.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{0.0f, 1.0f}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        this.EM = new Is(this.Eq);
        final int i2 = this.Eq.getLayoutParams().height;
        this.eV = (float) i2;
        this.rJU = (float) this.Eq.getLayoutParams().width;
        if ("left".equals(this.vDE.Is()) || TtmlNode.RIGHT.equals(this.vDE.Is())) {
            i = (int) this.rJU;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.EM, str, new int[]{0, i}).setDuration((long) ((int) (this.vDE.nO() * 1000.0d)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Is(duration));
        arrayList.add(Is(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator, boolean z) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                nO.this.EM.Is(i2);
            }

            public void onAnimationStart(Animator animator, boolean z) {
            }
        });
        return arrayList;
    }
}
