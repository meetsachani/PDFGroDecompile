package com.grow.common.utilities.appredirector.view;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import oOOO0O0O.o0o0Oo0O.C6298HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppRedirectorCustomTextView extends AppCompatTextView {
    private boolean collapseEnabled;
    @NotNull
    private C6298HISPj7KHQ7 customTextviewStyler = new Object();

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o0o0Oo0O.HISPj7KHQ7] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppRedirectorCustomTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            if (!isInEditMode()) {
                this.customTextviewStyler.getClass();
                Context context2 = getContext();
                C8255OooO0o0.OooOO0o(context2, "textView.context");
                setTypeface(C6298HISPj7KHQ7.HISPj7KHQ7(context2), getTypeface().getStyle());
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final boolean getCollapseEnabled() {
        return this.collapseEnabled;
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
                    C8255OooO0o0.OooOO0o(text, "text");
                    int o00000oo = OooOO0.o00000oo(OooOO0.o000000(text, intValue), ',', 0, 6);
                    Integer valueOf2 = Integer.valueOf(o00000oo);
                    if (o00000oo >= 0) {
                        num = valueOf2;
                    }
                    if (num != null) {
                        int intValue2 = num.intValue();
                        CharSequence text2 = getText();
                        C8255OooO0o0.OooOO0o(text2, "text");
                        CharSequence o0O0O00 = OooOO0.o0O0O00(text2, intValue2);
                        int i5 = 0;
                        for (int i6 = 0; i6 < o0O0O00.length(); i6++) {
                            if (o0O0O00.charAt(i6) == ',') {
                                i5++;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        CharSequence text3 = getText();
                        C8255OooO0o0.OooOO0o(text3, "text");
                        sb.append(OooOO0.o0000oOO(text3, intValue2));
                        sb.append(", +");
                        sb.append(i5);
                        setText(sb.toString());
                    }
                }
            }
        }
    }

    public final void setCollapseEnabled(boolean z) {
        this.collapseEnabled = z;
    }

    public void setTextColor(int i) {
        super.setTextColor(i);
        setLinkTextColor(i);
    }
}
