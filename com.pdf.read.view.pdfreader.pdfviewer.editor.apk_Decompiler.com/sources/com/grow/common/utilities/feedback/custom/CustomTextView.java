package com.grow.common.utilities.feedback.custom;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CustomTextView extends AppCompatTextView {
    private boolean collapseEnabled;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Layout layout;
        super.onLayout(z, i, i2, i3, i4);
        if (this.collapseEnabled && (layout = getLayout()) != null) {
            Integer num = null;
            if (layout.getLineCount() <= 0) {
                layout = null;
            }
            if (layout != null) {
                int ellipsisCount = layout.getEllipsisCount(layout.getLineCount() - 1);
                Integer valueOf = Integer.valueOf(ellipsisCount);
                if (ellipsisCount <= 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    CharSequence text = getText();
                    C8255OooO0o0.OooOO0o(text, "getText(...)");
                    int o00000oo = OooOO0.o00000oo(OooOO0.o000000(text, intValue), ',', 0, 6);
                    Integer valueOf2 = Integer.valueOf(o00000oo);
                    if (o00000oo >= 0) {
                        num = valueOf2;
                    }
                    if (num != null) {
                        int intValue2 = num.intValue();
                        CharSequence text2 = getText();
                        C8255OooO0o0.OooOO0o(text2, "getText(...)");
                        CharSequence o0O0O00 = OooOO0.o0O0O00(text2, intValue2);
                        int i5 = 0;
                        for (int i6 = 0; i6 < o0O0O00.length(); i6++) {
                            if (o0O0O00.charAt(i6) == ',') {
                                i5++;
                            }
                        }
                        CharSequence text3 = getText();
                        C8255OooO0o0.OooOO0o(text3, "getText(...)");
                        setText(OooOO0.o0000oOO(text3, intValue2) + ", +" + i5);
                    }
                }
            }
        }
    }
}
