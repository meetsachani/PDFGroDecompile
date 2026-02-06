package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00OOoo.C2332OooO0Oo;
import oOOO0O0O.o00OOoo.C2335OooO0oo;

public class SwitchPreferenceCompat extends TwoStatePreference {
    private final C2335OooO0oo mListener = new C2335OooO0oo(this);
    private CharSequence mSwitchOff;
    private CharSequence mSwitchOn;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2332OooO0Oo.OooO0O0, R.attr.switchPreferenceCompatStyle, 0);
        String string = obtainStyledAttributes.getString(7);
        OooOO0O(string == null ? obtainStyledAttributes.getString(0) : string);
        String string2 = obtainStyledAttributes.getString(6);
        OooOO0(string2 == null ? obtainStyledAttributes.getString(1) : string2);
        String string3 = obtainStyledAttributes.getString(9);
        this.mSwitchOn = string3 == null ? obtainStyledAttributes.getString(3) : string3;
        String string4 = obtainStyledAttributes.getString(8);
        this.mSwitchOff = string4 == null ? obtainStyledAttributes.getString(4) : string4;
        OooO(obtainStyledAttributes.getBoolean(5, obtainStyledAttributes.getBoolean(2, false)));
        obtainStyledAttributes.recycle();
    }

    public final void OooO0o0(View view) {
        super.OooO0o0(view);
        if (((AccessibilityManager) HISPj7KHQ7().getSystemService("accessibility")).isEnabled()) {
            View findViewById = view.findViewById(R.id.switchWidget);
            boolean z = findViewById instanceof SwitchCompat;
            if (z) {
                ((SwitchCompat) findViewById).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            }
            if (findViewById instanceof Checkable) {
                ((Checkable) findViewById).setChecked(this.o0000OO0);
            }
            if (z) {
                SwitchCompat switchCompat = (SwitchCompat) findViewById;
                switchCompat.setTextOn(this.mSwitchOn);
                switchCompat.setTextOff(this.mSwitchOff);
                switchCompat.setOnCheckedChangeListener(this.mListener);
            }
            OooOO0o(view.findViewById(16908304));
        }
    }
}
