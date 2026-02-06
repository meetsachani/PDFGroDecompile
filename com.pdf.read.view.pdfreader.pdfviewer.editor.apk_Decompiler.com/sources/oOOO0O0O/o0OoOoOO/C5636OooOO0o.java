package oOOO0O0O.o0oOoOoo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoOoo.OooOO0o  reason: case insensitive filesystem */
public final class C5636OooOO0o extends LinearLayout {
    private boolean hintExpanded;
    @Nullable
    private CharSequence prefixText;
    private final TextView prefixTextView;
    private int startIconMinSize;
    private View.OnLongClickListener startIconOnLongClickListener;
    @NonNull
    private ImageView.ScaleType startIconScaleType;
    private ColorStateList startIconTintList;
    private PorterDuff.Mode startIconTintMode;
    private final CheckableImageButton startIconView;
    private final TextInputLayout textInputLayout;

    public C5636OooOO0o(TextInputLayout textInputLayout2, C0734o0000Ooo o0000ooo) {
        super(textInputLayout2.getContext());
        this.textInputLayout = textInputLayout2;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, this, false);
        this.startIconView = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
        this.prefixTextView = appCompatTextView;
        if (C5137eyd3OXAZgV.BsUTWEAMAI(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        OooO((View.OnClickListener) null);
        OooOO0((View.OnLongClickListener) null);
        if (o0000ooo.OooOO0(69)) {
            this.startIconTintList = C5137eyd3OXAZgV.Wja3o2vx62(getContext(), o0000ooo, 69);
        }
        if (o0000ooo.OooOO0(70)) {
            this.startIconTintMode = C8252OooO0OO.OooOo0O(o0000ooo.OooO0O0(70, -1), (PorterDuff.Mode) null);
        }
        if (o0000ooo.OooOO0(66)) {
            OooO0oO(o0000ooo.cWbN6pumKk(66));
            if (o0000ooo.OooOO0(65)) {
                OooO0o(o0000ooo.OooO0oO(65));
            }
            OooO0o0(o0000ooo.HISPj7KHQ7(64, true));
        }
        OooO0oo(o0000ooo.R7N8DF4OVS(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size)));
        if (o0000ooo.OooOO0(68)) {
            OooOO0O(C8255OooO0o0.OooOo00(o0000ooo.OooO0O0(68, -1)));
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        int i = C1550OoooOo0.HISPj7KHQ7;
        appCompatTextView.setAccessibilityLiveRegion(1);
        OooO0OO(o0000ooo.OooO0o0(60, 0));
        if (o0000ooo.OooOO0(61)) {
            OooO0Oo(o0000ooo.eyd3OXAZgV(61));
        }
        OooO0O0(o0000ooo.OooO0oO(59));
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final CharSequence BsUTWEAMAI() {
        return this.startIconView.getContentDescription();
    }

    public final TextView DxDJysLV5r() {
        return this.prefixTextView;
    }

    public final CharSequence HISPj7KHQ7() {
        return this.prefixText;
    }

    public final void OooO(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.startIconView;
        View.OnLongClickListener onLongClickListener = this.startIconOnLongClickListener;
        checkableImageButton.setOnClickListener(onClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void OooO00o() {
        C8255OooO0o0.OoooO0(this.textInputLayout, this.startIconView, this.startIconTintList);
    }

    public final void OooO0O0(CharSequence charSequence) {
        this.prefixText = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.prefixTextView.setText(charSequence);
        OooOOo0();
    }

    public final void OooO0OO(int i) {
        this.prefixTextView.setTextAppearance(i);
    }

    public final void OooO0Oo(ColorStateList colorStateList) {
        this.prefixTextView.setTextColor(colorStateList);
    }

    public final void OooO0o(CharSequence charSequence) {
        if (this.startIconView.getContentDescription() != charSequence) {
            this.startIconView.setContentDescription(charSequence);
        }
    }

    public final void OooO0o0(boolean z) {
        this.startIconView.setCheckable(z);
    }

    public final void OooO0oO(Drawable drawable) {
        this.startIconView.setImageDrawable(drawable);
        if (drawable != null) {
            C8255OooO0o0.OooO0o0(this.textInputLayout, this.startIconView, this.startIconTintList, this.startIconTintMode);
            OooOOO(true);
            OooO00o();
            return;
        }
        OooOOO(false);
        OooO((View.OnClickListener) null);
        OooOO0((View.OnLongClickListener) null);
        OooO0o((CharSequence) null);
    }

    public final void OooO0oo(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        } else if (i != this.startIconMinSize) {
            this.startIconMinSize = i;
            CheckableImageButton checkableImageButton = this.startIconView;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public final void OooOO0(View.OnLongClickListener onLongClickListener) {
        this.startIconOnLongClickListener = onLongClickListener;
        CheckableImageButton checkableImageButton = this.startIconView;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C8255OooO0o0.OoooOOo(checkableImageButton, onLongClickListener);
    }

    public final void OooOO0O(ImageView.ScaleType scaleType) {
        this.startIconScaleType = scaleType;
        this.startIconView.setScaleType(scaleType);
    }

    public final void OooOO0o(ColorStateList colorStateList) {
        if (this.startIconTintList != colorStateList) {
            this.startIconTintList = colorStateList;
            C8255OooO0o0.OooO0o0(this.textInputLayout, this.startIconView, colorStateList, this.startIconTintMode);
        }
    }

    public final void OooOOO(boolean z) {
        int i = 0;
        if ((this.startIconView.getVisibility() == 0) != z) {
            CheckableImageButton checkableImageButton = this.startIconView;
            if (!z) {
                i = 8;
            }
            checkableImageButton.setVisibility(i);
            OooOOOo();
            OooOOo0();
        }
    }

    public final void OooOOO0(PorterDuff.Mode mode) {
        if (this.startIconTintMode != mode) {
            this.startIconTintMode = mode;
            C8255OooO0o0.OooO0o0(this.textInputLayout, this.startIconView, this.startIconTintList, mode);
        }
    }

    public final void OooOOOO(R7N8DF4OVS r7n8df4ovs) {
        if (this.prefixTextView.getVisibility() == 0) {
            r7n8df4ovs.Oooo0oo(this.prefixTextView);
            r7n8df4ovs.Ooooooo(this.prefixTextView);
            return;
        }
        r7n8df4ovs.Ooooooo(this.startIconView);
    }

    public final void OooOOOo() {
        int i;
        EditText editText = this.textInputLayout.o0000OO0;
        if (editText != null) {
            if (this.startIconView.getVisibility() == 0) {
                i = 0;
            } else {
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                i = editText.getPaddingStart();
            }
            TextView textView = this.prefixTextView;
            int compoundPaddingTop = editText.getCompoundPaddingTop();
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
            int compoundPaddingBottom = editText.getCompoundPaddingBottom();
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            textView.setPaddingRelative(i, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
        }
    }

    public final void OooOOo0() {
        int i = 8;
        int i2 = (this.prefixText == null || this.hintExpanded) ? 8 : 0;
        if (this.startIconView.getVisibility() == 0 || i2 == 0) {
            i = 0;
        }
        setVisibility(i);
        this.prefixTextView.setVisibility(i2);
        this.textInputLayout.OooOOo0();
    }

    public final void OyIbF7L6XB(boolean z) {
        this.hintExpanded = z;
        OooOOo0();
    }

    public final Drawable R7N8DF4OVS() {
        return this.startIconView.getDrawable();
    }

    public final ImageView.ScaleType SJowARcXwM() {
        return this.startIconScaleType;
    }

    public final ColorStateList Wja3o2vx62() {
        return this.prefixTextView.getTextColors();
    }

    public final int cWbN6pumKk() {
        return this.startIconMinSize;
    }

    public final int eyd3OXAZgV() {
        int i;
        if (this.startIconView.getVisibility() == 0) {
            i = ((ViewGroup.MarginLayoutParams) this.startIconView.getLayoutParams()).getMarginEnd() + this.startIconView.getMeasuredWidth();
        } else {
            i = 0;
        }
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        return this.prefixTextView.getPaddingStart() + getPaddingStart() + i;
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        OooOOOo();
    }
}
