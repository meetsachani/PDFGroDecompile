package oOOO0O0O.o0oOoOoo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.DxDJysLV5r;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.C1582Wja3o2vx62;
import oOOO0O0O.o000o000.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0Oo  reason: case insensitive filesystem */
public final class C5629OooO0Oo extends LinearLayout {
    @Nullable
    private final AccessibilityManager accessibilityManager;
    /* access modifiers changed from: private */
    public EditText editText;
    /* access modifiers changed from: private */
    public final TextWatcher editTextWatcher = new C5626OooO00o(this);
    private final LinkedHashSet<Object> endIconChangedListeners = new LinkedHashSet<>();
    private final C5628OooO0OO endIconDelegates;
    @NonNull
    private final FrameLayout endIconFrame;
    private int endIconMinSize;
    private int endIconMode = 0;
    private View.OnLongClickListener endIconOnLongClickListener;
    @NonNull
    private ImageView.ScaleType endIconScaleType;
    private ColorStateList endIconTintList;
    private PorterDuff.Mode endIconTintMode;
    @NonNull
    private final CheckableImageButton endIconView;
    private View.OnLongClickListener errorIconOnLongClickListener;
    private ColorStateList errorIconTintList;
    private PorterDuff.Mode errorIconTintMode;
    @NonNull
    private final CheckableImageButton errorIconView;
    private boolean hintExpanded;
    public final TextInputLayout o0000OO0;
    private final C5641OooOOo0 onEditTextAttachedListener;
    @Nullable
    private CharSequence suffixText;
    @NonNull
    private final TextView suffixTextView;
    @Nullable
    private C1582Wja3o2vx62 touchExplorationStateChangeListener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5629OooO0Oo(TextInputLayout textInputLayout, C0734o0000Ooo o0000ooo) {
        super(textInputLayout.getContext());
        TextInputLayout textInputLayout2 = textInputLayout;
        C0734o0000Ooo o0000ooo2 = o0000ooo;
        C5627OooO0O0 oooO0O0 = new C5627OooO0O0(this);
        this.onEditTextAttachedListener = oooO0O0;
        this.accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.o0000OO0 = textInputLayout2;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.endIconFrame = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton R7N8DF4OVS = R7N8DF4OVS(this, from, R.id.text_input_error_icon);
        this.errorIconView = R7N8DF4OVS;
        CheckableImageButton R7N8DF4OVS2 = R7N8DF4OVS(frameLayout, from, R.id.text_input_end_icon);
        this.endIconView = R7N8DF4OVS2;
        this.endIconDelegates = new C5628OooO0OO(this, o0000ooo2);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
        this.suffixTextView = appCompatTextView;
        if (o0000ooo2.OooOO0(38)) {
            this.errorIconTintList = C5137eyd3OXAZgV.Wja3o2vx62(getContext(), o0000ooo2, 38);
        }
        if (o0000ooo2.OooOO0(39)) {
            this.errorIconTintMode = C8252OooO0OO.OooOo0O(o0000ooo2.OooO0O0(39, -1), (PorterDuff.Mode) null);
        }
        if (o0000ooo2.OooOO0(37)) {
            Oooo00o(o0000ooo2.cWbN6pumKk(37));
        }
        R7N8DF4OVS.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        int i = C1550OoooOo0.HISPj7KHQ7;
        R7N8DF4OVS.setImportantForAccessibility(2);
        R7N8DF4OVS.setClickable(false);
        R7N8DF4OVS.setPressable(false);
        R7N8DF4OVS.setFocusable(false);
        if (!o0000ooo2.OooOO0(53)) {
            if (o0000ooo2.OooOO0(32)) {
                this.endIconTintList = C5137eyd3OXAZgV.Wja3o2vx62(getContext(), o0000ooo2, 32);
            }
            if (o0000ooo2.OooOO0(33)) {
                this.endIconTintMode = C8252OooO0OO.OooOo0O(o0000ooo2.OooO0O0(33, -1), (PorterDuff.Mode) null);
            }
        }
        if (o0000ooo2.OooOO0(30)) {
            OooOoOO(o0000ooo2.OooO0O0(30, 0));
            if (o0000ooo2.OooOO0(27)) {
                OooOo(o0000ooo2.OooO0oO(27));
            }
            OooOo0o(o0000ooo2.HISPj7KHQ7(26, true));
        } else if (o0000ooo2.OooOO0(53)) {
            if (o0000ooo2.OooOO0(54)) {
                this.endIconTintList = C5137eyd3OXAZgV.Wja3o2vx62(getContext(), o0000ooo2, 54);
            }
            if (o0000ooo2.OooOO0(55)) {
                this.endIconTintMode = C8252OooO0OO.OooOo0O(o0000ooo2.OooO0O0(55, -1), (PorterDuff.Mode) null);
            }
            OooOoOO(o0000ooo2.HISPj7KHQ7(53, false) ? 1 : 0);
            OooOo(o0000ooo2.OooO0oO(51));
        }
        OooOoO(o0000ooo2.R7N8DF4OVS(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size)));
        if (o0000ooo2.OooOO0(31)) {
            OooOooO(C8255OooO0o0.OooOo00(o0000ooo2.OooO0O0(31, -1)));
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        OoooO(o0000ooo2.OooO0o0(72, 0));
        if (o0000ooo2.OooOO0(73)) {
            OoooOO0(o0000ooo2.eyd3OXAZgV(73));
        }
        OoooO0O(o0000ooo2.OooO0oO(71));
        frameLayout.addView(R7N8DF4OVS2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(R7N8DF4OVS);
        textInputLayout2.R7N8DF4OVS(oooO0O0);
        addOnAttachStateChangeListener(new DxDJysLV5r(this, 5));
    }

    public final void BsUTWEAMAI() {
        this.endIconView.performClick();
        this.endIconView.jumpDrawablesToCurrentState();
    }

    public final void DxDJysLV5r() {
        if (this.touchExplorationStateChangeListener != null && this.accessibilityManager != null) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            if (isAttachedToWindow()) {
                this.accessibilityManager.addTouchExplorationStateChangeListener(new eyd3OXAZgV(this.touchExplorationStateChangeListener));
            }
        }
    }

    public final CharSequence OooO() {
        return this.suffixText;
    }

    public final Drawable OooO00o() {
        return this.endIconView.getDrawable();
    }

    public final int OooO0O0() {
        return this.endIconMinSize;
    }

    public final int OooO0OO() {
        return this.endIconMode;
    }

    public final ImageView.ScaleType OooO0Oo() {
        return this.endIconScaleType;
    }

    public final Drawable OooO0o() {
        return this.errorIconView.getDrawable();
    }

    public final CheckableImageButton OooO0o0() {
        return this.endIconView;
    }

    public final CharSequence OooO0oO() {
        return this.endIconView.getContentDescription();
    }

    public final Drawable OooO0oo() {
        return this.endIconView.getDrawable();
    }

    public final ColorStateList OooOO0() {
        return this.suffixTextView.getTextColors();
    }

    public final int OooOO0O() {
        int measuredWidth = (OooOOOO() || OooOOOo()) ? this.endIconView.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.endIconView.getLayoutParams()).getMarginStart() : 0;
        int i = C1550OoooOo0.HISPj7KHQ7;
        return this.suffixTextView.getPaddingEnd() + getPaddingEnd() + measuredWidth;
    }

    public final TextView OooOO0o() {
        return this.suffixTextView;
    }

    public final boolean OooOOO() {
        return OooOOO0() && this.endIconView.isChecked();
    }

    public final boolean OooOOO0() {
        return this.endIconMode != 0;
    }

    public final boolean OooOOOO() {
        return this.endIconFrame.getVisibility() == 0 && this.endIconView.getVisibility() == 0;
    }

    public final boolean OooOOOo() {
        return this.errorIconView.getVisibility() == 0;
    }

    public final void OooOOo() {
        OoooOOO();
        OooOOoo();
        CheckableImageButton checkableImageButton = this.endIconView;
        ColorStateList colorStateList = this.endIconTintList;
        TextInputLayout textInputLayout = this.o0000OO0;
        C8255OooO0o0.OoooO0(textInputLayout, checkableImageButton, colorStateList);
        if (!(OyIbF7L6XB() instanceof C5642OyIbF7L6XB)) {
            return;
        }
        if (!textInputLayout.OooOOO0() || this.endIconView.getDrawable() == null) {
            C8255OooO0o0.OooO0o0(textInputLayout, this.endIconView, this.endIconTintList, this.endIconTintMode);
            return;
        }
        Drawable mutate = this.endIconView.getDrawable().mutate();
        mutate.setTint(textInputLayout.getErrorCurrentTextColors());
        this.endIconView.setImageDrawable(mutate);
    }

    public final void OooOOo0(boolean z) {
        this.hintExpanded = z;
        OoooOo0();
    }

    public final void OooOOoo() {
        C8255OooO0o0.OoooO0(this.o0000OO0, this.errorIconView, this.errorIconTintList);
    }

    public final void OooOo(CharSequence charSequence) {
        if (this.endIconView.getContentDescription() != charSequence) {
            this.endIconView.setContentDescription(charSequence);
        }
    }

    public final void OooOo0() {
        AccessibilityManager accessibilityManager2;
        C1582Wja3o2vx62 wja3o2vx62 = this.touchExplorationStateChangeListener;
        if (wja3o2vx62 != null && (accessibilityManager2 = this.accessibilityManager) != null) {
            accessibilityManager2.removeTouchExplorationStateChangeListener(new eyd3OXAZgV(wja3o2vx62));
        }
    }

    public final void OooOo00(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean isChecked;
        C5631OooO0o0 OyIbF7L6XB = OyIbF7L6XB();
        boolean z3 = true;
        if (!OyIbF7L6XB.OooO0O0() || (isChecked = this.endIconView.isChecked()) == OyIbF7L6XB.OooO0OO()) {
            z2 = false;
        } else {
            this.endIconView.setChecked(!isChecked);
            z2 = true;
        }
        if (!(OyIbF7L6XB instanceof C5642OyIbF7L6XB) || (isActivated = this.endIconView.isActivated()) == OyIbF7L6XB.OooO00o()) {
            z3 = z2;
        } else {
            OooOo0O(!isActivated);
        }
        if (z || z3) {
            C8255OooO0o0.OoooO0(this.o0000OO0, this.endIconView, this.endIconTintList);
        }
    }

    public final void OooOo0O(boolean z) {
        this.endIconView.setActivated(z);
    }

    public final void OooOo0o(boolean z) {
        this.endIconView.setCheckable(z);
    }

    public final void OooOoO(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        } else if (i != this.endIconMinSize) {
            this.endIconMinSize = i;
            CheckableImageButton checkableImageButton = this.endIconView;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = this.errorIconView;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public final void OooOoO0(Drawable drawable) {
        this.endIconView.setImageDrawable(drawable);
        if (drawable != null) {
            CheckableImageButton checkableImageButton = this.endIconView;
            ColorStateList colorStateList = this.endIconTintList;
            PorterDuff.Mode mode = this.endIconTintMode;
            TextInputLayout textInputLayout = this.o0000OO0;
            C8255OooO0o0.OooO0o0(textInputLayout, checkableImageButton, colorStateList, mode);
            C8255OooO0o0.OoooO0(textInputLayout, this.endIconView, this.endIconTintList);
        }
    }

    public final void OooOoOO(int i) {
        if (this.endIconMode != i) {
            C5631OooO0o0 OyIbF7L6XB = OyIbF7L6XB();
            OooOo0();
            CharSequence charSequence = null;
            this.touchExplorationStateChangeListener = null;
            OyIbF7L6XB.OooOO0();
            this.endIconMode = i;
            Iterator<Object> it2 = this.endIconChangedListeners.iterator();
            if (!it2.hasNext()) {
                Oooo00O(i != 0);
                C5631OooO0o0 OyIbF7L6XB2 = OyIbF7L6XB();
                int HISPj7KHQ7 = this.endIconDelegates.customEndIconDrawableId;
                if (HISPj7KHQ7 == 0) {
                    HISPj7KHQ7 = OyIbF7L6XB2.DxDJysLV5r();
                }
                OooOoO0(HISPj7KHQ7 != 0 ? Wja3o2vx62.OooOoo0(getContext(), HISPj7KHQ7) : null);
                int eyd3OXAZgV = OyIbF7L6XB2.eyd3OXAZgV();
                if (eyd3OXAZgV != 0) {
                    charSequence = getResources().getText(eyd3OXAZgV);
                }
                OooOo(charSequence);
                OooOo0o(OyIbF7L6XB2.OooO0O0());
                TextInputLayout textInputLayout = this.o0000OO0;
                if (OyIbF7L6XB2.OyIbF7L6XB(textInputLayout.getBoxBackgroundMode())) {
                    OyIbF7L6XB2.OooO();
                    this.touchExplorationStateChangeListener = OyIbF7L6XB2.SJowARcXwM();
                    DxDJysLV5r();
                    OooOoo0(OyIbF7L6XB2.R7N8DF4OVS());
                    EditText editText2 = this.editText;
                    if (editText2 != null) {
                        OyIbF7L6XB2.OooO0Oo(editText2);
                        Oooo0o(OyIbF7L6XB2);
                    }
                    C8255OooO0o0.OooO0o0(textInputLayout, this.endIconView, this.endIconTintList, this.endIconTintMode);
                    OooOo00(true);
                    return;
                }
                throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
            }
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final void OooOoo(View.OnLongClickListener onLongClickListener) {
        this.endIconOnLongClickListener = onLongClickListener;
        CheckableImageButton checkableImageButton = this.endIconView;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void OooOoo0(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.endIconView;
        View.OnLongClickListener onLongClickListener = this.endIconOnLongClickListener;
        checkableImageButton.setOnClickListener(onClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void OooOooO(ImageView.ScaleType scaleType) {
        this.endIconScaleType = scaleType;
        this.endIconView.setScaleType(scaleType);
        this.errorIconView.setScaleType(scaleType);
    }

    public final void OooOooo(ColorStateList colorStateList) {
        if (this.endIconTintList != colorStateList) {
            this.endIconTintList = colorStateList;
            C8255OooO0o0.OooO0o0(this.o0000OO0, this.endIconView, colorStateList, this.endIconTintMode);
        }
    }

    public final void Oooo(boolean z) {
        if (z && this.endIconMode != 1) {
            OooOoOO(1);
        } else if (!z) {
            OooOoOO(0);
        }
    }

    public final void Oooo0(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.errorIconView;
        View.OnLongClickListener onLongClickListener = this.errorIconOnLongClickListener;
        checkableImageButton.setOnClickListener(onClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void Oooo000(PorterDuff.Mode mode) {
        if (this.endIconTintMode != mode) {
            this.endIconTintMode = mode;
            C8255OooO0o0.OooO0o0(this.o0000OO0, this.endIconView, this.endIconTintList, mode);
        }
    }

    public final void Oooo00O(boolean z) {
        if (OooOOOO() != z) {
            this.endIconView.setVisibility(z ? 0 : 8);
            o000oOoO();
            OoooOOo();
            this.o0000OO0.OooOOo0();
        }
    }

    public final void Oooo00o(Drawable drawable) {
        this.errorIconView.setImageDrawable(drawable);
        OoooOOO();
        C8255OooO0o0.OooO0o0(this.o0000OO0, this.errorIconView, this.errorIconTintList, this.errorIconTintMode);
    }

    public final void Oooo0O0(View.OnLongClickListener onLongClickListener) {
        this.errorIconOnLongClickListener = onLongClickListener;
        CheckableImageButton checkableImageButton = this.errorIconView;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void Oooo0OO(ColorStateList colorStateList) {
        if (this.errorIconTintList != colorStateList) {
            this.errorIconTintList = colorStateList;
            C8255OooO0o0.OooO0o0(this.o0000OO0, this.errorIconView, colorStateList, this.errorIconTintMode);
        }
    }

    public final void Oooo0o(C5631OooO0o0 oooO0o0) {
        if (this.editText != null) {
            if (oooO0o0.BsUTWEAMAI() != null) {
                this.editText.setOnFocusChangeListener(oooO0o0.BsUTWEAMAI());
            }
            if (oooO0o0.cWbN6pumKk() != null) {
                this.endIconView.setOnFocusChangeListener(oooO0o0.cWbN6pumKk());
            }
        }
    }

    public final void Oooo0o0(PorterDuff.Mode mode) {
        if (this.errorIconTintMode != mode) {
            this.errorIconTintMode = mode;
            C8255OooO0o0.OooO0o0(this.o0000OO0, this.errorIconView, this.errorIconTintList, mode);
        }
    }

    public final void Oooo0oO(CharSequence charSequence) {
        this.endIconView.setContentDescription(charSequence);
    }

    public final void Oooo0oo(Drawable drawable) {
        this.endIconView.setImageDrawable(drawable);
    }

    public final void OoooO(int i) {
        this.suffixTextView.setTextAppearance(i);
    }

    public final void OoooO0(PorterDuff.Mode mode) {
        this.endIconTintMode = mode;
        C8255OooO0o0.OooO0o0(this.o0000OO0, this.endIconView, this.endIconTintList, mode);
    }

    public final void OoooO00(ColorStateList colorStateList) {
        this.endIconTintList = colorStateList;
        C8255OooO0o0.OooO0o0(this.o0000OO0, this.endIconView, colorStateList, this.endIconTintMode);
    }

    public final void OoooO0O(CharSequence charSequence) {
        this.suffixText = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.suffixTextView.setText(charSequence);
        OoooOo0();
    }

    public final void OoooOO0(ColorStateList colorStateList) {
        this.suffixTextView.setTextColor(colorStateList);
    }

    public final void OoooOOO() {
        Drawable drawable = this.errorIconView.getDrawable();
        int i = 0;
        TextInputLayout textInputLayout = this.o0000OO0;
        boolean z = drawable != null && textInputLayout.OooO0o() && textInputLayout.OooOOO0();
        CheckableImageButton checkableImageButton = this.errorIconView;
        if (!z) {
            i = 8;
        }
        checkableImageButton.setVisibility(i);
        o000oOoO();
        OoooOOo();
        if (!OooOOO0()) {
            textInputLayout.OooOOo0();
        }
    }

    public final void OoooOOo() {
        int i;
        TextInputLayout textInputLayout = this.o0000OO0;
        if (textInputLayout.o0000OO0 != null) {
            if (OooOOOO() || OooOOOo()) {
                i = 0;
            } else {
                EditText editText2 = textInputLayout.o0000OO0;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                i = editText2.getPaddingEnd();
            }
            TextView textView = this.suffixTextView;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
            int paddingTop = textInputLayout.o0000OO0.getPaddingTop();
            int paddingBottom = textInputLayout.o0000OO0.getPaddingBottom();
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            textView.setPaddingRelative(dimensionPixelSize, paddingTop, i, paddingBottom);
        }
    }

    public final void OoooOo0() {
        int visibility = this.suffixTextView.getVisibility();
        boolean z = false;
        int i = (this.suffixText == null || this.hintExpanded) ? 8 : 0;
        if (visibility != i) {
            C5631OooO0o0 OyIbF7L6XB = OyIbF7L6XB();
            if (i == 0) {
                z = true;
            }
            OyIbF7L6XB.OooO0oO(z);
        }
        o000oOoO();
        this.suffixTextView.setVisibility(i);
        this.o0000OO0.OooOOo0();
    }

    public final C5631OooO0o0 OyIbF7L6XB() {
        return this.endIconDelegates.Wja3o2vx62(this.endIconMode);
    }

    public final CheckableImageButton R7N8DF4OVS(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (C5137eyd3OXAZgV.BsUTWEAMAI(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final CharSequence SJowARcXwM() {
        return this.endIconView.getContentDescription();
    }

    public final CheckableImageButton cWbN6pumKk() {
        if (OooOOOo()) {
            return this.errorIconView;
        }
        if (!OooOOO0() || !OooOOOO()) {
            return null;
        }
        return this.endIconView;
    }

    public final void o000oOoO() {
        int i = 8;
        this.endIconFrame.setVisibility((this.endIconView.getVisibility() != 0 || OooOOOo()) ? 8 : 0);
        boolean z = (this.suffixText == null || this.hintExpanded) ? true : false;
        if (OooOOOO() || OooOOOo() || !z) {
            i = 0;
        }
        setVisibility(i);
    }
}
