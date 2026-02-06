package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import oOOO0O0O.o0OoOo00.C5116OooOOOO;

public final class HISPj7KHQ7 extends C5116OooOOOO {
    private static final String DEFAULT_TEXT = "00";
    public final /* synthetic */ ChipTextInputComboView o0000OO0;

    public HISPj7KHQ7(ChipTextInputComboView chipTextInputComboView) {
        this.o0000OO0 = chipTextInputComboView;
    }

    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.o0000OO0;
        if (isEmpty) {
            chipTextInputComboView.chip.setText(ChipTextInputComboView.HISPj7KHQ7(chipTextInputComboView, DEFAULT_TEXT));
            return;
        }
        String HISPj7KHQ7 = ChipTextInputComboView.HISPj7KHQ7(chipTextInputComboView, editable);
        Chip Wja3o2vx62 = chipTextInputComboView.chip;
        if (TextUtils.isEmpty(HISPj7KHQ7)) {
            HISPj7KHQ7 = ChipTextInputComboView.HISPj7KHQ7(chipTextInputComboView, DEFAULT_TEXT);
        }
        Wja3o2vx62.setText(HISPj7KHQ7);
    }
}
