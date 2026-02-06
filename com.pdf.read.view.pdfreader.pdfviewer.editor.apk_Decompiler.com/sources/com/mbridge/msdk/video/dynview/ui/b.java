package com.mbridge.msdk.video.dynview.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.tools.t0;
import java.util.List;
import java.util.Map;

public class b {

    public class a implements Animator.AnimatorListener {
        final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        public void onAnimationCancel(Animator animator) {
            View view = this.a;
            if (view != null && (view instanceof ViewGroup)) {
                ((ViewGroup) view).removeAllViews();
            }
        }

        public void onAnimationEnd(Animator animator) {
            View view = this.a;
            if (view != null && (view instanceof ViewGroup)) {
                ((ViewGroup) view).removeAllViews();
            }
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.mbridge.msdk.video.dynview.ui.b$b  reason: collision with other inner class name */
    public class C0248b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ List a;

        public C0248b(List list) {
            this.a = list;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            List list = this.a;
            if (list != null && list.size() > 0) {
                for (View view : this.a) {
                    if (view != null) {
                        view.setPadding(0, 0, 0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                        view.requestLayout();
                    }
                }
            }
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        public c(View view) {
            this.a = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            View view = this.a;
            if (view != null) {
                view.getLayoutParams().width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                this.a.requestLayout();
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        public d(View view) {
            this.a = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            View view = this.a;
            if (view != null) {
                view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                this.a.requestLayout();
                if (this.a.getVisibility() != 0) {
                    this.a.setVisibility(0);
                }
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        public e(View view) {
            this.a = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.a.setLayoutParams(layoutParams);
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        public f(View view) {
            this.a = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
            this.a.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public void a(Map<String, Bitmap> map, com.mbridge.msdk.video.dynview.c cVar, View view) {
        if (view != null) {
            com.mbridge.msdk.video.dynview.util.draw.a.a().a(map, cVar, view);
        }
    }

    public ObjectAnimator b(View view) {
        ObjectAnimator a2 = a(view, 1.0f, 1.0f, 5.0f, 2000);
        a2.setRepeatCount(-1);
        return a2;
    }

    public ObjectAnimator c(View view) {
        ObjectAnimator a2 = a(view, 1.0f, 1.0f, 2000);
        a2.setRepeatCount(-1);
        return a2;
    }

    public ObjectAnimator a(View view) {
        ObjectAnimator a2 = a(view, 2.0f, 1000);
        a2.setRepeatCount(-1);
        return a2;
    }

    public void b(View view, long j) {
        if (view != null) {
            view.setAlpha(1.0f);
            view.animate().alpha(0.0f).setDuration(j).setListener(new a(view));
        }
    }

    public void c(View view, long j) {
        if (view != null) {
            a(view, 0, (int) ((float) t0.g(view.getContext().getApplicationContext())), j);
        }
    }

    public void a(View view, long j) {
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(j);
        }
    }

    private PropertyValuesHolder b(Property property, float f2) {
        float f3 = f2 - 0.2f;
        float f4 = f2 + 0.3f;
        return PropertyValuesHolder.ofKeyframe(property, new Keyframe[]{Keyframe.ofFloat(0.0f, f2), Keyframe.ofFloat(0.1f, f2 - 0.4f), Keyframe.ofFloat(0.2f, f3), Keyframe.ofFloat(0.3f, f4), Keyframe.ofFloat(0.4f, f3), Keyframe.ofFloat(0.5f, f4), Keyframe.ofFloat(0.6f, f2 - 0.1f), Keyframe.ofFloat(0.7f, f4), Keyframe.ofFloat(0.8f, f2), Keyframe.ofFloat(0.9f, 0.1f + f2), Keyframe.ofFloat(1.0f, f2)});
    }

    private PropertyValuesHolder c(Property property, float f2) {
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, 0.0f);
        float f3 = -2.0f * f2;
        Keyframe ofFloat2 = Keyframe.ofFloat(0.1f, f3);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.2f, f3);
        float f4 = f2 * 2.0f;
        Keyframe ofFloat4 = Keyframe.ofFloat(0.3f, f4);
        Keyframe ofFloat5 = Keyframe.ofFloat(0.4f, f3);
        Keyframe ofFloat6 = Keyframe.ofFloat(0.5f, f4);
        Keyframe ofFloat7 = Keyframe.ofFloat(0.6f, f3);
        Keyframe ofFloat8 = Keyframe.ofFloat(0.7f, f4);
        Keyframe ofFloat9 = Keyframe.ofFloat(0.8f, f3);
        return PropertyValuesHolder.ofKeyframe(property, new Keyframe[]{ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, Keyframe.ofFloat(0.9f, f4), Keyframe.ofFloat(1.0f, 0.0f)});
    }

    public void a(List<View> list, int i, int i2, long j) {
        ValueAnimator duration = ValueAnimator.ofInt(new int[]{i, i2}).setDuration(j);
        duration.addUpdateListener(new C0248b(list));
        duration.start();
    }

    public void a(View view, int i, int i2, int i3, int i4, long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i, i2});
        ofInt.addUpdateListener(new c(view));
        ValueAnimator ofInt2 = ValueAnimator.ofInt(new int[]{i3, i4});
        ofInt2.addUpdateListener(new d(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofInt, ofInt2});
        animatorSet.setDuration(j);
        animatorSet.start();
    }

    private ObjectAnimator a(View view, float f2, float f3, float f4, long j) {
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{b(View.SCALE_X, f2), b(View.SCALE_Y, f3), c(View.ROTATION_X, f4)}).setDuration(j);
    }

    private void a(View view, int i, int i2, long j) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        if (view.getLayoutParams().width == 0) {
            valueAnimator = ValueAnimator.ofInt(new int[]{i, i2});
        } else {
            valueAnimator = ValueAnimator.ofInt(new int[]{i2, i});
        }
        valueAnimator.setDuration(j);
        valueAnimator.addUpdateListener(new e(view));
        if (view.getLayoutParams().width == 0) {
            valueAnimator2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        } else {
            valueAnimator2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        }
        valueAnimator2.setDuration(j);
        valueAnimator2.addUpdateListener(new f(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{valueAnimator, valueAnimator2});
        animatorSet.start();
    }

    private ObjectAnimator a(View view, float f2, float f3, long j) {
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{a(View.SCALE_X, f2), a(View.SCALE_Y, f3)}).setDuration(j);
    }

    public ObjectAnimator a(View view, float f2, long j) {
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{c(View.ROTATION, f2)}).setDuration(j);
    }

    private PropertyValuesHolder a(Property property, float f2) {
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, f2);
        float f3 = f2 - 0.4f;
        Keyframe ofFloat2 = Keyframe.ofFloat(0.1f, f3);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.2f, f3);
        Keyframe ofFloat4 = Keyframe.ofFloat(0.3f, f2);
        return PropertyValuesHolder.ofKeyframe(property, new Keyframe[]{ofFloat, ofFloat2, ofFloat3, ofFloat4, Keyframe.ofFloat(0.4f, f2), Keyframe.ofFloat(0.5f, f2), Keyframe.ofFloat(0.6f, f2), Keyframe.ofFloat(0.7f, f2), Keyframe.ofFloat(0.8f, f2), Keyframe.ofFloat(0.9f, f2), Keyframe.ofFloat(1.0f, f2)});
    }
}
