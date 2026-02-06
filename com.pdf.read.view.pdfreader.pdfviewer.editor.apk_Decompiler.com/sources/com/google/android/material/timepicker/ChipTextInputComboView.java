package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00O00oO.C2023OooOO0O;

class ChipTextInputComboView extends FrameLayout implements Checkable {
    /* access modifiers changed from: private */
    public final Chip chip;
    private final EditText editText;
    private TextView label = ((TextView) findViewById(R.id.material_label));
    private final TextInputLayout textInputLayout;
    private TextWatcher watcher;

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip2 = (Chip) from.inflate(R.layout.material_time_chip, this, false);
        this.chip = chip2;
        chip2.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout2 = (TextInputLayout) from.inflate(R.layout.material_time_input, this, false);
        this.textInputLayout = textInputLayout2;
        EditText editText2 = textInputLayout2.getEditText();
        this.editText = editText2;
        editText2.setVisibility(4);
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this);
        this.watcher = hISPj7KHQ7;
        editText2.addTextChangedListener(hISPj7KHQ7);
        editText2.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        addView(chip2);
        addView(textInputLayout2);
        int i = C1550OoooOo0.HISPj7KHQ7;
        editText2.setId(View.generateViewId());
        this.label.setLabelFor(editText2.getId());
        editText2.setSaveEnabled(false);
        editText2.setLongClickable(false);
    }

    public static String HISPj7KHQ7(ChipTextInputComboView chipTextInputComboView, CharSequence charSequence) {
        try {
            return String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", new Object[]{Integer.valueOf(Integer.parseInt(String.valueOf(charSequence)))});
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final boolean isChecked() {
        return this.chip.isChecked();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.editText.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public final void setChecked(boolean z) {
        this.chip.setChecked(z);
        int i = 0;
        this.editText.setVisibility(z ? 0 : 4);
        Chip chip2 = this.chip;
        if (z) {
            i = 8;
        }
        chip2.setVisibility(i);
        if (this.chip.isChecked()) {
            EditText editText2 = this.editText;
            editText2.requestFocus();
            editText2.post(new C2023OooOO0O(editText2));
        }
    }

    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.chip.setOnClickListener(onClickListener);
    }

    public final void setTag(int i, Object obj) {
        this.chip.setTag(i, obj);
    }

    public final void toggle() {
        this.chip.toggle();
    }
}
