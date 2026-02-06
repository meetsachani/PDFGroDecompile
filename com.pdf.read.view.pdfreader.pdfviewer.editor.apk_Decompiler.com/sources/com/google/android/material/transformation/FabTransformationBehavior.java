package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO0.R7N8DF4OVS;
import oOOO0O0O.o0OoO0.Wja3o2vx62;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0Ooo0O0.C5350Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    private float dependencyOriginalTranslationX;
    private float dependencyOriginalTranslationY;
    private final int[] tmpArray = new int[2];
    private final Rect tmpRect = new Rect();
    private final RectF tmpRectF1 = new RectF();
    private final RectF tmpRectF2 = new RectF();

    public FabTransformationBehavior() {
    }

    public static Pair OooOOo0(float f, float f2, boolean z, C4022HISPj7KHQ7 hISPj7KHQ7) {
        R7N8DF4OVS r7n8df4ovs;
        R7N8DF4OVS r7n8df4ovs2;
        int i;
        if (f == 0.0f || f2 == 0.0f) {
            r7n8df4ovs2 = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationXLinear");
            r7n8df4ovs = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || i <= 0)) {
            r7n8df4ovs2 = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationXCurveDownwards");
            r7n8df4ovs = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationYCurveDownwards");
        } else {
            r7n8df4ovs2 = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationXCurveUpwards");
            r7n8df4ovs = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("translationYCurveUpwards");
        }
        return new Pair(r7n8df4ovs2, r7n8df4ovs);
    }

    public static float OooOo00(C4022HISPj7KHQ7 hISPj7KHQ7, R7N8DF4OVS r7n8df4ovs, float f) {
        long eyd3OXAZgV = r7n8df4ovs.eyd3OXAZgV();
        long DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
        R7N8DF4OVS DxDJysLV5r2 = ((BsUTWEAMAI) hISPj7KHQ7.o0000OO).DxDJysLV5r("expansion");
        long eyd3OXAZgV2 = DxDJysLV5r2.eyd3OXAZgV();
        return C5010HISPj7KHQ7.HISPj7KHQ7(f, 0.0f, r7n8df4ovs.BsUTWEAMAI().getInterpolation(((float) (((DxDJysLV5r2.DxDJysLV5r() + eyd3OXAZgV2) + 17) - eyd3OXAZgV)) / ((float) DxDJysLV5r)));
    }

    public final AnimatorSet OooOOOo(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimator;
        ArrayList arrayList;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        ObjectAnimator objectAnimator4;
        View view3 = view;
        View view4 = view2;
        boolean z3 = z;
        C4022HISPj7KHQ7 OooOo0O = OooOo0O(view2.getContext(), z3);
        if (z3) {
            this.dependencyOriginalTranslationX = view.getTranslationX();
            this.dependencyOriginalTranslationY = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i = C1550OoooOo0.HISPj7KHQ7;
        float BsUTWEAMAI = C1545OoooO00.BsUTWEAMAI(view2) - C1545OoooO00.BsUTWEAMAI(view);
        if (z3) {
            if (!z2) {
                view4.setTranslationZ(-BsUTWEAMAI);
            }
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Z, new float[]{0.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Z, new float[]{-BsUTWEAMAI});
        }
        ((BsUTWEAMAI) OooOo0O.o0000OO).DxDJysLV5r("elevation").HISPj7KHQ7(objectAnimator);
        arrayList2.add(objectAnimator);
        RectF rectF = this.tmpRectF1;
        float OooOOo = OooOOo(view3, view4, (C4456OooO0O0) OooOo0O.o0000OOO);
        float OooOOoo = OooOOoo(view3, view4, (C4456OooO0O0) OooOo0O.o0000OOO);
        Pair OooOOo0 = OooOOo0(OooOOo, OooOOoo, z3, OooOo0O);
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) OooOOo0.first;
        R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) OooOOo0.second;
        if (z3) {
            if (!z2) {
                view4.setTranslationX(-OooOOo);
                view4.setTranslationY(-OooOOoo);
            }
            arrayList = arrayList3;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{0.0f});
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{0.0f});
            float OooOo00 = OooOo00(OooOo0O, r7n8df4ovs, -OooOOo);
            float OooOo002 = OooOo00(OooOo0O, r7n8df4ovs2, -OooOOoo);
            Rect rect = this.tmpRect;
            view4.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.tmpRectF1;
            rectF2.set(rect);
            RectF rectF3 = this.tmpRectF2;
            OooOo0(view4, rectF3);
            rectF3.offset(OooOo00, OooOo002);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
            objectAnimator2 = ofFloat2;
            objectAnimator3 = ofFloat;
        } else {
            arrayList = arrayList3;
            objectAnimator3 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{-OooOOo});
            objectAnimator2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{-OooOOoo});
        }
        r7n8df4ovs.HISPj7KHQ7(objectAnimator3);
        r7n8df4ovs2.HISPj7KHQ7(objectAnimator2);
        arrayList2.add(objectAnimator3);
        arrayList2.add(objectAnimator2);
        rectF.width();
        rectF.height();
        float OooOOo2 = OooOOo(view3, view4, (C4456OooO0O0) OooOo0O.o0000OOO);
        float OooOOoo2 = OooOOoo(view3, view4, (C4456OooO0O0) OooOo0O.o0000OOO);
        Pair OooOOo02 = OooOOo0(OooOOo2, OooOOoo2, z3, OooOo0O);
        R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) OooOOo02.first;
        R7N8DF4OVS r7n8df4ovs4 = (R7N8DF4OVS) OooOOo02.second;
        Property property = View.TRANSLATION_X;
        if (!z3) {
            OooOOo2 = this.dependencyOriginalTranslationX;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view3, property, new float[]{OooOOo2});
        Property property2 = View.TRANSLATION_Y;
        if (!z3) {
            OooOOoo2 = this.dependencyOriginalTranslationY;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view3, property2, new float[]{OooOOoo2});
        r7n8df4ovs3.HISPj7KHQ7(ofFloat3);
        r7n8df4ovs4.HISPj7KHQ7(ofFloat4);
        arrayList2.add(ofFloat3);
        arrayList2.add(ofFloat4);
        if (view4 instanceof ViewGroup) {
            View findViewById = view4.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = findViewById != null ? findViewById instanceof ViewGroup ? (ViewGroup) findViewById : null : (ViewGroup) view4;
            if (viewGroup != null) {
                if (z3) {
                    if (!z2) {
                        Wja3o2vx62.HISPj7KHQ7.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimator4 = ObjectAnimator.ofFloat(viewGroup, Wja3o2vx62.HISPj7KHQ7, new float[]{1.0f});
                } else {
                    objectAnimator4 = ObjectAnimator.ofFloat(viewGroup, Wja3o2vx62.HISPj7KHQ7, new float[]{0.0f});
                }
                ((BsUTWEAMAI) OooOo0O.o0000OO).DxDJysLV5r("contentFade").HISPj7KHQ7(objectAnimator4);
                arrayList2.add(objectAnimator4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C5505OooOOO0.o00000O(animatorSet, arrayList2);
        animatorSet.addListener(new C5350Wja3o2vx62(z3, view4, view3));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i2));
        }
        return animatorSet;
    }

    public final float OooOOo(View view, View view2, C4456OooO0O0 oooO0O0) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        OooOo0(view, rectF);
        rectF.offset(this.dependencyOriginalTranslationX, this.dependencyOriginalTranslationY);
        OooOo0(view2, rectF2);
        oooO0O0.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float OooOOoo(View view, View view2, C4456OooO0O0 oooO0O0) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        OooOo0(view, rectF);
        rectF.offset(this.dependencyOriginalTranslationX, this.dependencyOriginalTranslationY);
        OooOo0(view2, rectF2);
        oooO0O0.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void OooOo0(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        int[] iArr = this.tmpArray;
        view.getLocationInWindow(iArr);
        rectF.offsetTo((float) iArr[0], (float) iArr[1]);
        rectF.offset((float) ((int) (-view.getTranslationX())), (float) ((int) (-view.getTranslationY())));
    }

    public abstract C4022HISPj7KHQ7 OooOo0O(Context context, boolean z);

    public final boolean R7N8DF4OVS(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    public final void cWbN6pumKk(C3459BsUTWEAMAI bsUTWEAMAI) {
        if (bsUTWEAMAI.SJowARcXwM == 0) {
            bsUTWEAMAI.SJowARcXwM = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
