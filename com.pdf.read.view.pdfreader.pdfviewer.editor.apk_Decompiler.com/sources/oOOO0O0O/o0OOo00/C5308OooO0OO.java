package oOOO0O0O.o0Ooo00;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.OooO0oo.C0402HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o0.C5016DxDJysLV5r;
import oOOO0O0O.o0OoOo00.C5117OooOOOo;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;

/* renamed from: oOOO0O0O.o0Ooo00.OooO0OO  reason: case insensitive filesystem */
public abstract class C5308OooO0OO {
    private static final float ANIMATION_SCALE_FROM_VALUE = 0.8f;
    private static final TimeInterpolator DEFAULT_ANIMATION_FADE_INTERPOLATOR = C5010HISPj7KHQ7.HISPj7KHQ7;
    private static final int DEFAULT_ANIMATION_FADE_IN_DURATION = 150;
    private static final int DEFAULT_ANIMATION_FADE_OUT_DURATION = 75;
    private static final TimeInterpolator DEFAULT_ANIMATION_SCALE_INTERPOLATOR = C5010HISPj7KHQ7.DxDJysLV5r;
    private static final TimeInterpolator DEFAULT_ANIMATION_SLIDE_INTERPOLATOR = C5010HISPj7KHQ7.Wja3o2vx62;
    private static final int[] SNACKBAR_STYLE_ATTR = {R.attr.snackbarStyle};
    /* access modifiers changed from: private */
    public static final String TAG = C5308OooO0OO.class.getSimpleName();
    /* access modifiers changed from: private */
    public static final boolean USE_OFFSET_API = false;
    public static final Handler eyd3OXAZgV = new Handler(Looper.getMainLooper(), new C0402HISPj7KHQ7(2));
    public final C5307OooO0O0 HISPj7KHQ7;
    public final C5317cWbN6pumKk Wja3o2vx62 = new C5317cWbN6pumKk(this);
    @Nullable
    private final AccessibilityManager accessibilityManager;
    @Nullable
    private C5315SJowARcXwM anchor;
    private boolean anchorViewLayoutListenerEnabled = false;
    /* access modifiers changed from: private */
    public final int animationFadeInDuration;
    private final TimeInterpolator animationFadeInterpolator;
    /* access modifiers changed from: private */
    public final int animationFadeOutDuration;
    private final TimeInterpolator animationScaleInterpolator;
    /* access modifiers changed from: private */
    public final int animationSlideDuration;
    private final TimeInterpolator animationSlideInterpolator;
    /* access modifiers changed from: private */
    public int appliedBottomMarginGestureInset;
    private BaseTransientBottomBar$Behavior behavior;
    private final Runnable bottomMarginGestureInsetRunnable = new C5303BsUTWEAMAI(this, 0);
    private List<C5313OyIbF7L6XB> callbacks;
    /* access modifiers changed from: private */
    @NonNull
    public final C5309OooO0Oo contentViewCallback;
    /* access modifiers changed from: private */
    public final Context context;
    private int duration;
    private int extraBottomMarginAnchorView;
    /* access modifiers changed from: private */
    public int extraBottomMarginGestureInset;
    /* access modifiers changed from: private */
    public int extraBottomMarginWindowInset;
    /* access modifiers changed from: private */
    public int extraLeftMarginWindowInset;
    /* access modifiers changed from: private */
    public int extraRightMarginWindowInset;
    private boolean gestureInsetBottomIgnored;
    private boolean pendingShowingView;
    @NonNull
    private final ViewGroup targetParent;

    public C5308OooO0OO(Context context2, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        } else if (snackbarContentLayout2 != null) {
            this.targetParent = viewGroup;
            this.contentViewCallback = snackbarContentLayout2;
            this.context = context2;
            C5117OooOOOo.HISPj7KHQ7(context2);
            LayoutInflater from = LayoutInflater.from(context2);
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(SNACKBAR_STYLE_ATTR);
            int resourceId = obtainStyledAttributes.getResourceId(0, -1);
            obtainStyledAttributes.recycle();
            C5307OooO0O0 oooO0O0 = (C5307OooO0O0) from.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
            this.HISPj7KHQ7 = oooO0O0;
            oooO0O0.setBaseTransientBottomBar(this);
            snackbarContentLayout.eyd3OXAZgV(oooO0O0.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(oooO0O0.getMaxInlineActionWidth());
            oooO0O0.addView(snackbarContentLayout);
            int i = C1550OoooOo0.HISPj7KHQ7;
            oooO0O0.setAccessibilityLiveRegion(1);
            oooO0O0.setImportantForAccessibility(1);
            oooO0O0.setFitsSystemWindows(true);
            C1545OoooO00.OooO0Oo(oooO0O0, new C5314R7N8DF4OVS(this));
            C1550OoooOo0.OooO0o0(oooO0O0, new C5016DxDJysLV5r(this, 5));
            this.accessibilityManager = (AccessibilityManager) context2.getSystemService("accessibility");
            this.animationSlideDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationLong2, 250);
            this.animationFadeInDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationLong2, DEFAULT_ANIMATION_FADE_IN_DURATION);
            this.animationFadeOutDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationMedium1, 75);
            this.animationFadeInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_FADE_INTERPOLATOR);
            this.animationScaleInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_SCALE_INTERPOLATOR);
            this.animationSlideInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingEmphasizedInterpolator, DEFAULT_ANIMATION_SLIDE_INTERPOLATOR);
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    public static void Wja3o2vx62(C5308OooO0OO oooO0OO) {
        oooO0OO.getClass();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setInterpolator(oooO0OO.animationFadeInterpolator);
        ofFloat.addUpdateListener(new C5316Wja3o2vx62(oooO0OO, 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{ANIMATION_SCALE_FROM_VALUE, 1.0f});
        ofFloat2.setInterpolator(oooO0OO.animationScaleInterpolator);
        ofFloat2.addUpdateListener(new C5316Wja3o2vx62(oooO0OO, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        animatorSet.setDuration((long) oooO0OO.animationFadeInDuration);
        animatorSet.addListener(new C5305HISPj7KHQ7(oooO0OO, 3));
        animatorSet.start();
    }

    public static void eyd3OXAZgV(C5308OooO0OO oooO0OO) {
        C5307OooO0O0 oooO0O0 = oooO0OO.HISPj7KHQ7;
        int height = oooO0O0.getHeight();
        ViewGroup.LayoutParams layoutParams = oooO0O0.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        boolean z = USE_OFFSET_API;
        C5307OooO0O0 oooO0O02 = oooO0OO.HISPj7KHQ7;
        if (z) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            oooO0O02.offsetTopAndBottom(height);
        } else {
            oooO0O02.setTranslationY((float) height);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(new int[]{height, 0});
        valueAnimator.setInterpolator(oooO0OO.animationSlideInterpolator);
        valueAnimator.setDuration((long) oooO0OO.animationSlideDuration);
        valueAnimator.addListener(new C5305HISPj7KHQ7(oooO0OO, 1));
        valueAnimator.addUpdateListener(new C5318eyd3OXAZgV(oooO0OO, height));
        valueAnimator.start();
    }

    public final void OooO() {
        if (this.pendingShowingView) {
            OooOOO();
            this.pendingShowingView = false;
        }
    }

    public int OooO0o() {
        return this.duration;
    }

    public final void OooO0oO(int i) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        if (accessibilityManager2 == null || ((enabledAccessibilityServiceList = accessibilityManager2.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            C5307OooO0O0 oooO0O0 = this.HISPj7KHQ7;
            if (oooO0O0.getVisibility() == 0) {
                if (oooO0O0.getAnimationMode() == 1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                    ofFloat.setInterpolator(this.animationFadeInterpolator);
                    ofFloat.addUpdateListener(new C5316Wja3o2vx62(this, 0));
                    ofFloat.setDuration((long) this.animationFadeOutDuration);
                    ofFloat.addListener(new C5305HISPj7KHQ7(this, i, 0));
                    ofFloat.start();
                    return;
                }
                ValueAnimator valueAnimator = new ValueAnimator();
                int height = oooO0O0.getHeight();
                ViewGroup.LayoutParams layoutParams = oooO0O0.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                valueAnimator.setIntValues(new int[]{0, height});
                valueAnimator.setInterpolator(this.animationSlideInterpolator);
                valueAnimator.setDuration((long) this.animationSlideDuration);
                valueAnimator.addListener(new C5305HISPj7KHQ7(this, i, 2));
                valueAnimator.addUpdateListener(new C5304DxDJysLV5r(this));
                valueAnimator.start();
                return;
            }
        }
        OooOO0();
    }

    public final void OooO0oo() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = this.HISPj7KHQ7.getRootWindowInsets()) != null) {
            this.extraBottomMarginGestureInset = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            OooOOOO();
        }
    }

    public final void OooOO0() {
        int size;
        OooO.eyd3OXAZgV().cWbN6pumKk(this.Wja3o2vx62);
        List<C5313OyIbF7L6XB> list = this.callbacks;
        if (list == null || list.size() - 1 < 0) {
            C5307OooO0O0 oooO0O0 = this.HISPj7KHQ7;
            ViewParent parent = oooO0O0.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(oooO0O0);
                return;
            }
            return;
        }
        C2371HISPj7KHQ7.OooOo00(this.callbacks.get(size));
        throw null;
    }

    public final void OooOO0O() {
        int size;
        OooO.eyd3OXAZgV().SJowARcXwM(this.Wja3o2vx62);
        List<C5313OyIbF7L6XB> list = this.callbacks;
        if (list != null && list.size() - 1 >= 0) {
            C2371HISPj7KHQ7.OooOo00(this.callbacks.get(size));
            throw null;
        }
    }

    public final void OooOO0o(int i) {
        this.duration = i;
    }

    public final void OooOOO() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        boolean z = true;
        if (accessibilityManager2 != null && ((enabledAccessibilityServiceList = accessibilityManager2.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z = false;
        }
        C5307OooO0O0 oooO0O0 = this.HISPj7KHQ7;
        if (z) {
            oooO0O0.post(new C5303BsUTWEAMAI(this, 2));
            return;
        }
        if (oooO0O0.getParent() != null) {
            oooO0O0.setVisibility(0);
        }
        OooOO0O();
    }

    public final void OooOOO0() {
        C5307OooO0O0 oooO0O0 = this.HISPj7KHQ7;
        if (oooO0O0.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = oooO0O0.getLayoutParams();
            if (layoutParams instanceof C3459BsUTWEAMAI) {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) layoutParams;
                BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = this.behavior;
                if (baseTransientBottomBar$Behavior == null) {
                    baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                }
                BaseTransientBottomBar$Behavior.OooOOOO(baseTransientBottomBar$Behavior, this);
                baseTransientBottomBar$Behavior.o0000OO = new C5314R7N8DF4OVS(this);
                bsUTWEAMAI.cWbN6pumKk(baseTransientBottomBar$Behavior);
                bsUTWEAMAI.cWbN6pumKk = 80;
            }
            oooO0O0.eyd3OXAZgV(this.targetParent);
            this.extraBottomMarginAnchorView = 0;
            OooOOOO();
            oooO0O0.setVisibility(4);
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (oooO0O0.isLaidOut()) {
            OooOOO();
        } else {
            this.pendingShowingView = true;
        }
    }

    public final void OooOOOO() {
        C5307OooO0O0 oooO0O0 = this.HISPj7KHQ7;
        ViewGroup.LayoutParams layoutParams = oooO0O0.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(TAG, "Unable to update margins because layout params are not MarginLayoutParams");
        } else if (oooO0O0.originalMargins == null) {
            Log.w(TAG, "Unable to update margins because original view margins are not set");
        } else if (oooO0O0.getParent() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = oooO0O0.originalMargins.bottom + this.extraBottomMarginWindowInset;
            int i2 = oooO0O0.originalMargins.left + this.extraLeftMarginWindowInset;
            int i3 = oooO0O0.originalMargins.right + this.extraRightMarginWindowInset;
            int i4 = oooO0O0.originalMargins.top;
            boolean z = (marginLayoutParams.bottomMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.topMargin == i4) ? false : true;
            if (z) {
                marginLayoutParams.bottomMargin = i;
                marginLayoutParams.leftMargin = i2;
                marginLayoutParams.rightMargin = i3;
                marginLayoutParams.topMargin = i4;
                oooO0O0.requestLayout();
            }
            if ((z || this.appliedBottomMarginGestureInset != this.extraBottomMarginGestureInset) && Build.VERSION.SDK_INT >= 29 && this.extraBottomMarginGestureInset > 0 && !this.gestureInsetBottomIgnored) {
                ViewGroup.LayoutParams layoutParams2 = oooO0O0.getLayoutParams();
                if ((layoutParams2 instanceof C3459BsUTWEAMAI) && (((C3459BsUTWEAMAI) layoutParams2).HISPj7KHQ7 instanceof SwipeDismissBehavior)) {
                    oooO0O0.removeCallbacks(this.bottomMarginGestureInsetRunnable);
                    oooO0O0.post(this.bottomMarginGestureInsetRunnable);
                }
            }
        }
    }
}
