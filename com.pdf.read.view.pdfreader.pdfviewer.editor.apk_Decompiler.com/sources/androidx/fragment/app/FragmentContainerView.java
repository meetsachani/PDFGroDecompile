package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o000ooOO.C1821HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class FragmentContainerView extends FrameLayout {
    private View.OnApplyWindowInsetsListener applyWindowInsetsListener;
    private final List<View> disappearingFragmentChildren = new ArrayList();
    private boolean drawDisappearingViewsFirst = true;
    private final List<View> transitioningFragmentViews = new ArrayList();

    public FragmentContainerView(Context context) {
        super(context);
    }

    public final void HISPj7KHQ7(View view) {
        if (this.transitioningFragmentViews.contains(view)) {
            this.disappearingFragmentChildren.add(view);
        }
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof Fragment ? (Fragment) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        oo0o0Oo oo0o0oo;
        C8255OooO0o0.OooOOO0(windowInsets, "insets");
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO((View) null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.applyWindowInsetsListener;
        if (onApplyWindowInsetsListener != null) {
            C8255OooO0o0.OooOO0(onApplyWindowInsetsListener);
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            C8255OooO0o0.OooOO0o(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            oo0o0oo = oo0o0Oo.OooOOO((View) null, onApplyWindowInsets);
        } else {
            oo0o0oo = C1550OoooOo0.OyIbF7L6XB(this, OooOOO);
        }
        C8255OooO0o0.OooOO0o(oo0o0oo, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!oo0o0oo.OooO0oo()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1550OoooOo0.eyd3OXAZgV(getChildAt(i), oo0o0oo);
            }
        }
        return windowInsets;
    }

    public final void dispatchDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        if (this.drawDisappearingViewsFirst) {
            for (View drawChild : this.disappearingFragmentChildren) {
                super.drawChild(canvas, drawChild, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        C8255OooO0o0.OooOOO0(view, "child");
        if (!this.drawDisappearingViewsFirst || !(!this.disappearingFragmentChildren.isEmpty()) || !this.disappearingFragmentChildren.contains(view)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void endViewTransition(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.transitioningFragmentViews.remove(view);
        if (this.disappearingFragmentChildren.remove(view)) {
            this.drawDisappearingViewsFirst = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        OooOO0O oooOO0O;
        View view = this;
        while (true) {
            fragmentActivity = null;
            if (view == null) {
                fragment = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            fragment = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment != null) {
                break;
            }
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (fragment == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (fragmentActivity != null) {
                oooOO0O = fragmentActivity.getSupportFragmentManager();
            } else {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
        } else if (fragment.isAdded()) {
            oooOO0O = fragment.getChildFragmentManager();
        } else {
            throw new IllegalStateException("The Fragment " + fragment + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        return oooOO0O.Oooo000(getId());
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "insets");
        return windowInsets;
    }

    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View childAt = getChildAt(childCount);
                C8255OooO0o0.OooOO0o(childAt, "view");
                HISPj7KHQ7(childAt);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    public final void removeView(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        HISPj7KHQ7(view);
        super.removeView(view);
    }

    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        C8255OooO0o0.OooOO0o(childAt, "view");
        HISPj7KHQ7(childAt);
        super.removeViewAt(i);
    }

    public final void removeViewInLayout(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        HISPj7KHQ7(view);
        super.removeViewInLayout(view);
    }

    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            C8255OooO0o0.OooOO0o(childAt, "view");
            HISPj7KHQ7(childAt);
        }
        super.removeViews(i, i2);
    }

    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            C8255OooO0o0.OooOO0o(childAt, "view");
            HISPj7KHQ7(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.drawDisappearingViewsFirst = z;
    }

    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        C8255OooO0o0.OooOOO0(onApplyWindowInsetsListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.applyWindowInsetsListener = onApplyWindowInsetsListener;
    }

    public final void startViewTransition(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (view.getParent() == this) {
            this.transitioningFragmentViews.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        C8255OooO0o0.OooOOO0(context, "context");
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1821HISPj7KHQ7.Wja3o2vx62, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, OooOO0O oooOO0O) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
        C8255OooO0o0.OooOOO0(oooOO0O, "fm");
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1821HISPj7KHQ7.Wja3o2vx62, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        Fragment Oooo000 = oooOO0O.Oooo000(id);
        if (classAttribute != null && Oooo000 == null) {
            if (id == -1) {
                throw new IllegalStateException(OooOOO0.OooO00o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            Fragment Wja3o2vx62 = oooOO0O.Oooo0o0().Wja3o2vx62(context.getClassLoader(), classAttribute);
            C8255OooO0o0.OooOO0o(Wja3o2vx62, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            Wja3o2vx62.mFragmentId = id;
            Wja3o2vx62.mContainerId = id;
            Wja3o2vx62.mTag = string;
            Wja3o2vx62.mFragmentManager = oooOO0O;
            Wja3o2vx62.mHost = oooOO0O.Oooo0oO();
            Wja3o2vx62.onInflate(context, attributeSet, (Bundle) null);
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
            hISPj7KHQ7.OooO0oO = true;
            Wja3o2vx62.mContainer = this;
            hISPj7KHQ7.eyd3OXAZgV(getId(), Wja3o2vx62, string, 1);
            if (!hISPj7KHQ7.cWbN6pumKk) {
                hISPj7KHQ7.SJowARcXwM = false;
                hISPj7KHQ7.OooO0oo.OooOoo0(hISPj7KHQ7, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        oooOO0O.OoooooO(this);
    }
}
