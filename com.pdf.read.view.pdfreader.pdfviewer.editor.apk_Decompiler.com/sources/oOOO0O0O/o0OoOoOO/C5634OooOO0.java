package oOOO0O0O.o0oOoOoo;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.OooOooo.C0521OooOo0;
import oOOO0O0O.OoooO0.C0671OooO0oo;
import oOOO0O0O.OoooO0.C0738o00oO0o;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5117OooOOOo;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOoOoo.OooOO0  reason: case insensitive filesystem */
public final class C5634OooOO0 extends C0671OooO0oo {
    private static final int MAX_ITEMS_MEASURED = 15;
    private static final String SWITCH_ACCESS_ACTIVITY_NAME = "SwitchAccess";
    @Nullable
    private final AccessibilityManager accessibilityManager;
    @Nullable
    private ColorStateList dropDownBackgroundTint;
    /* access modifiers changed from: private */
    @NonNull
    public final C0738o00oO0o modalListPopup;
    private final float popupElevation;
    private final int simpleItemLayout;
    /* access modifiers changed from: private */
    public int simpleItemSelectedColor;
    /* access modifiers changed from: private */
    @Nullable
    public ColorStateList simpleItemSelectedRippleColor;
    @NonNull
    private final Rect tempRect = new Rect();

    public C5634OooOO0(Context context, AttributeSet attributeSet) {
        super(C5324HISPj7KHQ7.HISPj7KHQ7(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        Context context2 = getContext();
        TypedArray R7N8DF4OVS = C5117OooOOOo.R7N8DF4OVS(context2, attributeSet, C5011HISPj7KHQ7.OooO0o0, R.attr.autoCompleteTextViewStyle, 2132018164, new int[0]);
        if (R7N8DF4OVS.hasValue(0) && R7N8DF4OVS.getInt(0, 0) == 0) {
            setKeyListener((KeyListener) null);
        }
        this.simpleItemLayout = R7N8DF4OVS.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.popupElevation = (float) R7N8DF4OVS.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (R7N8DF4OVS.hasValue(2)) {
            this.dropDownBackgroundTint = ColorStateList.valueOf(R7N8DF4OVS.getColor(2, 0));
        }
        this.simpleItemSelectedColor = R7N8DF4OVS.getColor(4, 0);
        this.simpleItemSelectedRippleColor = C5137eyd3OXAZgV.HISPj7KHQ7(context2, R7N8DF4OVS, 5);
        this.accessibilityManager = (AccessibilityManager) context2.getSystemService("accessibility");
        C0738o00oO0o o00oo0o = new C0738o00oO0o(context2, (AttributeSet) null, R.attr.listPopupWindowStyle, 0);
        this.modalListPopup = o00oo0o;
        o00oo0o.OooOOOO();
        o00oo0o.OooOO0O(this);
        o00oo0o.o0000Oo0.setInputMethodMode(2);
        o00oo0o.OooO0o0(getAdapter());
        o00oo0o.OooOOOo(new C0521OooOo0(this, 3));
        if (R7N8DF4OVS.hasValue(6)) {
            setSimpleItems(R7N8DF4OVS.getResourceId(6, 0));
        }
        R7N8DF4OVS.recycle();
    }

    public static void Wja3o2vx62(C5634OooOO0 oooOO0, Object obj) {
        oooOO0.setText(oooOO0.convertSelectionToString(obj), false);
    }

    public final TextInputLayout BsUTWEAMAI() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean R7N8DF4OVS() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        if (accessibilityManager2 == null || !accessibilityManager2.isTouchExplorationEnabled()) {
            AccessibilityManager accessibilityManager3 = this.accessibilityManager;
            if (!(accessibilityManager3 == null || !accessibilityManager3.isEnabled() || (enabledAccessibilityServiceList = this.accessibilityManager.getEnabledAccessibilityServiceList(16)) == null)) {
                for (AccessibilityServiceInfo next : enabledAccessibilityServiceList) {
                    if (next.getSettingsActivityName() == null || !next.getSettingsActivityName().contains(SWITCH_ACCESS_ACTIVITY_NAME)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void dismissDropDown() {
        if (R7N8DF4OVS()) {
            this.modalListPopup.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Nullable
    public ColorStateList getDropDownBackgroundTintList() {
        return this.dropDownBackgroundTint;
    }

    @Nullable
    public CharSequence getHint() {
        TextInputLayout BsUTWEAMAI = BsUTWEAMAI();
        return (BsUTWEAMAI == null || !BsUTWEAMAI.OooO0oo()) ? super.getHint() : BsUTWEAMAI.getHint();
    }

    public float getPopupElevation() {
        return this.popupElevation;
    }

    public int getSimpleItemSelectedColor() {
        return this.simpleItemSelectedColor;
    }

    @Nullable
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.simpleItemSelectedRippleColor;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout BsUTWEAMAI = BsUTWEAMAI();
        if (BsUTWEAMAI != null && BsUTWEAMAI.OooO0oo() && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.modalListPopup.dismiss();
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout BsUTWEAMAI = BsUTWEAMAI();
            int i3 = 0;
            if (!(adapter == null || BsUTWEAMAI == null)) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C0738o00oO0o o00oo0o = this.modalListPopup;
                int min = Math.min(adapter.getCount(), Math.max(0, !o00oo0o.o0000Oo0.isShowing() ? -1 : o00oo0o.o0000OO0.getSelectedItemPosition()) + 15);
                View view = null;
                int i4 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i3) {
                        view = null;
                        i3 = itemViewType;
                    }
                    view = adapter.getView(max, view, BsUTWEAMAI);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 = Math.max(i4, view.getMeasuredWidth());
                }
                Drawable background = this.modalListPopup.o0000Oo0.getBackground();
                if (background != null) {
                    background.getPadding(this.tempRect);
                    Rect rect = this.tempRect;
                    i4 += rect.left + rect.right;
                }
                i3 = BsUTWEAMAI.getEndIconView().getMeasuredWidth() + i4;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i3), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    public final void onWindowFocusChanged(boolean z) {
        if (!R7N8DF4OVS()) {
            super.onWindowFocusChanged(z);
        }
    }

    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t) {
        super.setAdapter(t);
        this.modalListPopup.OooO0o0(getAdapter());
    }

    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C0738o00oO0o o00oo0o = this.modalListPopup;
        if (o00oo0o != null) {
            o00oo0o.OooO0o(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.dropDownBackgroundTint = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C5165SJowARcXwM) {
            ((C5165SJowARcXwM) dropDownBackground).OooOo0(this.dropDownBackgroundTint);
        }
    }

    public void setOnItemSelectedListener(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.modalListPopup.OooOOo0(getOnItemSelectedListener());
    }

    public void setRawInputType(int i) {
        super.setRawInputType(i);
        TextInputLayout BsUTWEAMAI = BsUTWEAMAI();
        if (BsUTWEAMAI != null) {
            BsUTWEAMAI.OooOOoo();
        }
    }

    public void setSimpleItemSelectedColor(int i) {
        this.simpleItemSelectedColor = i;
        if (getAdapter() instanceof C5625OooO) {
            ((C5625OooO) getAdapter()).HISPj7KHQ7();
        }
    }

    public void setSimpleItemSelectedRippleColor(@Nullable ColorStateList colorStateList) {
        this.simpleItemSelectedRippleColor = colorStateList;
        if (getAdapter() instanceof C5625OooO) {
            ((C5625OooO) getAdapter()).HISPj7KHQ7();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    public final void showDropDown() {
        if (R7N8DF4OVS()) {
            this.modalListPopup.show();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new C5625OooO(this, getContext(), this.simpleItemLayout, strArr));
    }
}
