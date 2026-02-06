package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0724SJowARcXwM;
import oOOO0O0O.OoooO0.C0725Wja3o2vx62;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public class ActionBarContextView extends C0725Wja3o2vx62 {
    private View mClose;
    private View mCloseButton;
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

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.DxDJysLV5r, R.attr.actionModeStyle, 0));
        setBackground(o0000ooo.cWbN6pumKk(0));
        this.mTitleStyleRes = o0000ooo.OooO0o0(5, 0);
        this.mSubtitleStyleRes = o0000ooo.OooO0o0(4, 0);
        this.o0000Oo0 = o0000ooo.OooO0Oo(3, 0);
        this.mCloseItemLayout = o0000ooo.OooO0o0(2, R.layout.abc_action_mode_close_item_material);
        o0000ooo.OooOOO0();
    }

    public final void OooO00o() {
        removeAllViews();
        this.mCustomView = null;
        this.o0000OOO = null;
        this.o0000OOo = null;
        View view = this.mCloseButton;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public final boolean OyIbF7L6XB() {
        return this.mTitleOptional;
    }

    public final void R7N8DF4OVS() {
        if (this.mClose == null) {
            OooO00o();
        }
    }

    public final void SJowARcXwM() {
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
        boolean z = !TextUtils.isEmpty(this.mTitle);
        boolean z2 = !TextUtils.isEmpty(this.mSubtitle);
        int i = 8;
        this.mSubtitleView.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout2 = this.mTitleLayout;
        if (z || z2) {
            i = 0;
        }
        linearLayout2.setVisibility(i);
        if (this.mTitleLayout.getParent() == null) {
            addView(this.mTitleLayout);
        }
    }

    public final void cWbN6pumKk(C0585eyd3OXAZgV eyd3oxazgv) {
        View view = this.mClose;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.mCloseItemLayout, this, false);
            this.mClose = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.mClose);
        }
        View findViewById = this.mClose.findViewById(R.id.action_mode_close_button);
        this.mCloseButton = findViewById;
        findViewById.setOnClickListener(new C0463HISPj7KHQ7(eyd3oxazgv, 3));
        C0744OooO0Oo eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooO0oo();
            C0724SJowARcXwM sJowARcXwM = wja3o2vx62.o0000o0;
            if (sJowARcXwM != null) {
                sJowARcXwM.HISPj7KHQ7();
            }
        }
        Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(getContext());
        this.o0000OOo = wja3o2vx622;
        wja3o2vx622.OooOOO0();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eyd3OXAZgV.eyd3OXAZgV(this.o0000OOo, this.o0000OO);
        ActionMenuView actionMenuView = (ActionMenuView) this.o0000OOo.OooO0o0(this);
        this.o0000OOO = actionMenuView;
        actionMenuView.setBackground((Drawable) null);
        addView(this.o0000OOO, layoutParams);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.o0000Oo != null ? this.o0000OO0.HISPj7KHQ7 : getVisibility();
    }

    public int getContentHeight() {
        return this.o0000Oo0;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooO0oo();
            C0724SJowARcXwM sJowARcXwM = this.o0000OOo.o0000o0;
            if (sJowARcXwM != null) {
                sJowARcXwM.HISPj7KHQ7();
            }
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.mClose;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mClose.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int DxDJysLV5r = C0725Wja3o2vx62.DxDJysLV5r(this.mClose, z2, i7, paddingTop, paddingTop2) + i7;
            paddingRight = z2 ? DxDJysLV5r - i6 : DxDJysLV5r + i6;
        }
        LinearLayout linearLayout = this.mTitleLayout;
        if (!(linearLayout == null || this.mCustomView != null || linearLayout.getVisibility() == 8)) {
            paddingRight += C0725Wja3o2vx62.DxDJysLV5r(this.mTitleLayout, z2, paddingRight, paddingTop, paddingTop2);
        }
        View view2 = this.mCustomView;
        if (view2 != null) {
            C0725Wja3o2vx62.DxDJysLV5r(view2, z2, paddingRight, paddingTop, paddingTop2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.o0000OOO;
        if (actionMenuView != null) {
            C0725Wja3o2vx62.DxDJysLV5r(actionMenuView, !z2, paddingLeft, paddingTop, paddingTop2);
        }
    }

    public final void onMeasure(int i, int i2) {
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i2) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int i4 = this.o0000Oo0;
            if (i4 <= 0) {
                i4 = View.MeasureSpec.getSize(i2);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i5 = i4 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
            View view = this.mClose;
            if (view != null) {
                int eyd3OXAZgV = C0725Wja3o2vx62.eyd3OXAZgV(paddingLeft, view, makeMeasureSpec);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mClose.getLayoutParams();
                paddingLeft = eyd3OXAZgV - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.o0000OOO;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = C0725Wja3o2vx62.eyd3OXAZgV(paddingLeft, this.o0000OOO, makeMeasureSpec);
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
                    paddingLeft = C0725Wja3o2vx62.eyd3OXAZgV(paddingLeft, linearLayout, makeMeasureSpec);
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
            if (this.o0000Oo0 <= 0) {
                int childCount = getChildCount();
                int i9 = 0;
                for (int i10 = 0; i10 < childCount; i10++) {
                    int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i9) {
                        i9 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i9);
                return;
            }
            setMeasuredDimension(size, i4);
        } else {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public void setContentHeight(int i) {
        this.o0000Oo0 = i;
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
        SJowARcXwM();
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        SJowARcXwM();
        C1550OoooOo0.OooO0o(this, charSequence);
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
}
