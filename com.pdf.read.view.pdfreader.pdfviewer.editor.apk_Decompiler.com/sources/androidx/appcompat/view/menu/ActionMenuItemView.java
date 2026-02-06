package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0665OooO0O0;
import oOOO0O0O.OoooO0.C0669OooO0o0;
import oOOO0O0O.OoooO0.o0000O;
import oOOO0O0O.OoooO0.o0OoOo0;
import oOOO0O0O.OoooO00.C0751OooOOo0;
import oOOO0O0O.OoooO00.C0755Wja3o2vx62;
import oOOO0O0O.OoooO00.OooO0OO;
import oOOO0O0O.OoooO00.OooO0o;

public class ActionMenuItemView extends AppCompatTextView implements C0751OooOOo0, View.OnClickListener, C0669OooO0o0 {
    private static final int MAX_ICON_SIZE = 32;
    private static final String TAG = "ActionMenuItemView";
    private boolean mAllowTextWithIcon = OyIbF7L6XB();
    private boolean mExpandedFormat;
    private o0OoOo0 mForwardingListener;
    private Drawable mIcon;
    private int mMaxIconSize;
    private int mMinWidth;
    private int mSavedPaddingLeft;
    private CharSequence mTitle;
    public OooO0OO o0000OO;
    public OooO0o o0000OO0;
    public C0755Wja3o2vx62 o0000OOO;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.eyd3OXAZgV, 0, 0);
        this.mMinWidth = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.mMaxIconSize = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.mSavedPaddingLeft = -1;
        setSaveEnabled(false);
    }

    public final boolean DxDJysLV5r() {
        return true;
    }

    public final boolean HISPj7KHQ7() {
        return !TextUtils.isEmpty(getText());
    }

    public final void OooO00o() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.mTitle);
        if (this.mIcon != null && (!this.o0000OO0.OooOOO0() || (!this.mAllowTextWithIcon && !this.mExpandedFormat))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.mTitle : null);
        CharSequence contentDescription = this.o0000OO0.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.o0000OO0.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.o0000OO0.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z3) {
                charSequence = this.o0000OO0.getTitle();
            }
            o0000O.HISPj7KHQ7(this, charSequence);
            return;
        }
        o0000O.HISPj7KHQ7(this, tooltipText);
    }

    public final boolean OyIbF7L6XB() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final boolean Wja3o2vx62() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.o0000OO0.getIcon() == null;
    }

    public final void eyd3OXAZgV(OooO0o oooO0o) {
        this.o0000OO0 = oooO0o;
        setIcon(oooO0o.getIcon());
        setTitle(oooO0o.SJowARcXwM(this));
        setId(oooO0o.getItemId());
        setVisibility(oooO0o.isVisible() ? 0 : 8);
        setEnabled(oooO0o.isEnabled());
        if (oooO0o.hasSubMenu() && this.mForwardingListener == null) {
            this.mForwardingListener = new C0665OooO0O0(this);
        }
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public OooO0o getItemData() {
        return this.o0000OO0;
    }

    public final void onClick(View view) {
        OooO0OO oooO0OO = this.o0000OO;
        if (oooO0OO != null) {
            oooO0OO.HISPj7KHQ7(this.o0000OO0);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mAllowTextWithIcon = OyIbF7L6XB();
        OooO00o();
    }

    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.mSavedPaddingLeft) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.mMinWidth) : this.mMinWidth;
        if (mode != 1073741824 && this.mMinWidth > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (!z && this.mIcon != null) {
            super.setPadding((getMeasuredWidth() - this.mIcon.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o0OoOo0 o0oooo0;
        if (!this.o0000OO0.hasSubMenu() || (o0oooo0 = this.mForwardingListener) == null || !o0oooo0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.mExpandedFormat != z) {
            this.mExpandedFormat = z;
            OooO0o oooO0o = this.o0000OO0;
            if (oooO0o != null) {
                oooO0o.o0000OO0.OooOOOO();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.mMaxIconSize;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i) / ((float) intrinsicWidth)));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i) / ((float) intrinsicHeight)));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        OooO00o();
    }

    public void setItemInvoker(OooO0OO oooO0OO) {
        this.o0000OO = oooO0OO;
    }

    public final void setPadding(int i, int i2, int i3, int i4) {
        this.mSavedPaddingLeft = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(C0755Wja3o2vx62 wja3o2vx62) {
        this.o0000OOO = wja3o2vx62;
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        OooO00o();
    }
}
