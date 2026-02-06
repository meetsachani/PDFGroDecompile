package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.C0347OooO0o0;
import androidx.compose.runtime.Recomposer$State;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000Oo0.C1265OoooooO;
import oOOO0O0O.o0000Oo0.C1266Ooooooo;
import oOOO0O0O.o0000Oo0.C1272ooOO;
import oOOO0O0O.o0000Oo0.o000000O;
import oOOO0O0O.o000o00o.C1594HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 extends ViewGroup {
    private WeakReference<C3002OooO0Oo> cachedViewTreeCompositionContext;
    private C3001OooO0OO composition;
    private boolean creatingComposition;
    private Function0<Unit> disposeViewCompositionStrategy;
    private C3002OooO0Oo parentContext;
    private IBinder previousAttachedWindowToken;
    private boolean showLayoutBounds;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        setClipChildren(false);
        setClipToPadding(false);
        C1265OoooooO ooooooO = new C1265OoooooO(this);
        addOnAttachStateChangeListener(ooooooO);
        C1266Ooooooo ooooooo = new C1266Ooooooo(this);
        C1594HISPj7KHQ7.Wja3o2vx62(this).HISPj7KHQ7(ooooooo);
        this.disposeViewCompositionStrategy = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, ooooooO, ooooooo);
    }

    public static boolean SJowARcXwM(C3002OooO0Oo oooO0Oo) {
        return !(oooO0Oo instanceof C0347OooO0o0) || ((Recomposer$State) ((C7031OooOo0o) ((C0347OooO0o0) oooO0Oo).OoooO0()).getValue()).compareTo(Recomposer$State.ShuttingDown) > 0;
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(C3002OooO0Oo oooO0Oo) {
        if (this.parentContext != oooO0Oo) {
            this.parentContext = oooO0Oo;
            if (oooO0Oo != null) {
                this.cachedViewTreeCompositionContext = null;
            }
            C3001OooO0OO oooO0OO = this.composition;
            if (oooO0OO != null) {
                oooO0OO.dispose();
                this.composition = null;
                if (isAttachedToWindow()) {
                    BsUTWEAMAI();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.cachedViewTreeCompositionContext = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void BsUTWEAMAI() {
        if (this.composition == null) {
            try {
                this.creatingComposition = true;
                this.composition = o000000O.HISPj7KHQ7(this, OyIbF7L6XB(), new androidx.compose.runtime.internal.HISPj7KHQ7(-656146368, new AbstractComposeView$ensureCompositionCreated$1(this), true));
                this.creatingComposition = false;
            } catch (Throwable th) {
                this.creatingComposition = false;
                throw th;
            }
        }
    }

    public final void DxDJysLV5r() {
        C3001OooO0OO oooO0OO = this.composition;
        if (oooO0OO != null) {
            oooO0OO.dispose();
        }
        this.composition = null;
        requestLayout();
    }

    public abstract void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i);

    public final C3002OooO0Oo OyIbF7L6XB() {
        C3002OooO0Oo oooO0Oo;
        C3002OooO0Oo oooO0Oo2 = this.parentContext;
        if (oooO0Oo2 == null) {
            C3002OooO0Oo Wja3o2vx62 = OooOO0O.Wja3o2vx62(this);
            if (Wja3o2vx62 == null) {
                ViewParent parent = getParent();
                while (Wja3o2vx62 == null && (parent instanceof View)) {
                    Wja3o2vx62 = OooOO0O.Wja3o2vx62((View) parent);
                    parent = parent.getParent();
                }
            }
            C3002OooO0Oo oooO0Oo3 = null;
            if (Wja3o2vx62 != null) {
                C3002OooO0Oo oooO0Oo4 = SJowARcXwM(Wja3o2vx62) ? Wja3o2vx62 : null;
                if (oooO0Oo4 != null) {
                    this.cachedViewTreeCompositionContext = new WeakReference<>(oooO0Oo4);
                }
            } else {
                Wja3o2vx62 = null;
            }
            if (oooO0Oo2 == null) {
                WeakReference<C3002OooO0Oo> weakReference = this.cachedViewTreeCompositionContext;
                if (weakReference == null || (oooO0Oo2 = weakReference.get()) == null || !SJowARcXwM(oooO0Oo2)) {
                    oooO0Oo2 = null;
                }
                if (oooO0Oo2 == null) {
                    if (isAttachedToWindow()) {
                        ViewParent parent2 = getParent();
                        View view = this;
                        while (parent2 instanceof View) {
                            View view2 = (View) parent2;
                            if (view2.getId() == 16908290) {
                                break;
                            }
                            view = view2;
                            parent2 = view2.getParent();
                        }
                        C3002OooO0Oo Wja3o2vx622 = OooOO0O.Wja3o2vx62(view);
                        if (Wja3o2vx622 == null) {
                            oooO0Oo = OooO.HISPj7KHQ7(view);
                        } else if (Wja3o2vx622 instanceof C0347OooO0o0) {
                            oooO0Oo = (C0347OooO0o0) Wja3o2vx622;
                        } else {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                        }
                        if (SJowARcXwM(oooO0Oo2)) {
                            oooO0Oo3 = oooO0Oo2;
                        }
                        if (oooO0Oo3 != null) {
                            this.cachedViewTreeCompositionContext = new WeakReference<>(oooO0Oo3);
                        }
                    } else {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                }
            }
        }
        return oooO0Oo2;
    }

    public void R7N8DF4OVS(int i, int i2, int i3, int i4, boolean z) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public final void Wja3o2vx62() {
        if (!this.creatingComposition) {
            throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
        }
    }

    public final void addView(View view) {
        Wja3o2vx62();
        super.addView(view);
    }

    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Wja3o2vx62();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public void cWbN6pumKk(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final void eyd3OXAZgV() {
        if (this.parentContext != null || isAttachedToWindow()) {
            BsUTWEAMAI();
            return;
        }
        throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
    }

    public final boolean getHasComposition() {
        return this.composition != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            BsUTWEAMAI();
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        R7N8DF4OVS(i, i2, i3, i4, z);
    }

    public final void onMeasure(int i, int i2) {
        BsUTWEAMAI();
        cWbN6pumKk(i, i2);
    }

    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    public final void setParentCompositionContext(C3002OooO0Oo oooO0Oo) {
        setParentContext(oooO0Oo);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((eyd3OXAZgV) ((C1208OooOo0O) childAt)).setShowLayoutBounds(z);
        }
    }

    public final void setViewCompositionStrategy(C1272ooOO oooo) {
        C8255OooO0o0.OooOOO0(oooo, "strategy");
        Function0<Unit> function0 = this.disposeViewCompositionStrategy;
        if (function0 != null) {
            function0.invoke();
        }
        C1265OoooooO ooooooO = new C1265OoooooO(this);
        addOnAttachStateChangeListener(ooooooO);
        C1266Ooooooo ooooooo = new C1266Ooooooo(this);
        C1594HISPj7KHQ7.Wja3o2vx62(this).HISPj7KHQ7(ooooooo);
        this.disposeViewCompositionStrategy = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, ooooooO, ooooooo);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void addView(View view, int i) {
        Wja3o2vx62();
        super.addView(view, i);
    }

    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        Wja3o2vx62();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    public final void addView(View view, int i, int i2) {
        Wja3o2vx62();
        super.addView(view, i, i2);
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Wja3o2vx62();
        super.addView(view, layoutParams);
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Wja3o2vx62();
        super.addView(view, i, layoutParams);
    }
}
