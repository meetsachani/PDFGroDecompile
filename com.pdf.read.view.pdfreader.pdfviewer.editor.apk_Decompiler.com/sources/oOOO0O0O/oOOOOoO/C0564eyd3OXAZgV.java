package oOOO0O0O.OooOooo;

import android.content.Context;
import android.supportv1.v7.appcompat.R;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.OooOoo.C0479BsUTWEAMAI;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0564eyd3OXAZgV extends C0562Wja3o2vx62 {
    private static final String TAG = "ActionBarContextView";
    private View mClose;
    private int mCloseItemLayout;
    private View mCustomView;
    private CharSequence mSubtitle;
    private int mSubtitleStyleRes;
    private TextView mSubtitleView;
    private CharSequence mTitle;
    private LinearLayout mTitleLayout;
    private boolean mTitleOptional;
    private int mTitleStyleRes;
    private TextView mTitleView;

    public C0564eyd3OXAZgV(Context context) {
        this(context, 0);
    }

    public final void BsUTWEAMAI() {
        if (this.mTitleLayout == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.mTitleLayout = linearLayout;
            this.mTitleView = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.mSubtitleView = (TextView) this.mTitleLayout.findViewById(R.id.action_bar_subtitle);
            if (this.mTitleStyleRes != 0) {
                this.mTitleView.setTextAppearance(getContext(), this.mTitleStyleRes);
            }
            if (this.mSubtitleStyleRes != 0) {
                this.mSubtitleView.setTextAppearance(getContext(), this.mSubtitleStyleRes);
            }
        }
        this.mTitleView.setText(this.mTitle);
        this.mSubtitleView.setText(this.mSubtitle);
        boolean isEmpty = TextUtils.isEmpty(this.mTitle);
        boolean z = !TextUtils.isEmpty(this.mSubtitle);
        int i = 0;
        this.mSubtitleView.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout2 = this.mTitleLayout;
        if (!(!isEmpty) && !z) {
            i = 8;
        }
        linearLayout2.setVisibility(i);
        if (this.mTitleLayout.getParent() == null) {
            addView(this.mTitleLayout);
        }
    }

    public final void DxDJysLV5r(C0479BsUTWEAMAI bsUTWEAMAI) {
        View view;
        View view2 = this.mClose;
        if (view2 != null) {
            if (view2.getParent() == null) {
                view = this.mClose;
            }
            this.mClose.findViewById(R.id.action_mode_close_button).setOnClickListener(new C0463HISPj7KHQ7(bsUTWEAMAI, 1));
            C0500cWbN6pumKk DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r();
            C0563cWbN6pumKk cwbn6pumkk = new C0563cWbN6pumKk(getContext());
            this.o0000OO0 = cwbn6pumkk;
            cwbn6pumkk.OyIbF7L6XB();
            new ViewGroup.LayoutParams(-2, -1);
            DxDJysLV5r.eyd3OXAZgV(this.o0000OO0, this.o0000OOO);
            this.o0000OO0.cWbN6pumKk(this);
            throw null;
        }
        view = LayoutInflater.from(getContext()).inflate(this.mCloseItemLayout, this, false);
        this.mClose = view;
        addView(view);
        this.mClose.findViewById(R.id.action_mode_close_button).setOnClickListener(new C0463HISPj7KHQ7(bsUTWEAMAI, 1));
        C0500cWbN6pumKk DxDJysLV5r2 = bsUTWEAMAI.DxDJysLV5r();
        C0563cWbN6pumKk cwbn6pumkk2 = new C0563cWbN6pumKk(getContext());
        this.o0000OO0 = cwbn6pumkk2;
        cwbn6pumkk2.OyIbF7L6XB();
        new ViewGroup.LayoutParams(-2, -1);
        DxDJysLV5r2.eyd3OXAZgV(this.o0000OO0, this.o0000OOO);
        this.o0000OO0.cWbN6pumKk(this);
        throw null;
    }

    public final boolean R7N8DF4OVS() {
        return this.mTitleOptional;
    }

    public final void cWbN6pumKk() {
        removeAllViews();
        this.mCustomView = null;
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        if (this.o0000Oo0 == null) {
            return getVisibility();
        }
        this.o0000OOo.getClass();
        return 0;
    }

    public int getContentHeight() {
        return this.o0000OO;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0563cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.getClass();
        }
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(C0564eyd3OXAZgV.class.getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.mTitle);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = o0OOO0o.HISPj7KHQ7;
        int i6 = C0456R7N8DF4OVS.HISPj7KHQ7;
        boolean z2 = true;
        if (getLayoutDirection() != 1) {
            z2 = false;
        }
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.mClose;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mClose.getLayoutParams();
            int i7 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i8 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i9 = z2 ? paddingRight - i7 : paddingRight + i7;
            int eyd3OXAZgV = C0562Wja3o2vx62.eyd3OXAZgV(this.mClose, z2, i9, paddingTop, paddingTop2) + i9;
            paddingRight = z2 ? eyd3OXAZgV - i8 : eyd3OXAZgV + i8;
        }
        LinearLayout linearLayout = this.mTitleLayout;
        if (!(linearLayout == null || this.mCustomView != null || linearLayout.getVisibility() == 8)) {
            paddingRight += C0562Wja3o2vx62.eyd3OXAZgV(this.mTitleLayout, z2, paddingRight, paddingTop, paddingTop2);
        }
        View view2 = this.mCustomView;
        if (view2 != null) {
            C0562Wja3o2vx62.eyd3OXAZgV(view2, z2, paddingRight, paddingTop, paddingTop2);
        }
        if (z2) {
            getPaddingLeft();
        } else {
            getPaddingRight();
        }
    }

    public final void onMeasure(int i, int i2) {
        Class<C0564eyd3OXAZgV> cls = C0564eyd3OXAZgV.class;
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(cls.getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.o0000OO;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.mClose;
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), makeMeasureSpec);
                int max = Math.max(0, paddingLeft - view.getMeasuredWidth());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mClose.getLayoutParams();
                paddingLeft = max - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            LinearLayout linearLayout = this.mTitleLayout;
            if (linearLayout != null && this.mCustomView == null) {
                if (this.mTitleOptional) {
                    this.mTitleLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.mTitleLayout.getMeasuredWidth();
                    boolean z = measuredWidth <= paddingLeft;
                    if (z) {
                        paddingLeft -= measuredWidth;
                    }
                    this.mTitleLayout.setVisibility(z ? 0 : 8);
                } else {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), makeMeasureSpec);
                    paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
                }
            }
            View view2 = this.mCustomView;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i6 = layoutParams.width;
                int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i6 >= 0) {
                    paddingLeft = Math.min(i6, paddingLeft);
                }
                int i8 = layoutParams.height;
                if (i8 == -2) {
                    i3 = Integer.MIN_VALUE;
                }
                if (i8 >= 0) {
                    i5 = Math.min(i8, i5);
                }
                this.mCustomView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(i5, i3));
            }
            if (this.o0000OO <= 0) {
                int childCount = getChildCount();
                i4 = 0;
                for (int i9 = 0; i9 < childCount; i9++) {
                    int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i4) {
                        i4 = measuredHeight;
                    }
                }
            }
            setMeasuredDimension(size, i4);
        } else {
            throw new IllegalStateException(cls.getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public void setContentHeight(int i) {
        this.o0000OO = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.mCustomView;
        if (view2 != null) {
            removeView(view2);
        }
        this.mCustomView = view;
        if (!(view == null || (linearLayout = this.mTitleLayout) == null)) {
            removeView(linearLayout);
            this.mTitleLayout = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.mSubtitle = charSequence;
        BsUTWEAMAI();
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        BsUTWEAMAI();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.mTitleOptional) {
            requestLayout();
        }
        this.mTitleOptional = z;
    }

    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public C0564eyd3OXAZgV(Context context, int i) {
        this(context, R.attr.actionModeStyle, 0);
    }

    public C0564eyd3OXAZgV(Context context, int i, int i2) {
        super(context, i);
        oo000o OooO0oO = oo000o.OooO0oO(context, (AttributeSet) null, R.styleable.ActionMode, i, 0);
        C0456R7N8DF4OVS.eyd3OXAZgV(this, OooO0oO.BsUTWEAMAI(R.styleable.ActionMode_background));
        this.mTitleStyleRes = OooO0oO.OooO00o(R.styleable.ActionMode_titleTextStyle, 0);
        this.mSubtitleStyleRes = OooO0oO.OooO00o(R.styleable.ActionMode_subtitleTextStyle, 0);
        this.o0000OO = OooO0oO.OyIbF7L6XB(R.styleable.ActionMode_height, 0);
        this.mCloseItemLayout = OooO0oO.OooO00o(R.styleable.ActionMode_closeItemLayout, R.layout.abc_action_mode_close_item_material);
        OooO0oO.OooO0oo();
    }
}
