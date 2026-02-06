package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OooOooo.C0522OooOo0O;
import oOOO0O0O.OoooO0.C0663OooO;
import oOOO0O0O.OoooO0.C0696Oooo00o;
import oOOO0O0O.OoooO0.Oooo000;
import oOOO0O0O.OoooO0.o0OoOo0;

public final class eyd3OXAZgV extends Spinner {
    private static final int[] ATTRS_ANDROID_SPINNERMODE = {16843505};
    private static final int MAX_ITEMS_MEASURED = 15;
    private static final int MODE_DIALOG = 0;
    private static final int MODE_DROPDOWN = 1;
    private static final int MODE_THEME = -1;
    private static final String TAG = "AppCompatSpinner";
    private final C0663OooO mBackgroundTintHelper;
    private o0OoOo0 mForwardingListener;
    private C0696Oooo00o mPopup;
    private final Context mPopupContext;
    private final boolean mPopupSet;
    private SpinnerAdapter mTempAdapter;
    public final Rect o0000OO = new Rect();
    public int o0000OO0;

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005c, code lost:
        if (r6 != null) goto L_0x004c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public eyd3OXAZgV(android.content.Context r11, android.util.AttributeSet r12) {
        /*
            r10 = this;
            r0 = 2130969884(0x7f04051c, float:1.7548462E38)
            r10.<init>(r11, r12, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r10.o0000OO = r1
            android.content.Context r1 = r10.getContext()
            oOOO0O0O.OoooO0.o00000O.HISPj7KHQ7(r10, r1)
            int[] r1 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooOO0o
            r2 = 0
            oOOO0O0O.OoooO0.o0000Ooo r3 = oOOO0O0O.OoooO0.C0734o0000Ooo.OooOO0O(r11, r12, r1, r0, r2)
            oOOO0O0O.OoooO0.OooO r4 = new oOOO0O0O.OoooO0.OooO
            r4.<init>(r10)
            r10.mBackgroundTintHelper = r4
            r4 = 4
            int r4 = r3.OooO0o0(r4, r2)
            if (r4 == 0) goto L_0x0031
            oOOO0O0O.Oooo.BsUTWEAMAI r5 = new oOOO0O0O.Oooo.BsUTWEAMAI
            r5.<init>((android.content.Context) r11, (int) r4)
            r10.mPopupContext = r5
            goto L_0x0033
        L_0x0031:
            r10.mPopupContext = r11
        L_0x0033:
            r4 = -1
            r5 = 0
            int[] r6 = ATTRS_ANDROID_SPINNERMODE     // Catch:{ Exception -> 0x0053, all -> 0x0050 }
            android.content.res.TypedArray r6 = r11.obtainStyledAttributes(r12, r6, r0, r2)     // Catch:{ Exception -> 0x0053, all -> 0x0050 }
            boolean r7 = r6.hasValue(r2)     // Catch:{ Exception -> 0x004a }
            if (r7 == 0) goto L_0x004c
            int r4 = r6.getInt(r2, r2)     // Catch:{ Exception -> 0x004a }
            goto L_0x004c
        L_0x0046:
            r11 = move-exception
            r5 = r6
            goto L_0x00cf
        L_0x004a:
            r7 = move-exception
            goto L_0x0055
        L_0x004c:
            r6.recycle()
            goto L_0x005f
        L_0x0050:
            r11 = move-exception
            goto L_0x00cf
        L_0x0053:
            r7 = move-exception
            r6 = r5
        L_0x0055:
            java.lang.String r8 = "AppCompatSpinner"
            java.lang.String r9 = "Could not read android:spinnerMode"
            android.util.Log.i(r8, r9, r7)     // Catch:{ all -> 0x0046 }
            if (r6 == 0) goto L_0x005f
            goto L_0x004c
        L_0x005f:
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L_0x0096
            if (r4 == r7) goto L_0x0066
            goto L_0x00a4
        L_0x0066:
            oOOO0O0O.OoooO0.Oooo00O r4 = new oOOO0O0O.OoooO0.Oooo00O
            android.content.Context r8 = r10.mPopupContext
            r4.<init>(r10, r8, r12)
            android.content.Context r8 = r10.mPopupContext
            oOOO0O0O.OoooO0.o0000Ooo r1 = oOOO0O0O.OoooO0.C0734o0000Ooo.OooOO0O(r8, r12, r1, r0, r2)
            r2 = 3
            r8 = -2
            int r2 = r1.OooO0Oo(r2, r8)
            r10.o0000OO0 = r2
            android.graphics.drawable.Drawable r2 = r1.cWbN6pumKk(r7)
            r4.OooO0o(r2)
            java.lang.String r2 = r3.OooO0o(r6)
            r4.cWbN6pumKk(r2)
            r1.OooOOO0()
            r10.mPopup = r4
            oOOO0O0O.OoooO0.OooOoo r1 = new oOOO0O0O.OoooO0.OooOoo
            r1.<init>(r10, r10, r4)
            r10.mForwardingListener = r1
            goto L_0x00a4
        L_0x0096:
            oOOO0O0O.OoooO0.OooOooo r1 = new oOOO0O0O.OoooO0.OooOooo
            r1.<init>(r10)
            r10.mPopup = r1
            java.lang.String r2 = r3.OooO0o(r6)
            r1.cWbN6pumKk(r2)
        L_0x00a4:
            java.lang.CharSequence[] r1 = r3.OooO0oo()
            if (r1 == 0) goto L_0x00bb
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r11, r4, r1)
            r11 = 2131558877(0x7f0d01dd, float:1.8743082E38)
            r2.setDropDownViewResource(r11)
            r10.setAdapter((android.widget.SpinnerAdapter) r2)
        L_0x00bb:
            r3.OooOOO0()
            r10.mPopupSet = r7
            android.widget.SpinnerAdapter r11 = r10.mTempAdapter
            if (r11 == 0) goto L_0x00c9
            r10.setAdapter((android.widget.SpinnerAdapter) r11)
            r10.mTempAdapter = r5
        L_0x00c9:
            oOOO0O0O.OoooO0.OooO r11 = r10.mBackgroundTintHelper
            r11.DxDJysLV5r(r12, r0)
            return
        L_0x00cf:
            if (r5 == 0) goto L_0x00d4
            r5.recycle()
        L_0x00d4:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.eyd3OXAZgV.<init>(android.content.Context, android.util.AttributeSet):void");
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
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i2;
        }
        Rect rect = this.o0000OO;
        drawable.getPadding(rect);
        return i2 + rect.left + rect.right;
    }

    public final void Wja3o2vx62() {
        this.mPopup.OooO0O0(getTextDirection(), getTextAlignment());
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
        }
    }

    public int getDropDownHorizontalOffset() {
        C0696Oooo00o oooo00o = this.mPopup;
        return oooo00o != null ? oooo00o.Wja3o2vx62() : super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        C0696Oooo00o oooo00o = this.mPopup;
        return oooo00o != null ? oooo00o.OooO0OO() : super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        return this.mPopup != null ? this.o0000OO0 : super.getDropDownWidth();
    }

    public final C0696Oooo00o getInternalPopup() {
        return this.mPopup;
    }

    public Drawable getPopupBackground() {
        C0696Oooo00o oooo00o = this.mPopup;
        return oooo00o != null ? oooo00o.R7N8DF4OVS() : super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.mPopupContext;
    }

    public CharSequence getPrompt() {
        C0696Oooo00o oooo00o = this.mPopup;
        return oooo00o != null ? oooo00o.DxDJysLV5r() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.eyd3OXAZgV();
        }
        return null;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o != null && oooo00o.HISPj7KHQ7()) {
            this.mPopup.dismiss();
        }
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mPopup != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), HISPj7KHQ7(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        AppCompatSpinner$SavedState appCompatSpinner$SavedState = (AppCompatSpinner$SavedState) parcelable;
        super.onRestoreInstanceState(appCompatSpinner$SavedState.getSuperState());
        if (appCompatSpinner$SavedState.o0000OO0 && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new C0522OooOo0O(this, 1));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, androidx.appcompat.widget.AppCompatSpinner$SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        C0696Oooo00o oooo00o = this.mPopup;
        baseSavedState.o0000OO0 = oooo00o != null && oooo00o.HISPj7KHQ7();
        return baseSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o0OoOo0 o0oooo0 = this.mForwardingListener;
        if (o0oooo0 == null || !o0oooo0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean performClick() {
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o == null) {
            return super.performClick();
        }
        if (oooo00o.HISPj7KHQ7()) {
            return true;
        }
        Wja3o2vx62();
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.R7N8DF4OVS(i);
        }
    }

    public void setDropDownHorizontalOffset(int i) {
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o != null) {
            oooo00o.OyIbF7L6XB(i);
            this.mPopup.eyd3OXAZgV(i);
            return;
        }
        super.setDropDownHorizontalOffset(i);
    }

    public void setDropDownVerticalOffset(int i) {
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o != null) {
            oooo00o.SJowARcXwM(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    public void setDropDownWidth(int i) {
        if (this.mPopup != null) {
            this.o0000OO0 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o != null) {
            oooo00o.OooO0o(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(Wja3o2vx62.OooOoo0(getPopupContext(), i));
    }

    public void setPrompt(CharSequence charSequence) {
        C0696Oooo00o oooo00o = this.mPopup;
        if (oooo00o != null) {
            oooo00o.cWbN6pumKk(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.OyIbF7L6XB(mode);
        }
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.mPopupSet) {
            this.mTempAdapter = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.mPopup != null) {
            Context context = this.mPopupContext;
            if (context == null) {
                context = getContext();
            }
            this.mPopup.OooO0o0(new Oooo000(spinnerAdapter, context.getTheme()));
        }
    }
}
