package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.OooOoO0  reason: case insensitive filesystem */
public final class C0525OooOoO0 extends Spinner {
    private static final int[] ATTRS_ANDROID_SPINNERMODE = {16843505};
    private static final int MAX_ITEMS_MEASURED = 15;
    private static final int MODE_DIALOG = 0;
    private static final int MODE_DROPDOWN = 1;
    private static final int MODE_THEME = -1;
    private static final String TAG = "AppCompatSpinner";
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private C0537Oooo0o0 mForwardingListener;
    private final Context mPopupContext;
    private final boolean mPopupSet;
    private SpinnerAdapter mTempAdapter;
    public final OooOo o0000OO;
    public int o0000OO0;
    public final Rect o0000OOO;

    public C0525OooOoO0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.spinnerStyle);
    }

    public final int HISPj7KHQ7(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i2 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i = Math.max(i, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i;
        }
        Rect rect = this.o0000OOO;
        drawable.getPadding(rect);
        return i + rect.left + rect.right;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.HISPj7KHQ7();
        }
    }

    public int getDropDownHorizontalOffset() {
        OooOo oooOo = this.o0000OO;
        return oooOo != null ? oooOo.DxDJysLV5r() : super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        OooOo oooOo = this.o0000OO;
        return oooOo != null ? oooOo.R7N8DF4OVS() : super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        return this.o0000OO != null ? this.o0000OO0 : super.getDropDownWidth();
    }

    public Drawable getPopupBackground() {
        OooOo oooOo = this.o0000OO;
        return oooOo != null ? oooOo.DxDJysLV5r.getBackground() : super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.o0000OO != null ? this.mPopupContext : super.getPopupContext();
    }

    public CharSequence getPrompt() {
        OooOo oooOo = this.o0000OO;
        return oooOo != null ? oooOo.OooOOO0() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.eyd3OXAZgV();
        }
        return null;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooOo oooOo = this.o0000OO;
        if (oooOo != null && oooOo.DxDJysLV5r.isShowing()) {
            oooOo.dismiss();
        }
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.o0000OO != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), HISPj7KHQ7(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0537Oooo0o0 oooo0o0 = this.mForwardingListener;
        if (oooo0o0 == null || !oooo0o0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean performClick() {
        OooOo oooOo = this.o0000OO;
        if (oooOo == null) {
            return super.performClick();
        }
        if (oooOo.DxDJysLV5r.isShowing()) {
            return true;
        }
        oooOo.OooOO0();
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.R7N8DF4OVS(i);
        }
    }

    public void setDropDownHorizontalOffset(int i) {
        OooOo oooOo = this.o0000OO;
        if (oooOo != null) {
            oooOo.OooO0OO(i);
        } else {
            super.setDropDownHorizontalOffset(i);
        }
    }

    public void setDropDownVerticalOffset(int i) {
        OooOo oooOo = this.o0000OO;
        if (oooOo != null) {
            oooOo.OooO(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    public void setDropDownWidth(int i) {
        if (this.o0000OO != null) {
            this.o0000OO0 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        OooOo oooOo = this.o0000OO;
        if (oooOo != null) {
            oooOo.OooO00o(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(C0460HISPj7KHQ7.Wja3o2vx62(getPopupContext(), i));
    }

    public void setPrompt(CharSequence charSequence) {
        OooOo oooOo = this.o0000OO;
        if (oooOo != null) {
            oooOo.OooOOOO(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.OyIbF7L6XB(mode);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (r5 != null) goto L_0x0055;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0525OooOoO0(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            r9.<init>(r10, r11, r12)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r9.o0000OOO = r0
            int[] r0 = android.supportv1.v7.appcompat.R.styleable.Spinner
            r1 = 0
            oOOO0O0O.OooOooo.oo000o r0 = oOOO0O0O.OooOooo.oo000o.OooO0oO(r10, r11, r0, r12, r1)
            oOOO0O0O.OooOooo.OyIbF7L6XB r2 = new oOOO0O0O.OooOooo.OyIbF7L6XB
            r2.<init>(r9)
            r9.mBackgroundTintHelper = r2
            int r2 = android.supportv1.v7.appcompat.R.styleable.Spinner_popupTheme
            int r2 = r0.OooO00o(r2, r1)
            r3 = 0
            if (r2 == 0) goto L_0x0029
            oOOO0O0O.OooOoo.DxDJysLV5r r4 = new oOOO0O0O.OooOoo.DxDJysLV5r
            r4.<init>(r10, r2)
            r9.mPopupContext = r4
            goto L_0x002b
        L_0x0029:
            r9.mPopupContext = r3
        L_0x002b:
            android.content.Context r2 = r9.mPopupContext
            r4 = 1
            if (r2 == 0) goto L_0x0097
            r2 = -1
            int[] r5 = ATTRS_ANDROID_SPINNERMODE     // Catch:{ Exception -> 0x0049, all -> 0x0047 }
            android.content.res.TypedArray r5 = r10.obtainStyledAttributes(r11, r5, r12, r1)     // Catch:{ Exception -> 0x0049, all -> 0x0047 }
            boolean r6 = r5.hasValue(r1)     // Catch:{ Exception -> 0x0045 }
            if (r6 == 0) goto L_0x0055
            int r2 = r5.getInt(r1, r1)     // Catch:{ Exception -> 0x0045 }
            goto L_0x0055
        L_0x0042:
            r10 = move-exception
            r3 = r5
            goto L_0x0091
        L_0x0045:
            r6 = move-exception
            goto L_0x004c
        L_0x0047:
            r10 = move-exception
            goto L_0x0091
        L_0x0049:
            r5 = move-exception
            r6 = r5
            r5 = r3
        L_0x004c:
            java.lang.String r7 = "AppCompatSpinner"
            java.lang.String r8 = "Could not read android:spinnerMode"
            android.util.Log.i(r7, r8, r6)     // Catch:{ all -> 0x0042 }
            if (r5 == 0) goto L_0x0058
        L_0x0055:
            r5.recycle()
        L_0x0058:
            if (r2 != r4) goto L_0x0097
            oOOO0O0O.OooOooo.OooOo r2 = new oOOO0O0O.OooOooo.OooOo
            android.content.Context r5 = r9.mPopupContext
            r2.<init>(r9, r5, r11, r12)
            android.content.Context r5 = r9.mPopupContext
            int[] r6 = android.supportv1.v7.appcompat.R.styleable.Spinner
            oOOO0O0O.OooOooo.oo000o r1 = oOOO0O0O.OooOooo.oo000o.OooO0oO(r5, r11, r6, r12, r1)
            int r5 = android.supportv1.v7.appcompat.R.styleable.Spinner_android_dropDownWidth
            r6 = -2
            int r5 = r1.OyIbF7L6XB(r5, r6)
            r9.o0000OO0 = r5
            int r5 = android.supportv1.v7.appcompat.R.styleable.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r5 = r1.BsUTWEAMAI(r5)
            r2.OooO00o(r5)
            int r5 = android.supportv1.v7.appcompat.R.styleable.Spinner_android_prompt
            java.lang.String r5 = r0.OooO0O0(r5)
            r2.OooOOOO(r5)
            r1.OooO0oo()
            r9.o0000OO = r2
            oOOO0O0O.OooOooo.OooOOoo r1 = new oOOO0O0O.OooOooo.OooOOoo
            r1.<init>(r9, r9, r2)
            r9.mForwardingListener = r1
            goto L_0x0097
        L_0x0091:
            if (r3 == 0) goto L_0x0096
            r3.recycle()
        L_0x0096:
            throw r10
        L_0x0097:
            int r1 = android.supportv1.v7.appcompat.R.styleable.Spinner_android_entries
            java.lang.CharSequence[] r1 = r0.OooO0OO(r1)
            if (r1 == 0) goto L_0x00af
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r5 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r10, r5, r1)
            int r10 = android.supportv1.v7.appcompat.R.layout.support_simple_spinner_dropdown_item
            r2.setDropDownViewResource(r10)
            r9.setAdapter((android.widget.SpinnerAdapter) r2)
        L_0x00af:
            r0.OooO0oo()
            r9.mPopupSet = r4
            android.widget.SpinnerAdapter r10 = r9.mTempAdapter
            if (r10 == 0) goto L_0x00bd
            r9.setAdapter((android.widget.SpinnerAdapter) r10)
            r9.mTempAdapter = r3
        L_0x00bd:
            oOOO0O0O.OooOooo.OyIbF7L6XB r10 = r9.mBackgroundTintHelper
            r10.DxDJysLV5r(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0525OooOoO0.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.mPopupSet) {
            this.mTempAdapter = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        OooOo oooOo = this.o0000OO;
        if (oooOo != null) {
            Context context = this.mPopupContext;
            if (context == null) {
                context = getContext();
            }
            oooOo.SJowARcXwM(new OooOo00(spinnerAdapter, context.getTheme()));
        }
    }
}
