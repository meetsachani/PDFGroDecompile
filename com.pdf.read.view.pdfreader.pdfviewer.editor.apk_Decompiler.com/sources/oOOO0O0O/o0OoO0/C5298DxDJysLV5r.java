package oOOO0O0O.o0Ooo0;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: oOOO0O0O.o0Ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5298DxDJysLV5r implements InputFilter {
    private int max;

    public C5298DxDJysLV5r(int i) {
        this.max = i;
    }

    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        try {
            StringBuilder sb = new StringBuilder(spanned);
            sb.replace(i3, i4, charSequence.subSequence(i, i2).toString());
            if (Integer.parseInt(sb.toString()) <= this.max) {
                return null;
            }
            return "";
        } catch (NumberFormatException unused) {
            return "";
        }
    }
}
