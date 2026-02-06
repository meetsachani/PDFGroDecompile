package oOOO0O0O.o00o000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o000Oo0O.C1452HISPj7KHQ7;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: oOOO0O0O.o00o000.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2662cWbN6pumKk extends C2660SJowARcXwM implements Animatable {
    private static final String ANIMATED_VECTOR = "animated-vector";
    private static final boolean DBG_ANIMATION_VECTOR_DRAWABLE = false;
    private static final String LOGTAG = "AnimatedVDCompat";
    private static final String TARGET = "target";
    private C2647BsUTWEAMAI mAnimatedVectorState;
    private Animator.AnimatorListener mAnimatorListener = null;
    private ArgbEvaluator mArgbEvaluator = null;
    private Context mContext;
    public ArrayList o0000OOO = null;
    public final C2648DxDJysLV5r o0000OOo = new C2648DxDJysLV5r(this);

    /* JADX WARNING: type inference failed for: r2v1, types: [android.graphics.drawable.Drawable$ConstantState, oOOO0O0O.o00o000.BsUTWEAMAI] */
    public C2662cWbN6pumKk(Context context) {
        super(0);
        this.mContext = context;
        this.mAnimatedVectorState = new Drawable.ConstantState();
    }

    public final void HISPj7KHQ7(C2663eyd3OXAZgV eyd3oxazgv) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (eyd3oxazgv.HISPj7KHQ7 == null) {
                eyd3oxazgv.HISPj7KHQ7 = new C2661Wja3o2vx62(eyd3oxazgv);
            }
            animatedVectorDrawable.registerAnimationCallback(eyd3oxazgv.HISPj7KHQ7);
        } else if (eyd3oxazgv != null) {
            if (this.o0000OOO == null) {
                this.o0000OOO = new ArrayList();
            }
            if (!this.o0000OOO.contains(eyd3oxazgv)) {
                this.o0000OOO.add(eyd3oxazgv);
                if (this.mAnimatorListener == null) {
                    this.mAnimatorListener = new C0385OooOo0O(this, 3);
                }
                this.mAnimatedVectorState.Wja3o2vx62.addListener(this.mAnimatorListener);
            }
        }
    }

    public final void Wja3o2vx62(C2663eyd3OXAZgV eyd3oxazgv) {
        Animator.AnimatorListener animatorListener;
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (eyd3oxazgv.HISPj7KHQ7 == null) {
                eyd3oxazgv.HISPj7KHQ7 = new C2661Wja3o2vx62(eyd3oxazgv);
            }
            animatedVectorDrawable.unregisterAnimationCallback(eyd3oxazgv.HISPj7KHQ7);
        }
        ArrayList arrayList = this.o0000OOO;
        if (arrayList != null && eyd3oxazgv != null) {
            arrayList.remove(eyd3oxazgv);
            if (this.o0000OOO.size() == 0 && (animatorListener = this.mAnimatorListener) != null) {
                this.mAnimatedVectorState.Wja3o2vx62.removeListener(animatorListener);
                this.mAnimatorListener = null;
            }
        }
    }

    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.mAnimatedVectorState.HISPj7KHQ7.draw(canvas);
        if (this.mAnimatedVectorState.Wja3o2vx62.isStarted()) {
            invalidateSelf();
        }
    }

    public final int getAlpha() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getAlpha() : this.mAnimatedVectorState.HISPj7KHQ7.getAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.mAnimatedVectorState.getClass();
        return changingConfigurations | 0;
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getColorFilter() : this.mAnimatedVectorState.HISPj7KHQ7.getColorFilter();
    }

    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.o0000OO) != null) {
            return new C2659R7N8DF4OVS(((Drawable) this.o0000OO).getConstantState());
        }
        return null;
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getIntrinsicHeight() : this.mAnimatedVectorState.HISPj7KHQ7.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getIntrinsicWidth() : this.mAnimatedVectorState.HISPj7KHQ7.getIntrinsicWidth();
    }

    public final int getOpacity() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getOpacity() : this.mAnimatedVectorState.HISPj7KHQ7.getOpacity();
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (ANIMATED_VECTOR.equals(name)) {
                    TypedArray BsUTWEAMAI = C1448OooO0oo.BsUTWEAMAI(resources, theme, attributeSet, C2649HISPj7KHQ7.BsUTWEAMAI);
                    int resourceId = BsUTWEAMAI.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C2657OooO0oo HISPj7KHQ7 = C2657OooO0oo.HISPj7KHQ7(resourceId, theme, resources);
                        HISPj7KHQ7.eyd3OXAZgV();
                        HISPj7KHQ7.setCallback(this.o0000OOo);
                        C2657OooO0oo oooO0oo = this.mAnimatedVectorState.HISPj7KHQ7;
                        if (oooO0oo != null) {
                            oooO0oo.setCallback((Drawable.Callback) null);
                        }
                        this.mAnimatedVectorState.HISPj7KHQ7 = HISPj7KHQ7;
                    }
                    BsUTWEAMAI.recycle();
                } else if (TARGET.equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, C2649HISPj7KHQ7.R7N8DF4OVS);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.mContext;
                        if (context != null) {
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                            loadAnimator.setTarget(this.mAnimatedVectorState.HISPj7KHQ7.Wja3o2vx62(string));
                            C2647BsUTWEAMAI bsUTWEAMAI = this.mAnimatedVectorState;
                            if (bsUTWEAMAI.eyd3OXAZgV == null) {
                                bsUTWEAMAI.eyd3OXAZgV = new ArrayList();
                                this.mAnimatedVectorState.DxDJysLV5r = new C0787OooOOo(0);
                            }
                            this.mAnimatedVectorState.eyd3OXAZgV.add(loadAnimator);
                            this.mAnimatedVectorState.DxDJysLV5r.put(loadAnimator, string);
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        C2647BsUTWEAMAI bsUTWEAMAI2 = this.mAnimatedVectorState;
        if (bsUTWEAMAI2.Wja3o2vx62 == null) {
            bsUTWEAMAI2.Wja3o2vx62 = new AnimatorSet();
        }
        bsUTWEAMAI2.Wja3o2vx62.playTogether(bsUTWEAMAI2.eyd3OXAZgV);
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.isAutoMirrored() : this.mAnimatedVectorState.HISPj7KHQ7.isAutoMirrored();
    }

    public final boolean isRunning() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.mAnimatedVectorState.Wja3o2vx62.isRunning();
    }

    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.isStateful() : this.mAnimatedVectorState.HISPj7KHQ7.isStateful();
    }

    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setBounds(rect);
        }
    }

    public final boolean onLevelChange(int i) {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.setLevel(i) : this.mAnimatedVectorState.HISPj7KHQ7.setLevel(i);
    }

    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.setState(iArr) : this.mAnimatedVectorState.HISPj7KHQ7.setState(iArr);
    }

    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setAlpha(i);
        }
    }

    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setAutoMirrored(z);
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setColorFilter(colorFilter);
        }
    }

    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            C1452HISPj7KHQ7.HISPj7KHQ7(drawable, i);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setTint(i);
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setTintList(colorStateList);
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.mAnimatedVectorState.HISPj7KHQ7.setTintMode(mode);
        }
    }

    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.mAnimatedVectorState.HISPj7KHQ7.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    public final void start() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.mAnimatedVectorState.Wja3o2vx62.isStarted()) {
            this.mAnimatedVectorState.Wja3o2vx62.start();
            invalidateSelf();
        }
    }

    public final void stop() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.mAnimatedVectorState.Wja3o2vx62.end();
        }
    }

    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }
}
