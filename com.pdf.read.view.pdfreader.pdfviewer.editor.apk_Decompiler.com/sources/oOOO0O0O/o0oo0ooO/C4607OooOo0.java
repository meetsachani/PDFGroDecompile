package oOOO0O0O.o0Oo0OOo;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.facebook.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6931OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOo0  reason: case insensitive filesystem */
public final class C4607OooOo0 {
    private static final long ANIMATION_INTERVAL_MS = 2000;
    private static final long DURATION_FOR_HIDING_ANIMATION_MS = 250;
    private static final long DURATION_FOR_SHOWING_ANIMATION_MS = 250;
    private static final int UX_STATE_ALL_VISIBLE = 0;
    private static final int UX_STATE_ANIMATING_HIDE = 3;
    private static final int UX_STATE_ANIMATING_SHOW = 4;
    private static final int UX_STATE_NONE_VISIBLE = 2;
    private static final int UX_STATE_ONLY_PROGRESS_VISIBLE = 1;
    private boolean animationEnabled = true;
    /* access modifiers changed from: private */
    @Nullable
    public final ViewGroup basicControls;
    @Nullable
    private final ViewGroup bottomBar;
    /* access modifiers changed from: private */
    @Nullable
    public final ViewGroup centerControls;
    /* access modifiers changed from: private */
    @Nullable
    public final View controlsBackground;
    @Nullable
    private final ViewGroup extraControls;
    /* access modifiers changed from: private */
    @Nullable
    public final ViewGroup extraControlsScrollView;
    private final AnimatorSet hideAllBarsAnimator;
    private final Runnable hideAllBarsRunnable = new C4605OooOOo0(this, 3);
    private final Runnable hideControllerRunnable = new C4605OooOOo0(this, 6);
    private final AnimatorSet hideMainBarAnimator;
    private final Runnable hideMainBarRunnable = new C4605OooOOo0(this, 5);
    private final AnimatorSet hideProgressBarAnimator;
    private final Runnable hideProgressBarRunnable = new C4605OooOOo0(this, 4);
    /* access modifiers changed from: private */
    public boolean isMinimalMode;
    /* access modifiers changed from: private */
    @Nullable
    public final ViewGroup minimalControls;
    /* access modifiers changed from: private */
    public boolean needToShowBars;
    private final View.OnLayoutChangeListener onLayoutChangeListener = new C6931OooOO0o(this, 2);
    private final ValueAnimator overflowHideAnimator;
    private final ValueAnimator overflowShowAnimator;
    @Nullable
    private final View overflowShowButton;
    private final C4603OooOOOo playerControlView;
    private final AnimatorSet showAllBarsAnimator;
    /* access modifiers changed from: private */
    public final Runnable showAllBarsRunnable = new C4605OooOOo0(this, 0);
    private final AnimatorSet showMainBarAnimator;
    private final List<View> shownButtons = new ArrayList();
    /* access modifiers changed from: private */
    @Nullable
    public final View timeBar;
    @Nullable
    private final ViewGroup timeView;
    private int uxState = 0;

    public C4607OooOo0(C4603OooOOOo oooOOOo) {
        C4603OooOOOo oooOOOo2 = oooOOOo;
        this.playerControlView = oooOOOo2;
        this.controlsBackground = oooOOOo2.findViewById(R.id.exo_controls_background);
        this.centerControls = (ViewGroup) oooOOOo2.findViewById(R.id.exo_center_controls);
        this.minimalControls = (ViewGroup) oooOOOo2.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) oooOOOo2.findViewById(R.id.exo_bottom_bar);
        this.bottomBar = viewGroup;
        this.timeView = (ViewGroup) oooOOOo2.findViewById(R.id.exo_time);
        View findViewById = oooOOOo2.findViewById(R.id.exo_progress);
        this.timeBar = findViewById;
        this.basicControls = (ViewGroup) oooOOOo2.findViewById(R.id.exo_basic_controls);
        this.extraControls = (ViewGroup) oooOOOo2.findViewById(R.id.exo_extra_controls);
        this.extraControlsScrollView = (ViewGroup) oooOOOo2.findViewById(R.id.exo_extra_controls_scroll_view);
        View findViewById2 = oooOOOo2.findViewById(R.id.exo_overflow_show);
        this.overflowShowButton = findViewById2;
        View findViewById3 = oooOOOo2.findViewById(R.id.exo_overflow_hide);
        if (!(findViewById2 == null || findViewById3 == null)) {
            findViewById2.setOnClickListener(new cWbN6pumKk(this, 19));
            findViewById3.setOnClickListener(new cWbN6pumKk(this, 19));
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new C4604OooOOo(this, 3));
        ofFloat.addListener(new C4606OooOOoo(this, 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new C4604OooOOo(this, 0));
        ofFloat2.addListener(new C4606OooOOoo(this, 1));
        Resources resources = oooOOOo.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.hideMainBarAnimator = animatorSet;
        animatorSet.setDuration(250);
        animatorSet.addListener(new OooOo00(this, oooOOOo2, 0));
        animatorSet.play(ofFloat).with(OooOOo0(findViewById, 0.0f, dimension)).with(OooOOo0(viewGroup, 0.0f, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.hideProgressBarAnimator = animatorSet2;
        animatorSet2.setDuration(250);
        animatorSet2.addListener(new OooOo00(this, oooOOOo2, 1));
        animatorSet2.play(OooOOo0(findViewById, dimension, dimension2)).with(OooOOo0(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.hideAllBarsAnimator = animatorSet3;
        animatorSet3.setDuration(250);
        animatorSet3.addListener(new OooOo00(this, oooOOOo2, 2));
        animatorSet3.play(ofFloat).with(OooOOo0(findViewById, 0.0f, dimension2)).with(OooOOo0(viewGroup, 0.0f, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.showMainBarAnimator = animatorSet4;
        animatorSet4.setDuration(250);
        animatorSet4.addListener(new C4606OooOOoo(this, 2));
        animatorSet4.play(ofFloat2).with(OooOOo0(findViewById, dimension, 0.0f)).with(OooOOo0(viewGroup, dimension, 0.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.showAllBarsAnimator = animatorSet5;
        animatorSet5.setDuration(250);
        animatorSet5.addListener(new C4606OooOOoo(this, 3));
        animatorSet5.play(ofFloat2).with(OooOOo0(findViewById, dimension2, 0.0f)).with(OooOOo0(viewGroup, dimension2, 0.0f));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.overflowShowAnimator = ofFloat3;
        ofFloat3.setDuration(250);
        ofFloat3.addUpdateListener(new C4604OooOOo(this, 1));
        ofFloat3.addListener(new C4606OooOOoo(this, 4));
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        this.overflowHideAnimator = ofFloat4;
        ofFloat4.setDuration(250);
        ofFloat4.addUpdateListener(new C4604OooOOo(this, 2));
        ofFloat4.addListener(new C4606OooOOoo(this, 5));
    }

    public static void BsUTWEAMAI(C4607OooOo0 oooOo0) {
        oooOo0.hideMainBarAnimator.start();
        oooOo0.OooOo0(oooOo0.hideProgressBarRunnable, 2000);
    }

    public static /* synthetic */ void DxDJysLV5r(C4607OooOo0 oooOo0, ValueAnimator valueAnimator) {
        oooOo0.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = oooOo0.controlsBackground;
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = oooOo0.centerControls;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = oooOo0.minimalControls;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    public static void HISPj7KHQ7(C4607OooOo0 oooOo0) {
        ViewGroup viewGroup = oooOo0.minimalControls;
        if (viewGroup != null) {
            viewGroup.setVisibility(oooOo0.isMinimalMode ? 0 : 4);
        }
        if (oooOo0.timeBar != null) {
            int dimensionPixelSize = oooOo0.playerControlView.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oooOo0.timeBar.getLayoutParams();
            if (marginLayoutParams != null) {
                if (oooOo0.isMinimalMode) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                oooOo0.timeBar.setLayoutParams(marginLayoutParams);
            }
            View view = oooOo0.timeBar;
            if (view instanceof C4620R7N8DF4OVS) {
                C4620R7N8DF4OVS r7n8df4ovs = (C4620R7N8DF4OVS) view;
                if (oooOo0.isMinimalMode) {
                    r7n8df4ovs.BsUTWEAMAI(true);
                } else {
                    int i = oooOo0.uxState;
                    if (i == 1) {
                        r7n8df4ovs.BsUTWEAMAI(false);
                    } else if (i != 3) {
                        r7n8df4ovs.SJowARcXwM();
                    }
                }
            }
        }
        for (View next : oooOo0.shownButtons) {
            next.setVisibility((!oooOo0.isMinimalMode || !OooOoOO(next)) ? 0 : 4);
        }
    }

    public static int OooOO0O(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    public static ObjectAnimator OooOOo0(View view, float f, float f2) {
        return ObjectAnimator.ofFloat(view, "translationY", new float[]{f, f2});
    }

    public static boolean OooOoOO(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    public static void R7N8DF4OVS(C4607OooOo0 oooOo0, View view) {
        oooOo0.OooOo0o();
        if (view.getId() == R.id.exo_overflow_show) {
            oooOo0.overflowShowAnimator.start();
        } else if (view.getId() == R.id.exo_overflow_hide) {
            oooOo0.overflowHideAnimator.start();
        }
    }

    public static /* synthetic */ void Wja3o2vx62(C4607OooOo0 oooOo0, ValueAnimator valueAnimator) {
        oooOo0.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = oooOo0.controlsBackground;
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = oooOo0.centerControls;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = oooOo0.minimalControls;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    public static void cWbN6pumKk(C4607OooOo0 oooOo0, View view, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int width = (oooOo0.playerControlView.getWidth() - oooOo0.playerControlView.getPaddingLeft()) - oooOo0.playerControlView.getPaddingRight();
        int height = (oooOo0.playerControlView.getHeight() - oooOo0.playerControlView.getPaddingBottom()) - oooOo0.playerControlView.getPaddingTop();
        int OooOO0O = OooOO0O(oooOo0.centerControls);
        ViewGroup viewGroup = oooOo0.centerControls;
        boolean z = false;
        int paddingRight = OooOO0O - (viewGroup != null ? oooOo0.centerControls.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
        ViewGroup viewGroup2 = oooOo0.centerControls;
        if (viewGroup2 == null) {
            i5 = 0;
        } else {
            i5 = viewGroup2.getHeight();
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i5 += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
        }
        ViewGroup viewGroup3 = oooOo0.centerControls;
        int paddingBottom = i5 - (viewGroup3 != null ? oooOo0.centerControls.getPaddingBottom() + viewGroup3.getPaddingTop() : 0);
        int max = Math.max(paddingRight, OooOO0O(oooOo0.overflowShowButton) + OooOO0O(oooOo0.timeView));
        ViewGroup viewGroup4 = oooOo0.bottomBar;
        if (viewGroup4 == null) {
            i6 = 0;
        } else {
            i6 = viewGroup4.getHeight();
            ViewGroup.LayoutParams layoutParams2 = viewGroup4.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                i6 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            }
        }
        boolean z2 = width <= max || height <= (i6 * 2) + paddingBottom;
        if (oooOo0.isMinimalMode != z2) {
            oooOo0.isMinimalMode = z2;
            view.post(new C4605OooOOo0(oooOo0, 1));
        }
        if (i2 - i != i4 - i3) {
            z = true;
        }
        if (!oooOo0.isMinimalMode && z) {
            view.post(new C4605OooOOo0(oooOo0, 2));
        }
    }

    public static void eyd3OXAZgV(C4607OooOo0 oooOo0) {
        int i;
        if (oooOo0.basicControls != null && oooOo0.extraControls != null) {
            int width = (oooOo0.playerControlView.getWidth() - oooOo0.playerControlView.getPaddingLeft()) - oooOo0.playerControlView.getPaddingRight();
            while (true) {
                if (oooOo0.extraControls.getChildCount() <= 1) {
                    break;
                }
                int childCount = oooOo0.extraControls.getChildCount() - 2;
                View childAt = oooOo0.extraControls.getChildAt(childCount);
                oooOo0.extraControls.removeViewAt(childCount);
                oooOo0.basicControls.addView(childAt, 0);
            }
            View view = oooOo0.overflowShowButton;
            if (view != null) {
                view.setVisibility(8);
            }
            int OooOO0O = OooOO0O(oooOo0.timeView);
            int childCount2 = oooOo0.basicControls.getChildCount() - 1;
            for (int i2 = 0; i2 < childCount2; i2++) {
                OooOO0O += OooOO0O(oooOo0.basicControls.getChildAt(i2));
            }
            if (OooOO0O > width) {
                View view2 = oooOo0.overflowShowButton;
                if (view2 != null) {
                    view2.setVisibility(0);
                    OooOO0O += OooOO0O(oooOo0.overflowShowButton);
                }
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    View childAt2 = oooOo0.basicControls.getChildAt(i3);
                    OooOO0O -= OooOO0O(childAt2);
                    arrayList.add(childAt2);
                    if (OooOO0O <= width) {
                        break;
                    }
                }
                if (!arrayList.isEmpty()) {
                    oooOo0.basicControls.removeViews(0, arrayList.size());
                    for (i = 0; i < arrayList.size(); i++) {
                        oooOo0.extraControls.addView((View) arrayList.get(i), oooOo0.extraControls.getChildCount() - 1);
                    }
                    return;
                }
                return;
            }
            ViewGroup viewGroup = oooOo0.extraControlsScrollView;
            if (viewGroup != null && viewGroup.getVisibility() == 0 && !oooOo0.overflowHideAnimator.isStarted()) {
                oooOo0.overflowShowAnimator.cancel();
                oooOo0.overflowHideAnimator.start();
            }
        }
    }

    public final void OooO(float f) {
        ViewGroup viewGroup = this.extraControlsScrollView;
        if (viewGroup != null) {
            this.extraControlsScrollView.setTranslationX((float) ((int) ((1.0f - f) * ((float) viewGroup.getWidth()))));
        }
        ViewGroup viewGroup2 = this.timeView;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.basicControls;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    public final boolean OooOO0(View view) {
        return view != null && this.shownButtons.contains(view);
    }

    public final void OooOO0o() {
        int i = this.uxState;
        if (i != 3 && i != 2) {
            OooOo0O();
            if (!this.animationEnabled) {
                OooOoO(2);
            } else if (this.uxState == 1) {
                OooOOOO();
            } else {
                OooOOO0();
            }
        }
    }

    public final void OooOOO() {
        int i = this.uxState;
        if (i != 3 && i != 2) {
            OooOo0O();
            OooOoO(2);
        }
    }

    public final void OooOOO0() {
        this.hideAllBarsAnimator.start();
    }

    public final void OooOOOO() {
        this.hideProgressBarAnimator.start();
    }

    public final boolean OooOOOo() {
        return this.uxState == 0 && this.playerControlView.Oooo000();
    }

    public final void OooOOo() {
        this.playerControlView.addOnLayoutChangeListener(this.onLayoutChangeListener);
    }

    public final void OooOOoo() {
        this.playerControlView.removeOnLayoutChangeListener(this.onLayoutChangeListener);
    }

    public final void OooOo(boolean z) {
        this.animationEnabled = z;
    }

    public final void OooOo0(Runnable runnable, long j) {
        if (j >= 0) {
            this.playerControlView.postDelayed(runnable, j);
        }
    }

    public final void OooOo00(int i, int i2, int i3, int i4) {
        View view = this.controlsBackground;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void OooOo0O() {
        this.playerControlView.removeCallbacks(this.hideControllerRunnable);
        this.playerControlView.removeCallbacks(this.hideAllBarsRunnable);
        this.playerControlView.removeCallbacks(this.hideMainBarRunnable);
        this.playerControlView.removeCallbacks(this.hideProgressBarRunnable);
    }

    public final void OooOo0o() {
        if (this.uxState != 3) {
            OooOo0O();
            int showTimeoutMs = this.playerControlView.getShowTimeoutMs();
            if (showTimeoutMs <= 0) {
                return;
            }
            if (!this.animationEnabled) {
                OooOo0(this.hideControllerRunnable, (long) showTimeoutMs);
            } else if (this.uxState == 1) {
                OooOo0(this.hideProgressBarRunnable, 2000);
            } else {
                OooOo0(this.hideMainBarRunnable, (long) showTimeoutMs);
            }
        }
    }

    public final void OooOoO(int i) {
        int i2 = this.uxState;
        this.uxState = i;
        if (i == 2) {
            this.playerControlView.setVisibility(8);
        } else if (i2 == 2) {
            this.playerControlView.setVisibility(0);
        }
        if (i2 != i) {
            this.playerControlView.Oooo00O();
        }
    }

    public final void OooOoO0(View view, boolean z) {
        if (view != null) {
            if (!z) {
                view.setVisibility(8);
                this.shownButtons.remove(view);
                return;
            }
            if (!this.isMinimalMode || !OooOoOO(view)) {
                view.setVisibility(0);
            } else {
                view.setVisibility(4);
            }
            this.shownButtons.add(view);
        }
    }

    public final void OooOoo() {
        if (!this.animationEnabled) {
            OooOoO(0);
            OooOo0o();
            return;
        }
        int i = this.uxState;
        if (i == 1) {
            this.showMainBarAnimator.start();
        } else if (i == 2) {
            this.showAllBarsAnimator.start();
        } else if (i == 3) {
            this.needToShowBars = true;
        } else if (i == 4) {
            return;
        }
        OooOo0o();
    }

    public final void OooOoo0() {
        if (!this.playerControlView.Oooo000()) {
            this.playerControlView.setVisibility(0);
            this.playerControlView.Oooo0OO();
            this.playerControlView.Oooo0();
        }
        OooOoo();
    }
}
